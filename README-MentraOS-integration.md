# EYEVUE E09 × MentraOS — verified facts for a "glass adapter"

This document records what has been **verified** about driving the EYEVUE E09 glasses from MentraOS, and **how** each fact was verified. It contains no plan, no effort estimate and no history of earlier drafts (see `git log` for that). What is not verified is listed in [§6](#6-not-verified), and nowhere else.

**MentraOS version read:** 3.5.0 (`MentraOS/package.json`)
**Glasses protocol reference:** [`REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md`](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md) v2.1

---

## 1. How facts were verified

| Label | Meaning |
|---|---|
| **[code]** | Read in the MentraOS 3.5.0 checkout of this workspace (`MentraOS/`); the file is cited. |
| **[tracker]** | Read in the public MentraOS GitHub issues and pull requests with `gh search issues` / `gh search prs` on `Mentra-Community/MentraOS` on 2026-11-28, then by reading the bodies of the hits cited. Multi-word queries often returned nothing while single words did, so the search is not exhaustive. A PR description is a claim by its author, not a measurement. Nothing in it concerns the E09. |
| **[decompiled]** | Read in the decompiled official Android app (`reverse/com.eyevue.glassapp/sources`, JADX output): the class and, where useful, the line are cited. |
| **[spec]** | Stated by the E09 protocol document, which records earlier tests on real glasses. Not re-measured for this document. |
| **[hardware]** | Measured with the `e09_reverse` tool (`BleProbe.app`, releases 0.2.0–0.2.8 of [`ai-smart-glasses-e09-reverse`](https://github.com/sctg-development/ai-smart-glasses-e09-reverse)). Its "blocker" probes write one JSON report per run in `blocker_reports/`; every number below comes from those reports or from the console output of the same runs. |

**Measurement conditions for every [hardware] fact:** one E09 unit (`E09-5DD9`; BT 1.5.4, ISP 1.3.4, project `T1`, customer `0313`), one Mac (macOS 15.8.3, Intel), one operator, several sessions on 2026-11-29. **No other unit, no other firmware, no iPhone, no Android phone was tested.** Counts of runs and captures are given with each fact. Operator-dependent items (what was heard, what was pressed) are the operator's report.

---

## 2. MentraOS 3.5.0

### 2.1 Driver abstraction — in-tree only **[code]**

- Every pair of glasses is driven through one abstract class, `SGCManager` (Kotlin: `mobile/modules/bluetooth-sdk/android/.../sgcs/SGCManager.kt`; Swift: `ios/Source/sgcs/SGCManager.swift`). Concrete drivers exist for G1, G2, Mentra Live, Nex, Mach1/Z100, Nimo, AR99 and a `Simulated` stub.
- The driver is chosen by a hard-coded `if/else` chain on the device-type string (`DeviceManager.kt` ~line 1387, e.g. `else if (wearable.contains(DeviceTypes.AR99)) { sgc = Ar99() }`; the iOS file has the same chain at `DeviceManager.swift:778`). A repository-wide search finds no plugin or registry mechanism.
- Most optional `SGCManager` methods have default no-ops or explicit "unsupported" errors; `Simulated.kt` (228 lines) is a template for a no-op driver.
- Licence: Apache 2.0 (`MentraOS/LICENSE`). `glasses-compatibility.md` says a device must not be listed as supported until validated, and that AR99 pairing fails closed on unknown identifiers.

### 2.2 The announced `GlassesAdapter` — documentation only **[code]**

`mintlify-docs/glasses-oems/overview.mdx` describes a TypeScript `GlassesAdapter` (`scan`, `connect`, `displayText`, `setMicEnabled`, `onAudio`, `onInputEvent`, …) registered with `registerGlassesAdapter(adapter)` and "planned for release by the end of 2026". A repository-wide grep finds `GlassesAdapter` / `registerGlassesAdapter` only in that file. Its worked example is a display + mic + touchpad + IMU device with `camera: null`; the documented surface has no camera, photo or Wi-Fi-media method.

### 2.3 The AR99 precedent **[code]**

AR99 is a third-party device added to the tree. It touches: native drivers `sgcs/Ar99.java` (2,653 lines) and `sgcs/Ar99.swift` (2,450 lines) with `ar99/ota/*`, `Ar99OpusPcmDecoder.java` and `Ar99AdvertisementMatcherTest.java`; registration in `DeviceManager.kt/.swift`, `DeviceModels.kt/.swift`, `Constants.kt/.swift`, `ConnectedDeviceMatcher.kt/.swift`, `MentraBluetoothSDK.swift`; TypeScript in `engine/src/types/enums.ts` (`DeviceTypes.AR99`), `engine/src/types/hardware.ts` and about ten UI files under `mobile/src`. Its `uploadPhoto` only logs "not implemented for AR99 yet" (`Ar99.java:437`). `Ar99OpusPcmDecoder` uses the `io.github.jaredmdobson` Opus library at 16 kHz mono with an AR99-specific framing (8-byte header, 48-byte frames, `00 00 00 28` prefix); on iOS AR99 decodes with `AVAudioConverter` (`kAudioFormatOpus`).

### 2.4 Capability model, audio and camera interfaces **[code]**

- Capabilities are declared in `mobile/modules/engine/src/types/hardware.ts`; the closest existing profile is Mentra Live (`engine/src/types/capabilities/mentra-live.ts`): camera, one mic, one speaker, button, no display. Miniapps are filtered by the existing `HardwareRequirement` mechanism.
- Microphone: `SGCManager.setMicEnabled(Boolean)`; PCM goes to `DeviceManager.handlePcm(ByteArray)`, which fans out to `WakeWordDetector`, `SpeechActivityDetector`, the cloud uplink and on-device transcription.
- Camera: `uploadPhoto(PhotoRequest)`; the request carries `requestId`, `size`, `webhookUrl`, `authToken`, `compress`, `save`, `sound`; results return through `Bridge.sendPhotoResponse` / `sendPhotoError` as `photo_response` events consumed by `DeviceEventRouter` and `PhonePhotoCoordinator`.
- Speaker: miniapp audio is played by `AudioPlaybackService` on the phone. An `audioSetup` status (`idle`, `connecting`, `connected`, `needs_user: connect_in_settings`) exists for glasses whose audio is a user-visible classic link (`GlassesAudioSetupPolicy.kt`).
- Media plumbing (`mobile/modules/glasses-media/README.md`): on iOS `GlassesHotspotNetwork` owns hotspot association for OTA, gallery and media (persistent `NEHotspotConfiguration`, removes other pairs' configs, CoreWLAN for iOS-on-Mac); on Android SoftAP networking is scoped; "Wi-Fi carries the glasses link; cellular carries the call". It includes a phone-side receiver delivering decoded I420/PCM, an Android H.264 passthrough mode that forwards the glasses' stream without re-encoding, and a managed relay where the phone publishes WHIP to Cloudflare with audio from the BLE mic.
- Mentra Live's gallery server is its own HTTP API on port 8089 (see #4106 below).

---

## 3. What the MentraOS tracker shows **[tracker]**

| Topic | Evidence |
|---|---|
| **Photos/media over a glasses hotspot** | This is Mentra Live's *Gallery sync*; its HTTP server binds port 8089 (#4106). #2142 (closed; checklist still has unchecked items) lists iOS sync hanging while the phone's own hotspot is on, a hang if the user waits more than 60 s to tap "Join", about 10 % intermittent failures, photos that failed or never reached the camera roll (#2873, #2158, #2357), hotspot left on after sync. Hardening in Oct 2026: #4687 (close Gallery-owned hotspots after failed sync), #4689 (retry up to 3× an iOS `NEHotspotConfiguration` internal error "code 8"; root cause stated as unknown, hardware qualification requested, no pass claimed), #4776 and #4536 (recover joins/hotspot after native failures; #4536 still open). |
| **iOS join prompt** | iOS asks "Join network?" at each sync (#1125, closed: Wi-Fi Direct would avoid it but needs Apple's MFi programme; #1845: users must be told to tap "Join"). |
| **RTSP** | No issue or PR matches `rtsp`, `rtsp stream` or `h264`. Streaming vocabulary is RTMP (#565, #1519, #2756…), SRT (default), WHIP/WHEP and Cloudflare (#3927, #4024). |
| **A2DP / classic audio** | #1233 (closed): a BLE photo transfer during A2DP playback silenced the audio until the glasses were rebooted; workaround: forcing HFP. #4775 (merged): Android's cached SDP data held only a zero UUID so `connect()` was rejected with "Remote does not have A2DP Sink UUID"; fix: refresh SDP once. #3916 (merged): A2DP/HFP state aggregated into one flag, not hardware-tested. #4778 (merged): disconnect Android audio after BLE loss. #4636 (merged): iOS "Pair Audio" can stay blocked with no matching CoreAudio device while Settings says connected (diagnostics only). #3131 (closed): classic reported "Connected" before the MCU had booted. |
| **Media keys from gestures** | #3528 (merged): a Mentra Live double-tap emits an AVRCP *Play*, which resumed a finished TTS clip in the phone's player. #4802 (merged): firmware command `setTouchGestureDefaultBehaviorEnabled(gesture, enabled)` suppresses the stock action per gesture, is acknowledged, resets on disconnect/reboot and needs newer firmware. |
| **Ownership / security** | #3131: Mentra identified open advertising ("anyone can pair with anyone's glasses"), the discoverable classic radio and the lost-phone case, and redesigned pairing (accept-list advertising, pairing mode, ownership transfer with media wipe). |
| **BLE bulk speed** | #2780: Mentra Live BLE image transfer went from ~15 to ~55 KB/s, limited by a BES↔MTK UART baud rate. |

---

## 4. Facts about the E09

### 4.1 Identification at scan time **[hardware]** (`probeBlockerIdentity`; advertisement also seen in every other run)

- Local name `E09-5DD9` (`E09-` + 4 hex digits). `advertisedServices` was empty in every read: **the `AA12` service is not advertised.**
- Manufacturer data: 29 bytes, company ID `0x05D6` (`d6 05`). In all reads, the first 13 bytes (company ID, fixed bytes, name suffix: `d6 05 01 68 20 63 22 c2 04 02 00 5d d9`) were identical; bytes 13, 14, 17 and 21–28 (0-based) varied between reads.
- After connecting: services `AE00` (`AE01` write-without-response, `AE02` notify), `AA12` (`AA13` write, `AA14` notify, `AA15` notify) and the standard battery service `180F` (`2A19` read/notify). The purpose of `AE00` was not investigated.
- Device information queried over `AA12`: project `T1`, customer `0313` (raw PID/VID `54 31 00 00 30 33 31 33`), device version 2, BT 1.5.4, ISP 1.3.4, capability mask `0x0000040A`.

### 4.2 Microphone **[hardware]** (`probeBlockerMicSoak`, four runs of 301 s whose reports were read)

- `APP_START_VOICE_RECOGNITION` (`0x57`) produced 15 016, 15 042, 15 024 and 15 028 packets: **49–51 packets/s (median 50), 40 bytes each** (600 640 bytes in the first run), i.e. one 20 ms Opus frame per packet, about 16 kbit/s.
- In the four runs: no stall, no Opus decode error, no disconnect. Largest gap between packets in the two reports inspected for it: 46 ms and 59 ms (95th percentile 30 ms). The first run's firmware markers contained no wake-word marker (`0x97`/`0x99`).
- Battery readings before/after: 82 → 82 % and 66 → 65 %; the resolution is 1 %, so no drain rate can be derived from five minutes.
- Per [spec], the stream is app-controlled (`0x57` start, `0x56` stop) and the glasses give no end-of-speech signal.

### 4.3 BLE preview photo — `TAKE_PHOTO` (`0x22`) with parameter `0x31` **[hardware]** (`probeBlockerPhotoBle`, nine runs of 5 captures, plus the photos taken by the other probes)

- Every capture completed (no failed transfer). Always a **320×180 JPEG**, 11–20 KB.
- Shutter → complete preview: **2.7–3.2 s**, of which about 2.2 s elapse before the first chunk, then 0.5–1.0 s of transfer at about 20–26 KB/s. The ack arrives in 36–73 ms.
- **It stores nothing on the glasses**: the thumbnail count read with `0x40` stayed `0006` → `0006` after a `0x31` shot (§4.4).
- [decompiled] This is the style the official app's AI photo recognition uses (`EyevueAiService`: `onDevicePhotoRecognition`, line 161, and `onPhotoIdentify`, line 298, call `takePhoto(Command.Param.TAKE_PHOTO_HIGH_QUALITY)`; `Command.java`: `TAKE_PHOTO_HIGH_QUALITY = 49`).

### 4.4 Stored photo — `TAKE_PHOTO` with parameter `0x30` **[hardware]** (`probeBlockerPhotoWifi`, one run) and **[decompiled]**

- [decompiled] `Command.java`: `TAKE_PHOTO_THUMBNAIL = 48` (`0x30`), `TAKE_PHOTO = 34` (`0x22`), `APP_PULL_THUMBNAIL_COUNT = 64` (`0x40`), `APP_RECEIVE_THUMBNAIL_COUNT = 66` (`0x42`). The official app's home-screen photo button (`HomeFragment:217`) and its voice command `take_photo` (`EyevueAiService:232`) send `0x30`.
- Measured in one run: ack after 34 ms; a **thumbnail-count push (`0x42`) after 2.45 s**; the count read with `0x40` went `0006` → `0007`; **no BLE preview frame** followed.
- After opening the access point, the newest file in the list (`EVENT/20261129205318736.jpg`) was stamped **0.16 s after the `0x30` trigger**, and the downloaded image (3200×2400, 403 560 bytes) shows the scene the glasses were looking at (checked by eye). This is a single run.
- Earlier Wi-Fi runs used `0x31` and downloaded the newest listed file; those files were stamped 2 407 s and 2 957 s before the BLE shot, which matches the time elapsed since the last physical-button photo (the button windows of the preceding gesture runs, within seconds). The download timings of those runs are still valid; the images were not the probe's own shots.

### 4.5 A block of a BLE photo is sometimes re-sent **[hardware]**

- Method: the probe compares the size announced in `PHOTO_START` (bytes 2–3 of its payload, big-endian) with the number of bytes received, over every capture where both were printed.
- **10 of 54 captures (19 %)** arrived exactly 500 bytes over the announced size (runs of `probeBlockerPhotoBle`: 8 of 40; A2DP probe: 2 of 11, both taken during playback; Wi-Fi probe shots: 0 of 3). The other captures matched exactly.
- Inspecting three saved affected captures: two consecutive 500-byte blocks, aligned on multiples of 500 from the start, are byte-identical (about 208 distinct byte values each, so not padding). The duplicate was the first block in one capture and a later block in the others. In the one inspected visually, the image has a band of noise and a displaced picture.
- The real chunk size is not known; the 500-byte figure is the size of the duplicated block.
- Repair: concatenating the chunk payloads in arrival order and removing one copy of the immediately repeated block whose length equals `received − announced` restores the announced size and a JPEG ending with the EOI marker. Checked offline on two saved real captures for assumed chunk sizes of 500, 496, 250, 244, 100 and 20 bytes (all repaired to the announced size); the earlier, visibly corrupt capture, repaired offline, gives a clean image; and live: in three runs (15 captures) the repair triggered twice and each time the received size returned exactly to the announced one (13 592 → 13 092 and 13 496 → 12 996 bytes). The repaired live images were not inspected by eye.
- An earlier repair that compared each chunk with the previous one and required contiguous declared offsets did nothing on real captures; the declared offsets and chunk boundaries are therefore not reliable for this purpose.

### 4.6 Wi-Fi access point and full-resolution photo **[hardware]** (`probeBlockerPhotoWifi`, five runs)

- The SSID (`DH-TwI-593BB8`) is announced over BLE **2.53–2.55 s** after the open command (`CMD_OPEN_WIFI` `0x39`); it has no visible relation to the BLE name (`E09-5DD9`). Password `12345678` and base URL `http://192.168.169.1/` per [spec].
- The access point does not answer a directed scan until about **18–20 s** after the open command: the first four or five scans were empty in every run; the Mac joined after **18.3–21.7 s** (five runs). HTTP answered 21.2 and 27.1 s after the open command (two runs where it was timed).
- File list (`/app/getfilelist`): 0.10 s. Download of the 3200×2400 JPEG (403 560 to 672 920 bytes depending on the scene): **0.20–0.44 s**, 1.2–2.1 MB/s (the first download of a run was sometimes slower: 377 KB/s and 1.5 s once).
- **Open command → file downloaded: 47–53 s** (four runs).
- **`TAKE_PHOTO` got no ack while the access point was up** (every run). The order must therefore be: take the photo, then open the access point.
- Leaving the access point: the Mac's previous Wi-Fi was back after 2–7 s in 7 of 8 measurements (Wi-Fi and RTSP probes) and **not within 90 s once**; internet was back after 0–4 s.
- Not verified here: how a phone would join (see §6).

### 4.7 Live preview over RTSP **[hardware]** (`probeBlockerRtsp`, three runs; frames read with `ffmpeg`)

- Join after 18.2, 18.5 and 18.7 s (same access point behaviour as §4.6).
- Time to first frame, three attempts per run: 6.90 / 1.38 / 1.38 s, 4.36 / 1.39 / 1.45 s and 1.66 / 2.84 / 1.76 s. From the open command to the first frame (one run): 33.5 s.
- Sustained rate in the first run: **22 fps** (323 frames). BLE stayed responsive while video ran (battery queries answered in 21–28 ms, no timeout; first run).
- Stream format per [spec]: RTSP, H.264, 1600×1200. Glass-to-glass latency and dropped frames were not measured.

### 4.8 Classic audio (A2DP) together with BLE **[hardware]** (`probeBlockerA2dpCoexistence`, two valid runs; macOS as audio source; operator listening)

- The glasses appear in the Mac's audio outputs as a classic Bluetooth device with the same name as their BLE name (`E09-5DD9`; `system_profiler SPAudioDataType`). The Mac volume was checked unmuted and a tone was heard on the glasses before any BLE activity in both runs.
- With a 440 Hz tone playing to the glasses: all BLE photos completed (3/3 in each run); median photo time 3.22 s against 2.87 s in silence, and 3.00 s against 2.74 s (+12 % and +9 %); throughput 16.4 against 22.3 KB/s and 15.9 against 22.7 KB/s; the BLE microphone stream ran at 49.9 packets/s for 20 s; the operator heard no cut or glitch, and a tone played afterwards was heard. **The Mentra Live failure of #1233 did not appear.**
- One of three baseline photos failed in silence, before any audio, in the first run; the cause was not investigated.
- Per [spec], there is no BLE path to send audio to the glasses; `DEVICE_CONNECT_A2DP` (`0x68`) is the command that triggers the classic link.

### 4.9 Physical button **[hardware]** (`probeBlockerGestures`, two runs) and owner's report

- Owner's report (not measured by the tool): the button is on the right temple; with the glasses off a long press powers them on ("Power ON" voice); with them on, a short press takes a photo (shutter sound), a double press starts a video recording and a press stops it, a triple press starts an audio recording and a press stops it (two close notes on start, reversed on stop).
- Measured over BLE, same result in both runs (apart from a periodic `BATTERY_PUSH` in one window):

  | Press | BLE events in the window |
  |---|---|
  | single | `ACTION_SYNC{isTakePhoto}`, `TAKE_PHOTO` ack (`0x22`), thumbnail-count push (`0x42`); no preview transfer on `AA15` |
  | double, then one press | `ACTION_SYNC{isTakeVideo}`, `RECORD_VIDEO_EVENT` (`0x23`), thumbnail-count push — each once |
  | triple, then one press | `ACTION_SYNC{isTakeAudio}`, `RECORD_AUDIO_EVENT` (`0x34`), thumbnail-count push — each once |

- Timestamps in the second run (seconds from the start of each window, which includes the operator's reaction time): single press: ack and `isTakePhoto` at 2.78 s, count push at 5.21 s; double press: `RECORD_VIDEO_EVENT` and `isTakeVideo` at 4.15 s, count push at 9.99 s; triple press: `RECORD_AUDIO_EVENT` and `isTakeAudio` at 2.63 s, count push at 13.64 s. The operator started and stopped each recording inside its window, yet only one `RECORD_*` event appeared: **the stop press produced no event of its own**; a thumbnail-count push followed later.
- The long press with the glasses on was deliberately not tested.

### 4.10 Touch surface **[hardware]** (`probeBlockerGestures`, two runs; operator performing each gesture) and **[spec]**

- Per [spec], the gesture-configuration commands `0x07`–`0x11` never notify; effects appear as spontaneous notifications. Assignments read back by the probe: click = play/pause, double tap = next track, triple tap = previous track, swipe forward = "volume down", swipe backward = "volume up" (the labels come from the tool's mapping of the parameter codes).
- Events observed (run 1 with a 10 s control window / run 2 with a 30 s control window):

  | Gesture | Run 1 | Run 2 |
  |---|---|---|
  | nothing (control) | nothing | `BATTERY_PUSH` ×2 |
  | swipe forward | `isVolumeUp` ×4 (+ `isPlayMusic`) | `isVolumeUp` ×3, `isVolumeDown` ×1, `SOUND_VOLUME_PUSH` ×4 |
  | swipe backward | `isVolumeDown` ×3 (+ `isPlayMusic`) | `isVolumeDown` ×4, `SOUND_VOLUME_PUSH` ×4 |
  | single tap | `isPlayMusic` ×3 | `isPlayMusic` ×4 |
  | double tap | `isPlayMusic` ×1 | nothing |
  | triple tap | nothing | nothing |
  | long press | nothing | `BATTERY_PUSH` ×1 |
  | nod | `BATTERY_PUSH` ×1 | `BATTERY_PUSH` ×1 |
  | shake | `BATTERY_PUSH` ×1 | nothing |
  | take off / put on | `isVolumeUp` + `isPlayMusic` + `BATTERY_PUSH` + `SOUND_VOLUME_PUSH` | nothing |

- `BATTERY_PUSH` arrives on its own (twice in the 30 s control window). Swipe forward and swipe backward reported the **opposite** volume flag to the configured assignment in both runs. `isPlayMusic` accompanied the swipes in run 1 and not in run 2. Only swipe forward, swipe backward and single tap were reproducible across the two runs.
- [spec] Media-assigned gestures also drive the phone's media session over AVRCP, and the gesture assignment is a persistent device setting.

### 4.11 Clock **[decompiled]** and **[hardware]**

- [decompiled] `SendCommandViaBle.assemble0x59CmdWithSecondTimestamp` builds the frame `AB 55 00 08 59` + six bytes (year − 2000 using the constant `ij1.M2 = -2000`, month + 1, day, hour, minute, second, from a `Calendar` in the phone's local time) + a byte-sum checksum. `HomeFragment` (connect handler, line 983) calls `setTime(System.currentTimeMillis())` after the battery, customer, device-status and action-sync queries. The frame built by `e09_reverse` is the same (per [spec] §12.3).
- [hardware] The glasses acknowledged the frame in 49 ms and 46 ms (two runs). Files in the glasses' list are named with their clock (`EVENT/yyyyMMddHHmmssSSS.jpg`); the stored photo of §4.4 was stamped within 0.16 s of the Mac's time at the trigger, and two earlier button photos were stamped within seconds of the button windows of the gesture runs.

### 4.12 Other facts from the protocol document **[spec]**

- Command frames: `AB 55` (phone → glasses) and `AC 55` (glasses → phone), a byte-sum checksum (not a CRC); photo/file frames use a different framing on `AA15`.
- The Wi-Fi access point password is the same fixed value on every unit; the destructive variant of `FILE_DOWNLOAD_FINISH` (`0x44`, "CLEAR") deletes media on the glasses. The `e09_reverse` probes always send the non-destructive variant.
- No display command exists in the 65-command table.
- Two battery encodings exist (query response and spontaneous push); the voice-assistant status uses inverted bits; the capability bitmask varies per unit.

---

## 5. What follows for a MentraOS driver

Direct readings of the facts above, not measured separately:

- **Scan matching:** the name prefix `E09-` and the company ID `0x05D6` are the only stable static discriminators (§4.1); `AA12` and project `T1` can only be checked after connecting. MentraOS' own policy is to fail closed (§2.1).
- **Microphone:** `setMicEnabled(true/false)` maps to `0x57`/`0x56`, and each `0x46` notification (one 40-byte Opus frame at 16 kHz mono) to Opus decode → `handlePcm()` (§2.4, §4.2). End-of-speech detection already happens on the phone in `SpeechActivityDetector`.
- **Photo:** two distinct paths exist (§4.3, §4.4). `0x31` returns a 320×180 preview over BLE and stores nothing; `0x30` stores a photo, announced by a thumbnail-count push, which can then be fetched over Wi-Fi in order: shot → open access point → list → newest file (identified by its timestamp and the count) → download. The client must remove a re-sent block from BLE previews (§4.5) and must not rely on declared offsets or on the announced size alone.
- **Wi-Fi access point:** the time before it can be joined (≈ 18–20 s) dominates the cost; capture and download are fast (§4.6). MentraOS already has hotspot-joining code for iOS and Android (§2.4), and the tracker shows that this path needed repeated fixes on Mentra Live (§3).
- **Recording state:** the button reports the start of a video or audio recording but not its stop (§4.9); a driver that wants to know must keep its own state, and it learns of the saved file from the thumbnail-count push.
- **Touch input:** only swipe forward, swipe backward and single tap are reproducible (§4.10); the swipe direction cannot be read from the configured assignment.
- **Gestures and the phone's media session:** the same media-key side effect that MentraOS hit on Mentra Live (§3) applies to gestures assigned to media actions.
- **Clock:** the official app sends the clock on every connect (§4.11); a driver can do the same.
- **Capabilities:** no display command exists (§4.12); a camera, one microphone and a phone-routed speaker exist. These are the same fields as in Mentra Live's profile (§2.4).
- **Streaming:** MentraOS has no RTSP receiver (§3); the E09 serves RTSP (§4.7); MentraOS has a phone-side receiver boundary for decoded frames and an H.264 passthrough (§2.4).
- **`GlassesAdapter`:** it is not in the checkout and its documented surface has no camera (§2.2).

---

## 6. Not verified

- Anything on iOS or Android: the "Join network?" prompt and background joins, `NEHotspotConfiguration` behaviour with this access point, A2DP pairing and routing, whether `DEVICE_CONNECT_A2DP` (`0x68`) brings the classic link up on a phone, HFP arbitration. (No Android phone is available; an iPhone is.)
- A second unit, other firmware versions, other Macs: every [hardware] fact is one unit.
- The one-hour microphone soak (the four runs total about 20 minutes) and battery drain.
- Glass-to-glass video latency, dropped frames, whether the RTSP server can produce a key frame on demand.
- Why one baseline photo failed in silence in one A2DP run; why the Mac's Wi-Fi did not return within 90 s once; why the glasses' file list was empty once (the tool never sends the destructive `0x44`; whether media was cleared by other means is unknown).
- The real BLE chunk size and the cause of the re-sent block; whether A2DP changes its frequency (2 of 6 photos during playback against 0 of 5 in silence is too few).
- Whether `TAKE_PHOTO` over BLE plays the shutter sound; whether the button actions can be disabled or reassigned.
- The format of the thumbnail-count payload beyond the two values seen (`0006`, `0007`); the purpose of the `AE00` service.
- Wear detection, head gestures (nothing observable beyond periodic `BATTERY_PUSH`), the long press with the glasses on.
- Whether `GlassesAdapter` will ship before the end of 2026 and with camera support.

---

## 7. Reproducing the measurements

Tool: [`ai-smart-glasses-e09-reverse`](https://github.com/sctg-development/ai-smart-glasses-e09-reverse). Releases ship `BleProbe-universal.app.zip` (universal, Developer ID signed, notarized and stapled; the Wi-Fi probes need this app bundle because only a bundle can obtain Location Services) and two bare executables. Run from a terminal, with the glasses on and near the Mac:

```bash
./BleProbe.app/Contents/MacOS/BleProbe --blockers             # all seven probes, interactive
./BleProbe.app/Contents/MacOS/BleProbe --test probeBlockerPhotoBle
E09_SOAK_SECONDS=3600 E09_UNIT_LABEL=unit-A ./BleProbe.app/Contents/MacOS/BleProbe --test probeBlockerMicSoak
```

| Probe | Id in reports | Facts it supports | Notes |
|---|---|---|---|
| `probeBlockerIdentity` | R1 | §4.1 | |
| `probeBlockerMicSoak` | R2 | §4.2 | `E09_SOAK_SECONDS` (default 300) |
| `probeBlockerPhotoBle` | R3a | §4.3, §4.5 | `E09_PHOTO_ITERATIONS` (default 5); saves repaired and anomalous captures and a chunk trace in `blocker_reports/` |
| `probeBlockerPhotoWifi` | R3b | §4.4, §4.6, §4.11 | takes a `0x31` and a `0x30` photo first (creates photos on the glasses; never deletes media); needs the `.app` |
| `probeBlockerRtsp` | R12 | §4.7 | needs `ffmpeg` and the `.app` |
| `probeBlockerA2dpCoexistence` | R8 | §4.8 | the glasses must be the Mac's selected output and the Mac unmuted; stops as inconclusive if the pre-flight tone is not heard on the glasses |
| `probeBlockerGestures` | R6 | §4.9, §4.10 | interactive; the button windows create a photo, a video and an audio file on the glasses |

Each run writes `blocker_reports/<probe>_<timestamp>.json`; a probe's outcome is PASS, WARN, INCONCLUSIVE (could not be measured) or FAIL, and the thresholds are in the tool's README. Pure helpers (photo repair, gesture analysis, JPEG checks) are covered by unit tests in the tool repository (`swift test`).
