# EYEVUE E09 × MentraOS — "Glass Adapter" Feasibility Analysis

**Revision 9 — 2026-11-29** — the two `TAKE_PHOTO` styles are confirmed on hardware and the photo can now be identified: `0x31` returns the BLE preview and stores nothing, `0x30` stores a photo (ack, thumbnail-count push, file stamped at the trigger). Revision 8 confirmed the chunk repair and withdrew two revision-7 claims; see [§10 Revision history](#10-revision-history) for what changed and why
**MentraOS version analysed:** 3.5.0 (`MentraOS/package.json`)
**Glasses protocol reference:** [`REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md`](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md) v2.1
**Question:** can the E09 be driven by MentraOS (miniapp runtime, store, cloud services) through a "glass adapter", so that value comes from software rather than from the hardware?

> **Evidence convention.** **[code]** = verified by reading the MentraOS 3.5.0 sources or docs in this workspace. **[tracker]** = read in the public MentraOS GitHub issues/PRs through `gh` on 2026-11-28 (§2.4 explains the method and its limits). **[spec]** = from the E09 protocol document (⭐ = confirmed on real hardware there). **[inference]** = my own reasoning. **[unknown]** = nobody has measured it yet. Effort figures are rough estimates, not commitments.

---

## 1. Verdict

**Feasible, with a clear scope: the E09 maps onto MentraOS as an audio-first camera device (no display), the same shape as *Mentra Live*.** There is no architectural blocker. The constraints are hardware and radio realities, and revision 2 shows they are *harder in practice than revision 1 suggested*: the same two features MentraOS also depends on for Mentra Live (hotspot media transfer and classic-Bluetooth audio) are its most incident-prone areas (§2.4).

| Area | Verdict | One-line reason |
|---|---|---|
| Connection, battery, version | ✅ Direct | Simple request/response commands, validated on hardware |
| Microphone → MentraOS STT/miniapps | ✅ Direct (two 5-min soaks passed: 50 pkt/s, no stall; the 1 h run is still pending) | Opus over BLE → PCM16 16 kHz, which is what `handlePcm()` consumes |
| Speaker / TTS | 🟡 Indirect; coexistence OK on macOS | Audio goes phone → glasses over classic A2DP, not BLE. A2DP, BLE photos and the BLE mic ran together without a glitch and audio recovered (macOS only); the Android/iOS pairing and routing problems MentraOS had on Mentra Live are not covered |
| Photo | 🟡 Degraded or slow | BLE: 320×180 in ≈ 2.8 s, and the firmware sometimes re-sends a chunk that the client must drop. Full-res 3200×2400 (≈ 400–670 KB, stored with `TAKE_PHOTO` `0x30`) downloads in 0.3 s, but only after ≈ 27 s of AP start-up and join (≈ 53 s cold), and the camera cannot be triggered while the AP is up |
| Video recording | 🟡 Local only at first | Recorded on glasses, retrievable only over Wi-Fi |
| Live streaming | 🟡 Feasible but slow to start, with a reusable seam | E09 serves RTSP/H.264 on its AP: 22 fps sustained, first frame 1.4 s once joined (6.9 s the first time), but ≈ 18–22 s before the AP can be joined. MentraOS has no RTSP, but already has a phone-side hotspot media receiver and a phone WHIP publisher (§5.3) |
| Display / dashboard | 🔴 Not applicable | No display command exists in the 65-command table **[spec]** |
| Touch gestures | 🟡 Partial, with a side-effect trap | The physical button (photo / video / audio recording, §5.5.1) is separate and **observable over BLE with three distinct signatures**. Touch surface, reproducible over two runs: swipe forward, swipe backward and single tap only, with swipe directions contradicting the configured assignment. Double/triple tap, long press, nod, shake and wear are not usable. Media-assigned gestures also control the phone's media session (§5.5) |
| Wake word | 🟡 Different model | "Hi Luma" is firmware-owned and starts a mic stream by itself |

**Recommended path:** build a native `Eyevue` SGC *inside* the MentraOS Bluetooth SDK, following the AR99 precedent (§4, Option A), keeping the E09 protocol logic in a transport-agnostic layer so it can later be rehosted behind the official `GlassesAdapter` API when it ships (Option B). **Start on iOS** (Swift `SGCManager`), because an iPhone is the only phone available for testing here; Android is a second step that needs a tester with a device. The first milestone is a "connect + battery + microphone" build, **preceded by the measurement campaign of §8.1** and an iPhone spike for what a Mac cannot show (§8.2, Phase 0).

---

## 2. What MentraOS actually offers as an extension point

### 2.1 Today (3.5.0): the SGC abstraction, in-tree only **[code]**

MentraOS drives every pair of glasses through one abstract class, `SGCManager` (Kotlin: `mobile/modules/bluetooth-sdk/android/.../sgcs/SGCManager.kt`; Swift: `ios/Source/sgcs/SGCManager.swift`). Concrete drivers exist for G1, G2, Mentra Live, Nex, Mach1/Z100, Nimo, AR99 and a `Simulated` stub.

Selection is a hard-coded `if/else` chain on the device-type string:

```kotlin
// DeviceManager.kt ~line 1387
} else if (wearable.contains(DeviceTypes.AR99)) { sgc = Ar99() }
```

There is **no plugin or registry mechanism in the code**. Adding a device means editing the SDK, in both languages (the iOS file has the same chain at `DeviceManager.swift:778`).

### 2.2 Announced: the official `GlassesAdapter` **[code, docs only]**

`mintlify-docs/glasses-oems/overview.mdx` describes a TypeScript `GlassesAdapter` object (`scan`, `connect`, `displayText`, `setMicEnabled`, `onAudio`, `onInputEvent`, …) registered with `registerGlassesAdapter(adapter)`, implemented in the host app against its own BLE stack. The docs say it is "planned for release by the **end of 2026**". As of today (2026-11-28) it is **not in this checkout**: a repository-wide grep finds `GlassesAdapter` / `registerGlassesAdapter` only in that one doc file.

Two further observations:

- Its worked example is a *display + mic + touchpad + IMU* device with `camera: null`. **The documented adapter surface has no camera, photo or Wi-Fi-media methods.** For the E09, whose differentiator is the camera, this is the biggest uncertainty about waiting for the official API.
- It targets the engine's `Capabilities` shape, which *is* present in the code (`mobile/modules/engine/src/types/hardware.ts`) and which I use in §5.1.

The same docs say the engine and runtime services can be self-hosted or proxied, and that OEM users never need a Mentra account. That is relevant to the "software over hardware" goal but is only specified, not testable yet.

### 2.3 Licence **[code]**

Apache 2.0 (`MentraOS/LICENSE`). Forking and adding a driver is permitted. `glasses-compatibility.md` states that a device must not be listed as supported until validated, and that AR99 pairing **fails closed** on unknown identifiers. Keep that discipline: do not advertise E09 as "MentraOS compatible" upstream before validation.

### 2.4 Field evidence from the MentraOS tracker **[tracker]**

*Added in revision 2.* Method: `gh search issues` / `gh search prs` against `Mentra-Community/MentraOS` on 2026-11-28, then reading the bodies of the most relevant hits. **Limits:** multi-word queries often returned nothing while single words did, so the search is not exhaustive; I read only the issues/PRs cited below; a PR description is a claim, not a measurement; none of it concerns the E09.

| Topic | What the tracker shows | Implication for the E09 adapter |
|---|---|---|
| **Photos/media over a glasses hotspot** | This is Mentra Live's *Gallery sync* mechanism; its HTTP server binds port 8089 (#4106). Issue #2142 (closed; its checklist still shows unchecked items) lists: iOS sync hanging while the phone's own hotspot is on, a hang if the user waits >60 s to tap "Join", ~10 % intermittent failures, photos that failed or never reached the camera roll (#2873 red "!" thumbnail, #2158, #2357), hotspot left on after sync. Hardening landed in Oct 2026: #4687 (close Gallery-owned hotspots after failed sync), #4689 (retry up to 3× an iOS `NEHotspotConfiguration` internal error "code 8"; root cause stated as **unknown**, hardware qualification *requested*, no pass claimed), #4776 and #4536 (recover joins/hotspot after native failures; #4536 still open) | The hotspot path works in production but has needed continuous repair. Assume ours will too, and budget for it. No latency or throughput numbers are published, so §8.1's `probeBlockerPhotoWifi` produces the first ones for the E09 |
| **iOS join prompt** | iOS asks "Join network?" at each sync (#1125, closed: Wi-Fi Direct would avoid it but needs Apple's MFi programme; #1845: users must be told to tap "Join") | iOS photo-over-Wi-Fi can never be fully silent. Not measurable from macOS |
| **Shared network plumbing** | `mobile/modules/glasses-media/README.md` **[code]**: on iOS `GlassesHotspotNetwork` owns hotspot association for OTA, gallery and media (persistent `NEHotspotConfiguration`; removes other pairs' configs; CoreWLAN for iOS-on-Mac); on Android SoftAP networking is scoped; "Wi-Fi carries the glasses link; cellular carries the call" | Strong reuse candidate for joining the E09's AP and keeping cellular up. It joins by SSID/password and verifies the address, so the E09's fixed password is compatible |
| **RTSP** | **Zero** issues or PRs match `rtsp`, `rtsp stream` or `h264`. Streaming vocabulary is RTMP (#565, #1519, #2756…), SRT (default), WHIP/WHEP and Cloudflare (#3927, #4024) | No prior art for pulling RTSP. See §5.3 for the seam that exists |
| **A2DP/classic audio** | #1233 (closed): a BLE photo transfer during A2DP playback silenced the audio until the glasses were rebooted; workaround was forcing HFP. #4775 (merged): Android's cached SDP data held only a zero UUID, so `connect()` was rejected with "Remote does not have A2DP Sink UUID"; fix = refresh SDP once. #3916 (merged): A2DP/HFP state aggregated into one flag, *not hardware-tested*. #4778 (merged): disconnect Android audio after BLE loss. #4636 (merged): iOS "Pair Audio" can stay blocked, with no matching CoreAudio device while Settings says connected (diagnostics only, "not a claim to fix"). #3131 (closed): classic reported "Connected" before the MCU had booted | The classic path is the least reliable part of Mentra Live. The E09 has the same two-radio design, so treat A2DP as a risk to *measure* (`probeBlockerA2dpCoexistence`), not a given |
| **Media keys from gestures** | #3528 (merged): a Mentra Live double-tap emits an AVRCP *Play*, which resumed a finished TTS clip in the phone's player. #4802 (merged): firmware command `setTouchGestureDefaultBehaviorEnabled(gesture, enabled)` suppresses the stock action per gesture, acknowledged, **resets on disconnect/reboot**, needs newer firmware | The E09's gestures are configured to media actions that drive the *phone's* media session (§5.5). The E09 has no equivalent per-session override; its assignment is persistent (§7, R14) |
| **Ownership/security** | #3131: Mentra identified open advertising as a problem ("anyone can pair with anyone's glasses"), the discoverable classic radio, and the lost-phone case, and redesigned pairing (accept-list advertising, pairing mode, ownership transfer with media wipe) | The E09 has none of this that we know of (open advertising, shared Wi-Fi password). Out of scope for the adapter but relevant to anyone shipping it (R13) |
| **BLE bulk speed** | #2780: Mentra Live BLE image transfer went from ~15 to ~55 KB/s, limited by a BES↔MTK UART baud rate | BLE is a slow path even for them; our measured E09 BLE rate is a still-unknown (`probeBlockerPhotoBle`) |

---

## 3. The best precedent: AR99

AR99 (a third-party device added by contributors) shows what "adding a device" really costs in this tree. Files that reference it **[code]**:

- **Native drivers:** `sgcs/Ar99.java` (2,653 lines) and `sgcs/Ar99.swift` (2,450 lines), plus `ar99/ota/*` (OTA), `Ar99OpusPcmDecoder.java`, `Ar99AdvertisementMatcherTest.java`.
- **Registration:** `DeviceManager.kt`, `DeviceManager.swift`, `DeviceModels.kt/.swift`, `Constants.kt/.swift`, `ConnectedDeviceMatcher.kt/.swift`, `MentraBluetoothSDK.swift`.
- **TypeScript:** `engine/src/types/enums.ts` (`DeviceTypes.AR99`), `engine/src/types/hardware.ts` (capability profile), `BluetoothSdk.types.ts`, and about ten UI files under `mobile/src` (pairing screens, device info, images, settings).

Most of AR99's bulk is OTA and pairing machinery that an E09 adapter would **not** need in a first version. The E09 protocol is also far simpler (one write characteristic, one notify characteristic, byte-sum CRC). Rough size of an E09 driver: **~800–1,200 lines per platform** for connection, battery, mic, photo and a minimal settings surface **[inference]**.

AR99 is also a warning: its `uploadPhoto` is a stub that only logs "not implemented for AR99 yet" **[code, `Ar99.java:437`]**. A device can be merged with the camera path unfinished. For the E09 the camera path is the most valuable and the hardest, so plan it explicitly (§5.3).

Closest *capability* model: **Mentra Live** (`engine/src/types/capabilities/mentra-live.ts`) — camera, one mic, one speaker, button, no display.

---

## 4. Integration options

### Option A — Native `Eyevue` SGC inside the SDK (recommended for the first release)

Add `Eyevue.kt` + `Eyevue.swift`, register `DeviceTypes.EYEVUE`, add a capability profile, copy AR99's registration footprint.

- ➕ Works **today** on 3.5.0; full access to the photo/audio/Wi-Fi plumbing that already exists for Mentra Live (including `glasses-media`, §2.4).
- ➕ Native BLE gives you the background behaviour MentraOS relies on (Android foreground service; iOS Bluetooth background mode, which `AGENTS.md` lists as established behaviour).
- ➖ It is a **fork**: every MentraOS release means a rebase. Mitigation: keep the driver in its own files and keep edits to shared files to the registration lines listed in §8.
- ➖ Two native implementations (Kotlin and Swift). Mitigation: ship Android first.

### Option B — Official `GlassesAdapter` (TypeScript, in your own app)

- ➕ No fork; your protocol code stays private to your app, as the docs promise.
- ➕ Natural fit for a single TypeScript implementation of your protocol.
- ➖ **Not available yet** (§2.2), and the documented surface covers display/mic/input/IMU, not camera or Wi-Fi media. Camera support would need confirmation from Mentra (`help@mentra.glass`, per the doc).
- ➖ Background BLE would depend on the BLE library you choose inside React Native **[inference]**.

### Option C — Cloud-side bridge / impersonate another device

Make the E09 look like "Simulated Glasses" or talk to Mentra Cloud directly. **Not recommended.** In 3.x the miniapps run on the phone, not in the cloud, and the hardware is reached through the SGC layer **[code, `AGENTS.md`]**. A cloud bridge would bypass the layer that gives you everything.

### Option D — Custom firmware

**Not feasible / not advised.** The OTA firmware is encrypted (your own README: "read-only testing"), and it is unnecessary: the existing BLE protocol covers the needed features.

### Recommendation: A now, designed for B later

Write the E09 protocol in a pure layer with no platform types: frame codec, command queue, battery/status decoders, `0xAA15` photo reassembler, Wi-Fi media client, Opus depacketiser. Put a thin SGC wrapper on top. If `GlassesAdapter` ships with camera support, only the wrapper changes.

---

## 5. Capability-by-capability mapping

### 5.1 Proposed capability profile

Modelled on `mentraLive` and declared conservatively, so miniapps that need a display or streaming are not offered to E09 users by the existing `HardwareRequirement` mechanism **[code, `hardware.ts`]**.

| `Capabilities` field | Proposed value | Basis |
|---|---|---|
| `hasCamera` | `true`; `video.canRecord: true`, `canStream: false` | §5.3 |
| camera resolution | 3200×2400 photo (via Wi-Fi) | ⭐ spec §7.3 |
| `hasDisplay` | `false`, `display: null` | No display commands in spec |
| `hasMicrophone` | `true`, `count: 1`, `hasVAD: false` | ⭐ spec §11.4: constant-rate stream even in silence |
| `hasSpeaker` | `true` (phone-routed, §5.4) | A2DP |
| `hasIMU` | `false` (until proven) | Only coarse `isNod`/`isShakeHand` flags, unvalidated |
| `hasButton` | `true`, events limited to what §5.5 proves | |
| `hasLight` | `false` (until proven) | No LED command in spec |
| `hasWifi` | `true` (glasses AP, see §5.3) | spec §10 |
| `hasOta` | `false` initially | OTA is encrypted; out of scope |
| `power.hasExternalBattery` | `false` | |

### 5.2 Microphone (the strongest fit)

**What MentraOS needs [code]:** `SGCManager.setMicEnabled(Boolean)`; PCM delivered to `DeviceManager.handlePcm(ByteArray)`, which fans out to `WakeWordDetector`, `SpeechActivityDetector`, the cloud uplink, and on-device transcription.

**What the E09 provides [spec §11]:**
- `APP_START_VOICE_RECOGNITION` (`0x57`) → continuous Opus frames on `0x46` (**50 packets/s, 40 bytes each, measured**: one 20 ms Opus frame per packet, ≈ 16 kbit/s; the earlier "~40 packets/s" was wrong); `APP_STOP_VOICE_RECOGNITION` (`0x56`) stops it. ⭐ Confirmed app-controlled.
- Decode to PCM16, 16 kHz mono.

**Mapping:** `setMicEnabled(true)` → send `0x57`; `false` → `0x56`; each `0x46` notification → Opus decode → `handlePcm()`.

**This turns the spec's biggest annoyance into a non-issue.** The spec notes the glasses give no end-of-speech signal (§11.4). In MentraOS, end-of-utterance is detected phone-side by `SpeechActivityDetector` on the PCM, so the missing hardware VAD does not matter.

**Reuse:** `Ar99OpusPcmDecoder` uses the `io.github.jaredmdobson` Opus library at 16 kHz mono, but its framing (8-byte header, 48-byte frames, `00 00 00 28` prefix) is AR99-specific and does not match E09's ~40-byte raw packets. Reuse the library, not the class **[code]**. On iOS, AR99 decodes with `AVAudioConverter` (`kAudioFormatOpus`) **[code]**; the Flutter/ble_probe projects already contain a working E09 Opus decoder to port from.

**Risks:**
- **Stability: 10 minutes measured over two runs, hours still unknown.** Two 301 s soaks delivered 15 016 and 15 042 packets with no stall, no decode error and no disconnect (§7.1). They are smoke tests; the decisive run is `E09_SOAK_SECONDS=3600` on at least two units.
- **Wake-word conflict.** With the firmware wake word enabled ("Hi Luma"), the glasses emit `0x97` and start their own stream **[spec §11.3]**. Disable it with `SET_VOICE_ASSISTANT_STATUS` (`0x72`, note the inverted bits) on connect, or ignore the event. Some units report `supportAiWakeWord=false` anyway (capability bit 7) **[spec §5]**. The soak probe counts `0x97/0x99` markers seen during the stream.
- MentraOS' own wake-word detection (`WakeWordDetector`) runs on the phone from the PCM, so the "Hi Luma" firmware feature is redundant and can be turned off.
- Mic and classic audio share a radio budget; see §5.4 and `probeBlockerA2dpCoexistence`.

### 5.3 Camera

**What MentraOS needs [code]:** `uploadPhoto(PhotoRequest)`. The request carries `requestId`, `size`, `webhookUrl`, `authToken`, `compress`, `save`, `sound`, and results go back through `Bridge.sendPhotoResponse` / `sendPhotoError` as `photo_response` events consumed by `DeviceEventRouter` and `PhonePhotoCoordinator`.

**What the E09 provides [spec §7, §10]:**

| Path | Resolution | Transport | Latency |
|---|---|---|---|
| BLE preview (`0x36` + `0xAA15`) | 320×180 ⭐ (JPEG, 11–20 KB) | BLE, **500-byte payload per chunk** after a 4-byte offset (not 496), ≈ 20–26 KB/s | **measured: 2.7–3.2 s** shutter → complete preview (≈ 2.2 s until the first chunk, then 0.5–1 s of transfer; the ack comes in < 75 ms). **The firmware sometimes re-sends one chunk and keeps advancing the offset (10 of 52 compared captures, 19 %; **repaired on the glasses' side of the link by the client, confirmed live**, §7.1): the image then holds a duplicated 500-byte block and is corrupt unless the client drops it (§7.1)** |
| Wi-Fi import (`/app/getfilelist` + `GET /<name>`) | 3200×2400 ⭐ (JPEG ≈ 673 KB) | Glasses AP `192.168.169.1`, password `12345678`; SSID (`DH-TwI-593BB8`) announced over BLE **2.5 s** after the open command, but the AP only starts **beaconing ≈ 18–20 s** after it; HTTP answers 27 s after the open command | **measured:** join 18–22 s, file list 0.1 s, download 0.3–0.4 s (1.6–2.1 MB/s), previous Wi-Fi and internet back 2–3 s after leaving; **cold open → downloaded: 53 s** |

**Recommended design (two-tier):**
1. **Two styles, two purposes (confirmed, §7.1 run 7).** `TAKE_PHOTO` (`0x22`) with param `0x31` returns the 320×180 preview over BLE in ≈ 2.8 s and stores **nothing** (the thumbnail count does not move): this is the official app's path for AI photo recognition. With param `0x30` the glasses **store** a photo like the physical button: ack in ≈ 35 ms, thumbnail-count push (`0x42`) after ≈ 2.4 s, **no BLE preview**. Validate the ack by commandId only (payload is always `0x01`) **[spec §7.1]**.
2. For a stored photo, detect completion from `APP_RECEIVE_THUMBNAIL_COUNT` (`0x42`) incrementing (the payload went `0006` → `0007`, apparently a 2-byte big-endian count of stored items **[inference]**), not from the ack. Read the count with `0x40` before the shot if it must be compared.
3. Fast path: if the miniapp asks for a small or "preview" size, send `0x31` and answer from the BLE preview (the client must drop a re-sent block, §5.3 table).
4. Full path: send `0x30`, then open the AP (`0x39`), join, list files, download the newest `EVENT/*.jpg` **(identified by its timestamp: the file name is stamped within ≈ 0.2 s of the trigger, and the glasses' clock is right)**, finish with `fileDownloadFinish(FINISH, NOT_CLEAR)`, upload to `webhookUrl`.

**Hard constraints to design around:**
- **Never send the `CLEAR` variant of `0x44` automatically.** It deletes media on the glasses **[spec §10.2]**. The adapter should always send `NOT_CLEAR` and leave retention to the user. (The measurement probes follow the same rule.)
- 320×180 is too small for useful vision-LLM answers; treat BLE preview as thumbnail-only.
- **The phone must join the glasses' AP, and that is where MentraOS has its most field problems (§2.4).** The reusable part is real: `glasses-media`/`GlassesHotspotNetwork` already joins a glasses hotspot on both platforms, keeps cellular for the uplink, and verifies the joined SSID/address **[code]**. What differs is the *protocol on top*: Mentra's gallery server is its own HTTP API on port 8089 **[tracker, #4106]**, the E09 serves a different HTTP API on the default HTTP port (spec base URL `http://192.168.169.1/`). Reuse the network ownership layer, write a small E09 media client. Do not underestimate the iOS prompt and the error classes in #2142/#4689; they will apply to us.
- **The camera cannot be triggered while the AP is up** (measured: no `TAKE_PHOTO` ack), so the order must be capture (BLE) → open AP → list → download. **Photo identification is solved (revision 9):** after a `0x30` shot the newest listed file is stamped 0.16 s after the trigger and is the photo just taken (checked by eye on the downloaded image); a `0x31` shot never appears in the list. The glasses' clock is right (the official app sets it on every connect and this tool sends the same `TIME` frame).

**Video recording:** `RECORD_VIDEO` (`0x23`) / `STOP_RECORD` (`0x24`) record on the glasses; retrieval is Wi-Fi only. MentraOS' `stopVideoRecording(requestId, webhookUrl, authToken)` can be implemented as stop → Wi-Fi fetch → upload. Defer to a later phase.

**Streaming (gap, revised in revision 2):** the E09 serves RTSP H.264 1600×1200 on its own AP **[spec §10.3]**. MentraOS's glasses push RTMP/SRT, or WHIP to a receiver on the phone **[code, `glasses-media` README]**; nothing in the tracker mentions RTSP (§2.4). The revision-1 idea of "remux RTSP to RTMP" is not the closest fit. The closest seam is:

```text
E09 --RTSP/H.264 over its AP--> [NEW phone RTSP client] --> glasses-media decoded-frame
                                 interface or H.264 passthrough --> phone WHIP publisher --> Cloudflare
E09 --BLE Opus--> phone PCM decoder ---------------------------------^   (audio, as for Mentra Live)
```

`glasses-media` already has: a phone-side receiver delivering decoded I420/PCM, an Android **H.264 passthrough** mode that forwards the glasses' stream without re-encoding, and a managed relay where the phone publishes to Cloudflare with audio taken from the BLE mic **[code]**. The E09 would need a new RTSP receiver feeding the same boundary. Open points: whether the E09's RTSP server can produce a key frame on demand (passthrough depends on the glasses providing them **[code]**), the frame rate and start-up time (`probeBlockerRtsp`, R12), and the phone being on the glasses' AP and on cellular at once. Keep `canStream: false` until R12 is measured and a concrete miniapp needs it.

### 5.4 Speaker / TTS

MentraOS plays miniapp audio through `AudioPlaybackService` on the phone **[code]**, and the E09 spec states there is **no BLE path to send audio to the glasses** (§11.1). Audio reaches the glasses over **classic Bluetooth A2DP** (paired separately; `DEVICE_CONNECT_A2DP` `0x68` triggers it) **[spec §8.3]**. That is compatible with MentraOS' model: it has an `audioSetup` status (`idle`, `connecting`, `connected`, `needs_user: connect_in_settings`) for glasses whose audio is a user-visible classic link **[code, `GlassesAudioSetupPolicy.kt`]**.

**Corrected in revision 2:** revision 1 treated this as straightforward ("Android: attach from the bond / `0x68`; iOS: `needs_user`"). The tracker shows it is the least reliable area of Mentra Live **[tracker]**:

- **Android** needs explicit handling of stale SDP caches (#4775: connect rejected with "Remote does not have A2DP Sink UUID" until SDP is refreshed), aggregated A2DP/HFP state (#3916, not hardware-tested), and teardown after BLE loss (#4778).
- **iOS** has a "Pair Audio" step where the user connects in system Settings, and it has been seen to stay blocked while Settings reports "connected" (#4636). The accurate statement is: iOS cannot be assumed to attach classic audio on its own, and the E09's behaviour here (does its BLE bond bring up classic audio via cross-transport key derivation, as Mentra's firmware does, or does it need a separate classic pairing?) is **[unknown]**.
- **Coexistence (measured on macOS, one unit):** the Mentra Live failure (#1233, a BLE photo transfer silencing A2DP until reboot) was **not reproduced**. With a 440 Hz tone playing to the glasses, 3/3 BLE photos completed (median 3.2 s against 2.9 s in silence, 16 against 22 KB/s), the mic stream stayed at 49.9 packets/s, the operator heard no glitch, and a tone played afterwards was heard. One of three baseline photos failed in silence, before any audio: not attributable to A2DP and unexplained. HFP, Android and iOS are not covered.
- **HFP vs the BLE mic:** keep the mic on the BLE Opus stream and make sure the phone does not also route its own mic to the glasses' HFP profile. **[unknown]** how iOS arbitrates when A2DP and the BLE stream are both active.

### 5.5 Input and gestures

The honest result from your own testing **[spec §8.1/§8.1.1]**: gesture commandIds `0x07`–`0x11` are *configuration only* and never notify. But a gesture's **effect** is visible as spontaneous notifications:

| Observed ⭐ | Likely source |
|---|---|
| `ACTION_SYNC` byte[3] / byte[4] + `APP_RECEIVE_SOUND` | Swipe forward / backward assigned to volume up / down |
| `ACTION_SYNC` byte[7] (`isPlayMusic`) | Tap assigned to play/pause |
| `TAKE_PHOTO` ack + `ACTION_SYNC` byte[0] + thumbnail count | Most likely the **physical button's single press** (photo), not a touch gesture (§5.5.1) **[inference]** |

**Proposed mapping:** assign gestures to actions that are observable, then translate the flags into MentraOS button/touch events.

**Side-effect trap (added in revision 2).** Media-assigned gestures also drive the *phone's* media session over AVRCP **[spec §8.3]**. MentraOS hit exactly this on Mentra Live: a double-tap's AVRCP *Play* resumed a finished TTS clip (#3528), and Mentra fixed it with a firmware-side per-gesture override that resets on disconnect (#4802) **[tracker]**. The E09 has no such override: its gesture assignment is a **persistent** device setting **[spec; ble_probe's `validateGestureSetAndRestore` treats it as one]**. A driver that reassigns gestures to make them observable must therefore save the user's assignment, restore it on disconnect/forget, and survive a crash that skips the restore (R14).

- **The hard-coded photo trigger is the physical button, not a touch gesture** (§5.5.1), and it **is visible over BLE** (measured): a single press produces `ACTION_SYNC{isTakePhoto}`, a `TAKE_PHOTO` ack and a thumbnail-count push.
- **Head gestures and wear detection are not usable.** A 30 s control window showed that `BATTERY_PUSH` arrives on its own (2 in 30 s), which explains the single `BATTERY_PUSH` in the nod/shake windows of the first run; neither run showed anything else (`isNod` and `isShakeHand` never appeared). The wear toggle produced a burst in run 1 and nothing in run 2, so it is not reproducible.
- Result: a small, fixed set of events, not a full touchpad. Declare only the events you can prove.

### 5.5.1 The physical button (revision 5, from the owner)

The right temple carries a **physical button**, separate from the touch surface tested so far. Behaviour reported by the owner (an observation, **not yet measured over BLE**):

| Glasses | Press | What the glasses do on their own |
|---|---|---|
| off | long | power on; a voice says "Power ON" |
| on | short | take a photo; a reflex-camera shutter sound plays |
| on | double | start video recording (two close notes); one press stops it (the notes reversed) |
| on | triple | start audio recording (two close notes); one press stops it (the notes reversed) |

What this changes:
- **It answers an open question.** The hard-coded photo trigger is the button's short press, not a touch gesture, which is why two runs of touch-gesture windows never saw a `TAKE_PHOTO` ack. It also most likely explains the spec's old observation of `TAKE_PHOTO` ack + `ACTION_SYNC` byte[0] + thumbnail count, which was attributed to "a tap pattern" **[inference]**.
- **The glasses act on their own.** Photo, video and audio recording, and their sounds, happen locally whatever the phone is doing. A MentraOS driver cannot own the button; at best it can observe it (if it notifies over BLE: **[unknown]**) and fetch the result.
- **Measured over BLE (revision 6, one unit, one run).** Each press pattern produced a distinct signature, and nothing else in its window:

  | Button | BLE events seen in the window |
  |---|---|
  | single press | `ACTION_SYNC{isTakePhoto}`, `TAKE_PHOTO` ack (`0x22`), thumbnail-count push (`0x42`); **no preview transfer on `AA15`** |
  | double press, then one press to stop | `ACTION_SYNC{isTakeVideo}`, `RECORD_VIDEO_EVENT` (`0x23`), thumbnail-count push, each **once**: the event comes at the start of the recording; the stop press produces **no event of its own**, only a thumbnail-count push about 6 s later, when the file is saved (timestamps, run 4) |
  | triple press, then one press to stop | `ACTION_SYNC{isTakeAudio}`, `RECORD_AUDIO_EVENT` (`0x34`), thumbnail-count push, each **once**, with the same pattern: start is announced, stop only shows as the thumbnail-count push when the file is saved |

  The `ACTION_SYNC` byte-0 flags are named `isTakePhoto`, `isTakeVideo` and `isTakeAudio`. **Start versus stop (revision 7, one press each, timestamps recorded):** a single press gave the `TAKE_PHOTO` ack and `isTakePhoto` at t = 2.8 s and the thumbnail-count push at 5.2 s (photo saved); the double press gave `RECORD_VIDEO_EVENT` and `isTakeVideo` at 4.2 s and the thumbnail-count push at 10.0 s; the triple press gave `RECORD_AUDIO_EVENT` and `isTakeAudio` at 2.6 s and the thumbnail-count push at 13.6 s. So a driver is told when a recording **starts**, and learns that it **ended** only from the new-file push; it cannot tell a start from a stop by the event alone, so it must keep its own recording state.
- **Mapping.** All three are usable as driver events ("photo button", "video recording", "audio recording" on the glasses). The photo press only announces that a photo exists (count push); the preview is **not** pushed, so a driver that wants it must request it, or fetch the file over Wi-Fi.
- **Not tested on purpose:** the long press while on (probably powers the glasses off).

### 5.6 Device management

| MentraOS need | E09 source |
|---|---|
| Battery (`getBatteryStatus`) | `GET_BATTERY` `0x17` (BCD-by-nibble) ⭐; spontaneous push `0x53` uses a *different* encoding **[spec §5]**; standard `0x180F` also exists ⭐ |
| Version info (`requestVersionInfo`) | `APP_GET_DEVICE_INFO` `0x55` |
| System clock (`sendSetSystemTime`) | `TIME` `0x59` |
| Reboot / shutdown / LED / head-up angle / dashboard / brightness | No equivalent → no-op, per the SDK's own default no-ops **[code]** |
| Wi-Fi scan / credentials / hotspot | Not applicable (E09 hosts its own AP; it does not join networks) |
| Forget | `CLEAR_DEVICE_CONNECTION_RECORD` `0x15` + remove the OS bond |

The SDK's base class gives default no-ops or explicit "unsupported" errors for most optional methods **[code]**, so the number of methods you must truly implement is smaller than the ~60 abstract members suggest. The abstract ones still need a stub each (`Simulated.kt` is a 228-line template for a no-op driver).

### 5.7 Display

Nothing to map. `hasDisplay: false`, as for Mentra Live. Miniapps whose value is on-glasses visuals will be filtered out; audio, vision and voice miniapps work. This is the single biggest limit on which parts of the Mentra Miniapp Store are useful to the E09 and is a hardware fact, not an adapter problem.

---

## 6. Protocol-level engineering notes for the driver

Pulled from the E09 spec; each one is a likely source of bugs if missed.

1. **Dispatch by characteristic first.** `0x97/0x98/0x99` mean "photo start/chunk/end" on `0xAA15` and "wake word / voice end" on `0xAA14` **[spec §4.1]**.
2. **Serialise writes** (queue, ≥50 ms apart, up to 3 retries at 100 ms, 2 s application timeout) and enable `0xAA14` then `0xAA15` notifications with the documented delays **[spec §3]**. Skipping this produces connections that look alive but drop commands.
3. **Reassemble photos by declared offset**, never by arrival order; allow ~500 bytes of slack over the announced size **[spec §7.3]**.
4. **Two battery encodings** (query vs push) **[spec §5]**.
5. **Inverted bits** in the voice-assistant status **[spec §5]**.
6. **Capability bitmask varies per unit** (`0x95`). Query it and gate features on it instead of assuming (the spec found a unit with `aiWakeWord=false`).
7. **Checksum is a byte sum**, not a CRC, so do not rely on it for integrity beyond transmission errors.
8. **Security note:** the Wi-Fi AP password is the same fixed value on every unit **[spec §10.1, §14.15]**. Mention this to users of any product built on it, and prefer opening the AP only for the duration of a transfer.
9. **Never trust "connected" alone** (added in revision 2). Mentra's own history of "Connected lies" (#3131) argues for reporting the driver as ready only after notifications on both characteristics are confirmed and a first command has been answered, exactly as the spec's connection lifecycle prescribes **[spec §3]**.

---

## 7. Risks and unknowns

*Revised in revision 2: R3, R6 and R8 updated with tracker evidence; R12–R14 added; each risk now names the probe that measures it.*

| # | Risk / unknown | Impact | How to resolve (probe) |
|---|---|---|---|
| R1 | **Scan identification.** The spec documents no stable BLE name prefix or advertised-service filter; both ble_probe and the Flutter client scan unfiltered and match by name **[code: `BleProbe.swift` scans with `withServices: nil`]** | High | `probeBlockerIdentity` on ≥3 units; MentraOS policy is to fail closed (§2.3). **Rev 3: one unit measured, see §7.1** |
| R2 | Long-running mic stream stability/battery | High | `probeBlockerMicSoak` (`E09_SOAK_SECONDS=3600`). **Rev 4: two 5-min runs PASS (§7.1); the 1 h run is pending** |
| R3 | **Photo over the glasses' Wi-Fi.** Latency unknown; on Mentra Live the equivalent path has needed continuous repair and ~10 % intermittent failures were reported **[tracker, §2.4]**; the iOS join prompt is unavoidable | High (UX, reliability) | `probeBlockerPhotoBle` (R3a), `probeBlockerPhotoWifi` (R3b) on macOS; **iOS still needs a separate test on a phone**. **Rev 4: R3a measured (WARN: thumbnail, re-sent chunks), R3b measured (WARN: 53 s cold path), see §7.1** |
| R4 | `GlassesAdapter` may never expose camera/Wi-Fi media | Medium | Ask Mentra now; keep Option A viable |
| R5 | Fork maintenance cost (MentraOS releases quickly: 3.5.0 already) | Medium | Isolate files; carry a small patch set; track upstream |
| R6 | Gesture effects are coarse; the photo trigger is the physical button, visible over BLE; head gestures/wear unvalidated | Medium | `probeBlockerGestures`. **Rev 4: measured twice, see §7.1** |
| R7 | Firmware variants (AP vs P2P Wi-Fi, "T" hardware) differ **[spec §10.1]** | Medium | Try both IPs; treat as per-unit |
| R8 | **Classic A2DP vs BLE coexistence.** The same failure killed audio until reboot on Mentra Live (#1233); Android SDP-cache and iOS "Pair Audio" problems are documented **[tracker]**; E09 behaviour unknown | High | `probeBlockerA2dpCoexistence` on macOS; iOS routing still needs a phone test. **Rev 4: macOS run PASS (the first, invalid FAIL was withdrawn); Android, iOS and HFP untested, see §7.1** |
| R9 | Reverse-engineered protocol may change in a firmware update | Medium | Pin tested firmware versions; read `0x55` and warn on unknown |
| R10 | Mentra Cloud dependency (auth, STT/TTS) outside the adapter | Medium | Use the self-host/proxy path described in the OEM docs when available; on-device STT is the documented fallback |
| R11 | No display → many store miniapps unusable | Product | Surface via hardware requirements; target voice/vision miniapps |
| R12 | **RTSP bridge** (new): no MentraOS prior art; start-up time, frame rate, key-frame-on-demand and dual-network (AP + cellular) unknown | Medium (only if streaming is wanted) | `probeBlockerRtsp` (needs `ffmpeg`). **Rev 4: PASS, see §7.1** |
| R13 | **Ownership/security** (new): open advertising and a shared Wi-Fi password; Mentra judged the equivalent a security problem and redesigned pairing **[tracker, #3131]** | Medium (product/legal) | Manual: connect a second central while the phone is connected; document the exposure to users |
| R14 | **Persistent gesture reassignment** (new): making gestures observable changes a persistent setting; a crash can leave the user's gestures altered, and media-assigned gestures control the phone's player (§5.5) | Medium | Save/restore on connect/disconnect; manual crash-recovery test; keep a "restore my gestures" action in the UI |

### 7.1 Hardware results (revisions 3–4, 2026-11-29)

One unit (`E09-5DD9`), one Mac, one operator, two runs: run 1 with the bare release binary (R3b and R12 could not run, R8 was invalid), run 2 about an hour later with the universal `.app` of release 0.2.3. Every number comes from a `blocker_reports/*.json` file. Treat them as one data point, not as a specification.

| Probe | Outcome | What was measured |
|---|---|---|
| R1 `probeBlockerIdentity` | WARN | Local name `E09-5DD9` (`E09-` + 4 hex digits). **`AA12` is not advertised** (`advertisedServices` empty); the static discriminators are the name and the manufacturer data, whose company ID is `0x05D6` (bytes `d6 05`). Of the 29 manufacturer bytes, the first 13 (company ID, fixed bytes, name suffix) were identical in all three reads; bytes 13, 14, 17 and 21–28 (0-based) varied. After connecting: services `AE00` (`AE01` write-without-response, `AE02` notify; purpose **[unknown]**), `AA12` (`AA13`, `AA14`, `AA15`) and the standard battery service `180F`. Identity: project `T1`, customer `0313` (raw PID/VID `54 31 00 00 30 33 31 33`), device version 2, BT 1.5.4, ISP 1.3.4, capability mask `0x0000040A`. **Implication:** a fail-closed matcher is name prefix `E09-` **and** company ID `0x05D6`, then a mandatory post-connect check for `AA12` and `T1`. Single unit. |
| R2 `probeBlockerMicSoak` | PASS (smoke) ×2 | Two runs of 301 s: 15 016 and 15 042 packets, **49–51 packets/s (median 50), 40 bytes each** (≈ 16 kbit/s), largest gap 46 and 59 ms (p95 30 ms), 0 stalls, 0 decode errors, 0 disconnects, no wake-word marker. Battery 82 → 82 % and 66 → 65 %, which cannot be extrapolated at 1 % resolution. |
| R3a `probeBlockerPhotoBle` | WARN | 20/20 captures succeeded over four runs. Always a **320×180** JPEG of 11–20 KB. Shutter → complete: **2.7–3.2 s (median 2.8)**, of which ≈ **2.2 s is the glasses' own capture time** (first chunk), then 0.5–1 s of transfer at ≈ 20–26 KB/s; ack in 36–73 ms. **Re-sent chunk:** in 4 of the 15 captures where announced and received sizes were compared, the received size was exactly 500 bytes above the announced one. In the saved capture two consecutive 500-byte blocks are byte-identical (208 distinct values each, so not padding): **the firmware re-sent one chunk and kept advancing the offset**, shifting everything after it. The image is then visibly corrupt (a band of noise and a displaced picture). Dropping the duplicate restores the announced size exactly and a clean image; the tool now does this. |
| R3b `probeBlockerPhotoWifi` | WARN | SSID `DH-TwI-593BB8` announced **2.5 s** after the open command (no visible relation to the BLE name `…5DD9`, so it must be read from the glasses at run time). The first five directed scans found nothing: **the AP starts beaconing ≈ 18–20 s after the open command**; join total 21.7 s. HTTP ready 2.9 s after the join (27 s after the open command). File list 0.10 s; download of a **3200×2400 JPEG, 672 920 bytes, in 0.31–0.41 s (1.6–2.1 MB/s)**; the previous Wi-Fi and the internet came back 2 s after leaving. **Cold open → downloaded: 53 s.** `TAKE_PHOTO` got **no ack while the AP was up**, so a photo cannot be taken with the AP open and the "newest file" downloaded was an existing one: photo identification is untested. |
| R6 `probeBlockerGestures` | PASS (3 usable) | See the matrix below. |
| R8 `probeBlockerA2dpCoexistence` | PASS (macOS) | Pre-flight passed (Mac at 98 %, tone heard on the glasses before any BLE activity). Baseline photos: 2/3 ok (one failed in silence, unexplained), median 2.87 s. With a 440 Hz tone playing to the glasses: 3/3 photos, median 3.22 s (+12 %), throughput 16.4 against 22.3 KB/s; mic 49.9 packets/s; no audible glitch; a tone played afterwards was heard. The MentraOS #1233 failure class did **not** appear. The run-1 FAIL was invalid (Mac muted, glasses not selected) and is superseded. |
| R12 `probeBlockerRtsp` | PASS | AP SSID announced after 2.55 s, joined in 18.2 s. Time to first frame: **6.9 s the first time, then 1.38 s twice**. **22 fps sustained** (323 frames over the window). BLE stayed responsive while video ran: battery queries answered in 21–28 ms, 0 timeouts. Previous Wi-Fi back after 3 s. Cold, from the open command to the first frame: 33.5 s. Glass-to-glass latency and dropped frames were not measured. |

**Gesture matrix (R6), run 2 / run 1.** Assignments read back: click = play/pause, double tap = next, triple tap = previous, swipe forward = "volume down", swipe backward = "volume up".

| Physical gesture | Run 2 (30 s control window) | Run 1 (10 s control window) | Reading |
|---|---|---|---|
| Nothing (control) | `BATTERY_PUSH` ×2 | nothing | `BATTERY_PUSH` is periodic noise |
| Swipe forward | `isVolumeUp` ×3, `isVolumeDown` ×1, `SOUND_VOLUME_PUSH` ×4 | `isVolumeUp` ×4 (+ `isPlayMusic`) | reproducible; the stray event looks like the return motion |
| Swipe backward | `isVolumeDown` ×4, `SOUND_VOLUME_PUSH` ×4 | `isVolumeDown` ×3 (+ `isPlayMusic`) | reproducible |
| Single tap | `isPlayMusic` ×4 (3 requested) | `isPlayMusic` ×3 | reproducible; count not exact |
| Double tap | nothing | `isPlayMusic` ×1 | not usable |
| Triple tap | nothing | nothing | invisible |
| Long press | one `BATTERY_PUSH` (noise) | nothing | invisible |
| Nod | one `BATTERY_PUSH` (noise) | one `BATTERY_PUSH` | not usable |
| Shake | nothing | one `BATTERY_PUSH` | not usable |
| Take off / put on | nothing | `isVolumeUp` + `isPlayMusic` + `BATTERY_PUSH` + `SOUND_VOLUME_PUSH` | not reproducible |

What this means for the driver: only **swipe forward, swipe backward and single tap** are reproducible events. **The swipe directions contradict the assignment in both runs:** swipe forward (configured "volume down") reports `isVolumeUp`, and swipe backward (configured "volume up") reports `isVolumeDown`. Either the operator's "forward" is the glasses' "backward", or the `VOLUME_SMALL`/`VOLUME_BIG` labels do not mean down/up; a driver must calibrate the direction instead of trusting the labels. `isPlayMusic` rode along with the swipes in run 1 but not in run 2, so it behaves like a state flag and must not be used to recognise a tap. No touch gesture produced a `TAKE_PHOTO` ack, as expected: the photo trigger is the physical button on the right arm (§5.5.1), which these windows did not include.

**Run 3 (release 0.2.5, with the physical-button windows).** Same unit, same Mac, `BleProbe.app`; the A2DP probe was aborted by the operator and most touch-gesture windows were skipped.

| Probe | Outcome | New information |
|---|---|---|
| R2 | PASS | Third 301 s soak: 15 024 packets, no stall. |
| R3a | WARN | **2 of 5 captures again 500 bytes over the announced size** (16 692 → 17 192, 18 096 → 18 596), which makes **6 of 20 compared captures (30 %)**. In one the duplicated chunk is the **first** one (the JPEG header), in the other the second, so the duplicate can be anywhere. **The repair added in 0.2.4 did not trigger on these real captures**, although it repairs both saved images when tested offline: it required the declared offsets to be contiguous, which the real stream evidently does not satisfy. It no longer looks at offsets (arrival order, exact announced size and a terminated JPEG decide) and the probe now writes a per-chunk trace of any remaining anomaly. **Unverified on hardware until the next run.** |
| R3b | INCONCLUSIVE | `getfilelist` answered in 0.10 s with **an empty list** (5 files at the previous run), so there was no photo to download; the AP again took ≈ 19 s to join (the first attempt failed with `apple80211` error −3912, then three empty directed scans). **Unexplained: why the storage was empty.** This tool never sends the destructive variant of `0x44`; whether the owner cleared the media, or something else did, is unknown. The probe now takes a BLE photo *before* opening the AP, so it no longer depends on stored media, and compares the newest file's timestamp with the shot time. |
| R8 | not run | Aborted by the operator (glasses not selected as output). The run-2 PASS stands. |
| R12 | PASS | Join 18.5 s; time to first frame 4.4 s, then 1.4 s twice. |
| R6 | PASS | Only the three button windows were run; see §5.5.1. |

**Run 4 (release 0.2.6).** Same unit and Mac. All probes ran except most touch-gesture windows.

| Probe | Outcome | New information |
|---|---|---|
| R2 | PASS | Fourth soak, 15 028 packets, no stall (≈ 20 minutes in total over four runs). |
| R3a | WARN | 0 of 5 captures with the extra 500 bytes; 14.7–14.95 KB, 2.8–2.9 s. |
| R3b | WARN | The BLE photo taken before opening the AP worked. AP join 18.3 s (five empty directed scans), open → downloaded 49 s. Download of a **3200×2400 JPEG of 596 KB in 0.44 s** (1.3 MB/s; the first download was slower, 1.5 s). `TAKE_PHOTO` again got no ack with the AP up. `getfilelist` returned **3 files**, not an empty list. **WITHDRAWN in revision 8:** the newest file was stamped 2 407 s before the shot because it was the photo taken with the physical button 40 minutes earlier, not because the glasses' clock is behind; the downloaded image was that button photo, not the BLE shot (§7.1, run 6). The previous Wi-Fi (`SwissNet`) was **not restored within 90 s** this time, whereas it came back in 2–4 s in the other four measurements. |
| R6 | PASS | Button windows again; with timestamps, the start/stop behaviour of §5.5.1. |
| R8 | PASS | Baseline 3/3, median 2.74 s; with the tone 3/3, median 3.00 s (+9 %); throughput 22.7 → 15.9 KB/s (−30 %); mic 49.9 packets/s; no audible glitch; audio recovered. **Two of the three photos taken during playback arrived 500 bytes over the announced size** (0 of 3 in silence in the same run); over all runs 8 of 37 compared captures (22 %) show it, and with so few samples this gives no evidence that A2DP makes it more frequent. |
| R12 | PASS | Join 18.7 s; first frame 1.7 s, 2.8 s, 1.8 s; previous Wi-Fi back after 4 s. |

**Run 5 (release 0.2.7), photo repair confirmed live.** Three runs of `probeBlockerPhotoBle` (15 captures): the repair triggered twice, and each time the received size went back to exactly the announced one (13 592 → 13 092 and 13 496 → 12 996 bytes, both 500 bytes over before). The other 13 captures were clean. Over all runs that compared announced and received sizes, **10 of 52 captures (19 %)** carried the extra 500 bytes. The size check and the JPEG termination check confirm the repair; the repaired images themselves were not saved in this run (the probe now keeps them as `photo_ble_repaired_<n>.jpg`), so that part is still to be checked by eye. The real chunk size is still not known: the repair does not need it. The "window of several chunks" explanation stays a hypothesis.

**Run 6 (release 0.2.7, Wi-Fi probe): the image tested was not the one just shot.** The `TIME` frame was acknowledged in 49 ms, and the newest file, `EVENT/20261129194832736.jpg` (442 772 bytes), was stamped **2 957 s** before the BLE shot. Both numbers (2 407 s earlier, 2 957 s now) are the time elapsed since the **last photo taken with the physical button**, which the gesture probe takes at the end of its run (file stamped 19:05:28 and 19:48:32, i.e. the button presses of the two previous gesture runs to the second). The clock is therefore right, and **a BLE shot with `TAKE_PHOTO` `0x31` does not create a file in the list**: the list contained only what the button had produced. Every Wi-Fi download measured so far (673 KB, 596 KB, 443 KB) was a *button* photo; the timing figures (join, list, throughput) stay valid, the "this is the photo we shot" claim was never true.

What the decompiled app shows (`Command.Param`): `TAKE_PHOTO_THUMBNAIL = 0x30`, used by its home-screen photo button and its voice command `take_photo`; `TAKE_PHOTO_HIGH_QUALITY = 0x31`, used by its AI photo recognition (`onDevicePhotoRecognition`, `onPhotoIdentify`). This tool has only ever sent `0x31`. **[Confirmed in run 7]:** `0x31` returns the 320×180 preview over BLE for the AI and saves nothing; `0x30` takes and stores a photo like the button (ack, `isTakePhoto`, thumbnail-count push). The Wi-Fi probe now takes both, reads the thumbnail count (`0x40` → `0x42`) before and after each, sends `0x30`, and identifies the stored photo by the count and by a file stamped within seconds of the trigger. Storage does **not** need to be erased for this (and this tool never sends the destructive variant of `0x44`).

**The photo repair of release 0.2.6 did not work on real data either.** The two photos of the A2DP phase were 500 bytes over, and the tool printed no repair message. Offline, the same function repairs both saved real anomalous images, so the real stream differs from the model it assumed. The likely reason, **not verified**, is that the real chunks are smaller than 500 bytes, in which case the firmware re-sent a *window* of several chunks and a search for "a chunk equal to the previous one" can never succeed. The repair now ignores chunk boundaries and offsets entirely (it removes one copy of an immediately repeated block whose length is exactly the excess, and only if the result is a terminated JPEG and the repair is unambiguous). It repairs both real images whatever chunk size is assumed (500, 496, 250, 244, 100, 20). If it still does not trigger, the tool now prints why and writes `photo_chunk_trace_<time>.txt`, which will show the real chunk size and offsets.

**The glasses' clock (corrected in revision 8).** Revision 7 said the clock was 40 minutes behind; that was a misreading (see run 6). The decompiled app sends the `TIME` frame (`0x59`: year−2000, month, day, hour, minute, second, in the phone's local time) on **every connect** (`HomeFragment`: `setTime(System.currentTimeMillis())`, right after the battery, customer, device-status and action-sync queries), and the frame this tool builds is identical. The glasses acknowledge it in 49 ms. A driver should send it on connect like the app does.

**Run 7 (release 0.2.8, Wi-Fi probe): the two photo styles are confirmed, and the photo is identified.**

| Measure | Result |
|---|---|
| `TIME` frame | acknowledged in 46 ms |
| `TAKE_PHOTO` `0x31` (AI/preview) | BLE preview of 11 944 bytes; thumbnail count `0006` → `0006`: **nothing stored** |
| `TAKE_PHOTO` `0x30` (stored) | ack in 34 ms, **thumbnail-count push after 2.45 s**, thumbnail count `0006` → `0007`, **no BLE preview frame** |
| Wi-Fi AP | SSID announced after 2.54 s; five empty directed scans; joined in 18.4 s; HTTP answering 21.2 s after the open command; open → downloaded **47 s**; file list of 7 files |
| Identification | newest file `EVENT/20261129205318736.jpg` stamped **+0.16 s after the `0x30` trigger**; the downloaded image is the scene the glasses were looking at (checked by eye) |
| Download | **3200×2400 JPEG, 403 560 bytes, 0.20 s (1.9 MB/s)** |
| Recovery | previous Wi-Fi back after 7 s, internet after 4 s |

So the Wi-Fi photo path is: `TAKE_PHOTO` `0x30` → (count push ≈ 2.4 s) → open AP → join (≈ 18 s) → list → newest file by timestamp → download. The cost is almost entirely the AP start-up; the camera itself and the download are fast. Earlier Wi-Fi runs downloaded button photos, not these; their timing figures remain valid.

**What this changes in the verdict.** The microphone is solid at the 10-minute level. The speaker path is better than feared: A2DP and BLE coexisted on macOS. The camera is the weak point: a 320×180 thumbnail in ≈ 3 s over BLE (with a firmware quirk the client must repair), or a 3200×2400 image in 0.3 s after ≈ 27 s of AP start-up and join, with no way to shoot while the AP is up. Live video works (22 fps) but also waits ≈ 20 s for the AP. What remains open is everything a Mac cannot show: the iOS join prompt, background joins, Android/iOS A2DP pairing and routing, and HFP.

---

## 8. Plan

Each phase has an exit criterion so that it can be stopped honestly.

### 8.1 Measurement tooling (Phase 0 instrument)

*Added in revision 2.* The existing validation tool (`ai-smart-glasses-e09-reverse`, `e09_reverse`, also referred to as `ble_probe`) now has seven opt-in "blocker" probes, one per risk above. They share one convention: raw metrics + explicit thresholds + a JSON report in `./blocker_reports/`.

```bash
# all seven, in order (Wi-Fi probes need the .app bundle: Scripts/make-app-bundle.sh)
./BleProbe.app/Contents/MacOS/BleProbe --blockers
# one probe, decisive soak run, labelled for cross-unit comparison
E09_SOAK_SECONDS=3600 E09_UNIT_LABEL=unit-A swift run e09_reverse --test probeBlockerMicSoak
```

| Probe | Risk | Pass / warn / fail thresholds (encoded in the probe) | Decision it feeds |
|---|---|---|---|
| `probeBlockerIdentity` | R1 | PASS if service `AA12` is advertised; WARN if only name/manufacturer data; FAIL if nothing usable or `AA12` missing after connect | Shape of the fail-closed `ConnectedDeviceMatcher` |
| `probeBlockerMicSoak` | R2 | FAIL on link drop, no stream, stall without recovery, or >1 % decode errors; WARN on stall that auto-restart recovers, rate outside 40–60 pkt/s (50 measured), gap >1 s, unanswered battery query while streaming | "Always-on mic" vs "mic with auto-restart" vs "push-to-talk only" |
| `probeBlockerPhotoBle` | R3a | FAIL if all fail; WARN on any failure, size mismatch or unterminated JPEG, p95 shutter→preview >5 s, or preview <640×480 | Whether the BLE preview is only a thumbnail path |
| `probeBlockerPhotoWifi` | R3b | FAIL if HTTP never ready or no download; WARN on join >15 s, new file >10 s to list, download <100 KB/s, cold open→download >20 s, no capture while AP up | Whether camera is "interactive snapshot" or "background gallery" only; required call order (capture → open AP → list → download) |
| `probeBlockerGestures` | R6 | PASS if ≥3 distinct signatures; WARN for 1–2 or collisions; FAIL if none. A lone `BATTERY_PUSH` is weak evidence and not counted; the control window is 30 s; swipe directions are checked against the assignments | Which input events can be declared |
| `probeBlockerA2dpCoexistence` | R8 | INCONCLUSIVE unless the Mac is unmuted **and** a tone is heard on the glasses before any BLE activity; then FAIL if audio does not recover after BLE activity; WARN on audible glitch, photo success or throughput drop under A2DP, mic rate outside 40–60 | Whether phone → glasses TTS can be declared |
| `probeBlockerRtsp` | R12 | FAIL if no frame, TTFF >8 s or <10 fps; WARN on TTFF >3 s, <15 fps, dropped frames, BLE timeouts during video | Whether to ever declare `canStream` |

**What the instrument cannot tell you:**
- **macOS only.** The iOS "Join network?" prompt, background joins and classic-audio pairing UX are not measurable on a Mac. R3 and R8 stay half-open until repeated on an iPhone (a throwaway app using `NEHotspotConfiguration`, or the Flutter app, would do).
- **One unit / firmware / Mac per report.** Use `E09_UNIT_LABEL` and compare reports.
- **A2DP audibility and gesture performance rely on the operator**; the probes ask and record the answers.
- **Verification status (honest, revision 4):** the probes have run twice against real glasses (§7.1). The first run produced a false A2DP FAIL (Mac muted and not routed to the glasses) and showed that INCONCLUSIVE was printed as "FAILED", that a lone `BATTERY_PUSH` inflated the gesture verdict and that the mic-rate band was centred on a wrong value; all fixed in release 0.2.3. The second run (the universal `.app`, which can obtain Location Services) gave valid results for all seven probes and exposed two more defects, fixed after it: the BLE photo reassembly could not detect a chunk re-sent by the firmware (now repaired using the announced size, verified on the real corrupted capture), and the Wi-Fi join message said "0 other network(s) seen" although the scan is directed and can only ever return the target. Remaining limits: one unit, one Mac, one operator; no iOS/Android/HFP; no glass-to-glass video latency; the 1 h soak is pending.

### 8.2 Phases

**Phase 0 — Spike (≈ 1 week).** Run §8.1 on at least two units, **including the new button windows**, and fill every **[unknown]** marked High with a number. **Build a throwaway iPhone app** (the Flutter client already has an iOS runner and `flutter_blue_plus`; Wi-Fi join needs a small native `NEHotspotConfiguration` channel, or a native SwiftUI app) and measure what a Mac cannot: (1) the "Join network?" prompt and the join time to the glasses' AP, which only beacons ≈ 20 s after the open command; (2) HTTP to `192.168.169.1` bound to the Wi-Fi interface while cellular stays up; (3) classic audio: pair the glasses once in Settings, then check whether `DEVICE_CONNECT_A2DP` (`0x68`) brings the link up by itself and what `AVAudioSession` reports **[inference: untested]**; (4) A2DP playback together with the BLE mic and a BLE photo; (5) BLE in the background (mic stream, reconnection). Requires an Apple developer account for the *Hotspot Configuration* capability **[inference]**.
*Exit:* a short table of measured values replacing the unknowns, and a go / reduced-scope / no-go call per capability.

**Phase 1 — Protocol core + minimal SGC (iOS first) (≈ 2–3 weeks).** Protocol library with unit tests (frame codec, CRC, decoders; reuse the ⭐ captured frames from the spec as golden vectors, plus the photo-chunk repair of §5.3). Swift `Eyevue` driver implementing scan/connect/battery/version/mic in the iOS `SGCManager`. Register the device type and capability profile, add the pairing screen, and run on a physical iPhone with `Simulated`-style no-ops for everything else.
*Exit:* a voice miniapp (for example captions) transcribes speech from E09 audio end to end.

**Phase 2 — Camera (≈ 2–3 weeks, more if R3 comes back WARN/FAIL).** BLE preview path first, then Wi-Fi full-res path with a before/after file diff and `NOT_CLEAR` only, built on the existing hotspot network layer; wire `photo_response`.
*Exit:* a vision miniapp returns a description of a photo taken from the glasses.

**Phase 3 — Audio setup, then Android (≈ 3–4 weeks, more if the iPhone spike gives WARN/FAIL for audio).** `audioSetup` states for A2DP on iOS (user-visible "Pair Audio" step); then the Kotlin driver and Android specifics (SDP cache, aggregated A2DP/HFP state, AP join), which **cannot be tested here without a modern Android phone**.
*Exit:* TTS from a miniapp is heard on the glasses on both OSes, with a photo transfer running at the same time.

**Phase 4 — Input, polish, optional (≈ 2+ weeks).** Observable-gesture mapping with save/restore (R14); wear detection if validated; video recording; decide on streaming (R12). Re-evaluate migrating the wrapper to `GlassesAdapter` once it ships.

Estimated total to a useful audio + camera product on iOS: **~5–7 weeks of focused work after the spike**, and ~3–4 more for Android parity once a test device exists **[inference]**. The tracker evidence argues for the upper end of those ranges for camera and speaker work.

### 8.3 Files to touch in MentraOS (Option A), from the AR99 footprint **[code]**

- `mobile/modules/bluetooth-sdk/android/.../sgcs/Eyevue.kt` *(new)* and `ios/Source/sgcs/Eyevue.swift` *(new)*
- `DeviceManager.kt` / `DeviceManager.swift` — add the selection branch (and the default-wearable checks near `:1593` / `:1133`)
- `types/DeviceModels.kt/.swift`, `utils/Constants.kt/.swift`, `src/BluetoothSdk.types.ts`
- `ConnectedDeviceMatcher.kt/.swift` — advertisement matcher with fail-closed behaviour; add a unit test like `Ar99AdvertisementMatcherTest`
- `mobile/modules/engine/src/types/enums.ts` and `hardware.ts` — `DeviceTypes.EYEVUE` + capability profile (new file `capabilities/eyevue-e09.ts`)
- `mobile/src/app/pairing/*`, `utils/getGlassesImage.tsx`, `components/glasses/*` — model picker, image, strings in `src/i18n/en.ts`
- For the Wi-Fi photo path: study `engine/src/services/asg/localNetworkTransport.ts` and `mobile/modules/glasses-media` (hotspot ownership, scoped networking) before writing any new join code
- Follow `mobile/AGENTS.md`: never run `expo prebuild --clean`; verify with `bun test`, `bun compile`, `bun lint` and `../scripts/check-android-compile.sh bluetooth-sdk`

---

## 9. Bottom line

The premise holds: the E09's useful surface is a microphone, a camera and A2DP audio, and MentraOS 3.5.0 already knows how to run a miniapp ecosystem on top of exactly such a device (Mentra Live). The adapter itself is a modest, well-bounded piece of work. What decides the product is not the adapter but what the two secondary radios deliver. MentraOS' own tracker shows that the glasses' Wi-Fi hotspot and classic-Bluetooth audio are where even the first-party device keeps needing fixes, so the measurements that matter are: **mic stream endurance, photo latency and reliability over the glasses' Wi-Fi, whether A2DP and BLE transfers coexist, and how the glasses are reliably recognised at scan time.** Run the Phase 0 campaign first (§8.1); if those come back acceptable, proceed with Option A, and expect camera and speaker to be the long poles.

---

## 10. Revision history

**Revision 9 (2026-11-29)** — photo styles confirmed on hardware:

| # | Change | Why |
|---|---|---|
| C44 | §7.1 run 7: `0x31` stores nothing, `0x30` stores a photo (count `0006` → `0007`, push at 2.45 s, no BLE preview); the newest file is stamped +0.16 s from the trigger and is the shot | Run 7, image checked by eye |
| C45 | §5.3 recommended design rewritten around the two styles; photo identification declared solved; "[Inference, to verify]" in run 6 marked confirmed | Run 7 |

**Revision 8 (2026-11-29)** — repair confirmed live; two revision-7 claims withdrawn:

| # | Change | Why |
|---|---|---|
| C41 | **C37 withdrawn**: the glasses' clock is not 40 minutes behind; the app sends the same `TIME` frame on every connect | The newest file was the last button photo; the offset equals the time since that press |
| C42 | §7.1 run 6: every Wi-Fi download so far was a button photo, not the BLE shot; `TAKE_PHOTO` `0x31` stores no file | File stamps match the button presses to the second |
| C43 | The app's two photo styles (`0x30` stored/thumbnail, `0x31` high quality/AI) documented from the decompiled source; Wi-Fi probe reworked to use both and identify by thumbnail count and timestamp | Decompiled `Command.Param`, `HomeFragment`, `EyevueAiService` |
| C39 | §7.1 run 5: the rewritten repair triggered twice on real captures and restored the announced size exactly; re-sent block now 10 of 52 compared captures | Three live runs |
| C40 | The probe saves repaired images (`photo_ble_repaired_<n>.jpg`) | The repair was checked by size only, not yet by eye |

**Revision 7 (2026-11-29)** — button events resolved, repair rewritten, clock sync:

| # | Change | Why |
|---|---|---|
| C34 | §5.5.1: with timestamps, a recording's start is announced and its stop is not (only the new-file push follows); a driver must keep its own recording state | Run 4 |
| C35 | §7.1 run 4; compared captures with the extra 500 bytes now 8 of 37 (22 %) | Run 4 |
| C36 | The photo repair of 0.2.6 failed again on real data; rewritten without any assumption on chunk size or offsets, plus console diagnosis and a chunk trace file | The two A2DP photos were not repaired |
| C37 | The glasses' clock is 40 minutes behind and a `TIME` (`0x59`) frame exists; the Wi-Fi probe now sets it | Photo identification by timestamp needs a usable clock |
| C38 | The Mac failed to rejoin its Wi-Fi within 90 s once (four other measurements: 2–4 s) | Run 4 |

**Revision 6 (2026-11-29)** — button measured, photo repair corrected:

| # | Change | Why |
|---|---|---|
| C29 | §5.5.1: button measured over BLE (three distinct signatures, flag names `isTakePhoto`/`isTakeVideo`/`isTakeAudio`); speculative mapping replaced; photo trigger visible over BLE | Run 3 |
| C30 | §7.1 run 3: re-sent chunk now 6 of 20 captures, can be the first chunk; the 0.2.4 repair did not trigger on real data and is fixed but unverified | The real captures contradicted my assumption about contiguous offsets |
| C31 | R3b: storage found empty (unexplained); probe reworked to capture before opening the AP and to compare file and shot timestamps | An inconclusive run and a missing identification test |
| C32 | Bogus "PASS" line printed after an INCONCLUSIVE verdict removed from all probes | The R3b console showed PASS next to INCONCLUSIVE |
| C33 | Gesture probe records per-event timestamps | The video/audio windows hid whether the one event was a start or a stop |

**Revision 5 (2026-11-29)** — physical button and iOS-only testing:

| # | Change | Why |
|---|---|---|
| C25 | New §5.5.1: the physical button on the right arm (power, photo, video, audio recording); the photo trigger question is answered | Owner's information; two runs had only tested the touch surface |
| C26 | §5.5 table, R6 and §7.1: the "photo trigger unknown" statements corrected (it is the button, which the windows did not include) | Revision 4 treated an untested input as a negative result |
| C27 | `probeBlockerGestures` gains button windows (single, double, triple press; skippable; long press excluded) | To learn whether the button's actions are visible over BLE |
| C28 | §1 recommended path and §8.2 re-planned iOS-first; Phase 0 gains an iPhone spike (join prompt, interface-bound HTTP, classic audio pairing and `0x68`, A2DP + BLE, background BLE); Android work marked as needing a test device | The owner has no modern Android phone |

**Revision 4 (2026-11-29)** — second hardware run, with all seven probes valid:

| # | Change | Why |
|---|---|---|
| C19 | §7.1 rewritten around two runs; R3b, R8 and R12 now have measurements | The universal `.app` can obtain Location Services, `ffmpeg` was installed, and the Mac was routed to the glasses |
| C20 | §1 verdicts: speaker coexistence OK on macOS; photo path quantified; streaming 🔴 → 🟡; gestures reduced to what two runs reproduce | Measured |
| C21 | §5.3: chunk payload is 500 bytes, not 496; new finding that the firmware re-sends a chunk in ≈ 27 % of captures (4 of 15 compared); Wi-Fi timeline filled in (AP beaconing ≈ 18–20 s after the open command, 673 KB image, 53 s cold); camera unusable while the AP is up; photo identification still open | Measured, and the corrupted image was inspected |
| C22 | §5.4: coexistence measured (not reproduced on macOS); R8 FAIL withdrawn in revision 3 is now superseded by a valid PASS | Valid run |
| C23 | §5.5: head gestures and wear detection declared unusable; `BATTERY_PUSH` is periodic noise; my revision-3 reading of `isPlayMusic` as accompanying every volume event was wrong (absent in run 2) | The 30 s control window and a second run |
| C24 | §8.1: verification status rewritten; two tool defects found and fixed (re-sent chunk repair; directed-scan message) | Found by this run |

**Revision 3 (2026-11-29)** — first run of the blocker probes on real glasses:

| # | Change | Why |
|---|---|---|
| C13 | New §7.1 with every measured value and the gesture matrix; §7 table rows R1, R2, R3, R6, R8, R12 annotated | First hardware data |
| C14 | §5.2: mic rate corrected from "~40 packets/s" to 50 packets/s (40 bytes each) and the soak result added | Measured 49–51 packets/s over 301 s; my earlier figure was wrong |
| C15 | §5.3: BLE preview latency, size and throughput filled in; SSID announcement delay and SSID format added; the 500-byte size anomaly recorded | Measured |
| C16 | §5.5: head gestures downgraded to unproven; photo trigger narrowed (none of the tested gestures); swipe direction contradiction recorded | Measured; the first tool verdict had counted a lone `BATTERY_PUSH` as a signal |
| C17 | R8 result **withdrawn**: the FAIL came from a muted Mac with the glasses not set as output | A conclusion drawn from an invalid run would have wrongly suggested the #1233 failure class exists on the E09 |
| C18 | §8.1: thresholds and verification-status paragraph rewritten; tool fixes listed; the outdated ONNX remark removed | The probes have run; the dependency was vendored |

**Revision 2 (2026-11-28)** — corrections and additions requested after searching the MentraOS tracker:

| # | Change | Why |
|---|---|---|
| C1 | New §2.4 "Field evidence from the MentraOS tracker", with method and limits | Revision 1 had no field evidence; requested searches for hotspot photos, RTSP and A2DP |
| C2 | §1 verdicts for Speaker, Photo and Streaming reworded; streaming changed from "pure gap" to "gap with a reusable seam" | Hotspot and A2DP are fragile in MentraOS' own history; `glasses-media` provides a phone-side receiver, an H.264 passthrough and a phone WHIP publisher |
| C3 | §5.3: removed the muddled sentence about the AP "roles being reversed"; replaced it with the actual reuse boundary (network ownership layer reusable, HTTP API differs: port 8089 vs the default HTTP port) | Revision 1 was unclear and partly speculative |
| C4 | §5.3: "Android `WifiNetworkSpecifier` may keep cellular" **[inference]** replaced by what the code documents (scoped SoftAP networking, "Wi-Fi carries the glasses link; cellular carries the call") | Now supported by `glasses-media/README.md` |
| C5 | §5.3: dropped the "phone remuxes RTSP to RTMP" idea; replaced with RTSP client → `glasses-media` → WHIP publisher | RTMP/remux was not the closest existing path; no RTSP prior art exists |
| C6 | §5.4 rewritten: removed the over-simple "Android attach from bond / iOS needs_user" and the unsupported claim that iOS "cannot initiate" classic pairing; replaced with the documented Android SDP/state issues, the iOS "Pair Audio" step, and explicit unknowns (CTKD, A2DP+BLE coexistence) | The tracker showed my revision-1 statement was too confident |
| C7 | §5.5: added the media-key side-effect trap (#3528/#4802) and persistent-setting consequence | Not considered in revision 1 |
| C8 | §5.2/§5.3: latency rows now say **[unknown]** with the probe that measures them (revision 1 had a "~1–3 s" guess for BLE and none for Wi-Fi, presented in a table) | A guess in a results table reads as data |
| C9 | §7: R3, R6, R8 re-rated or re-worded; R12, R13, R14 added; new "probe" column | New evidence; every risk now has an instrument |
| C10 | §8: Phase 0 replaced by §8.1 measurement tooling with encoded thresholds and an explicit list of what it cannot measure; effort notes adjusted for R3/R8 | Requested test-app update |
| C11 | §6 note 9 added ("never trust connected alone") | Mentra's "Connected lies" history (#3131) |
| C12 | §2.2: stated explicitly that `GlassesAdapter` is not in the checkout *as of today*, although "end of 2026" is two weeks away | Revision 1 only quoted the doc |

**Revision 1 (2026-11-28)** — initial analysis.
