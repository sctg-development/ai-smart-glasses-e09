# 👁️ EYEVUE AI Smart Glasses Research & Reverse Engineering

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)[![GitHub Issues](https://img.shields.io/badge/github-issues-brightgreen.svg)](https://github.com/sctg-development/ai-smart-glasses-e09/issues)[![GitHub Stars](https://img.shields.io/github/stars/sctg-development/ai-smart-glasses-e09.svg?style=social)](https://github.com/sctg-development/ai-smart-glasses-e09)

> **Explore. Document. Reimplement.**  
>Open-source reverse engineering of EYEVUE (E09 and similar platforms) smart glasses via BLE, with testing tools and alternatives.
<img width="800" height="800" alt="image" src="https://github.com/user-attachments/assets/fb52bb38-689b-4a22-968f-11c5573cf396" />

## About
Smart glasses market is dominated by closed systems. We document the complete BLE protocol, provide validation tools, and build open-source alternatives for experimentation.

<details><summary>📋 What we discovered</summary>
- 60+ BLE commands, custom CRC (byte-wise sum mod 256)
- Opus audio streaming, OTA updates, photo capture
- "Hi Luma" wake word detection
- WebSocket-to-cloud AI integration
- BLE thumbnails + Wi-Fi full-resolution photos
- Encrypted OTA firmware (read-only testing)
- A physical button (photo / video / audio recording) whose actions are visible over BLE
- Two `TAKE_PHOTO` styles: `0x30` (stored photo, used by the official app's button) and `0x31` (BLE preview for AI recognition, stores nothing)
- The firmware sometimes re-sends a 500-byte block of a BLE photo (about 1 capture in 5): a client must detect and drop it
- The glasses' Wi-Fi access point only starts beaconing about 18–20 s after the open command; live RTSP preview runs at ~22 fps
- Classic Bluetooth audio (A2DP) coexists with BLE photos and the BLE microphone on macOS
</details>

## Components
| Tool | Purpose |
|------|---------|
| [ble_probe](https://github.com/sctg-development/ai-smart-glasses-e09-reverse) | macOS CLI for BLE testing, voice demo, and the MentraOS-integration measurement probes. Releases are Developer ID signed and notarized (universal `.app` and bare executables) |
| [MentraOS integration facts](README-MentraOS-integration.md) | What has been verified about driving the E09 from MentraOS (code reading, issue tracker, decompiled app, measurements on real glasses) and how each fact was verified |
| [eyevue_app](https://github.com/sctg-development/ai-smart-glasses-e09-flutter) | Flutter app for BLE connection and AI |
| [e09_lab_ios](https://github.com/sctg-development/ai-smart-glasses-e09-ios) | iOS 18 research app (SwiftUI): scripted experiments on BLE, Wi-Fi, A2DP audio and background behaviour, with JSON reports. CI produces a signed ad-hoc IPA, published age-encrypted |
| [firmware_downloader](https://github.com/sctg-development/ai-smart-glasses-e09-firmware-downloader) | Eyevue Smart Glasses firmware downloader |
| [Protocol Spec](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md) | Complete protocol documentation |
| [Android Source](reverse/com.eyevue.glassapp) | Decompiled reference implementation |

## Features
<details><summary>🔧 BLE Protocol</summary>
- 60+ commands, custom CRC, UUID services
- Audio (Opus), OTA, photo capture
- Voice wake word detection
</details>
<details><summary>🎤 Voice Assistant</summary>
- "Hi Luma" wake word
- Live mic streaming over BLE
- On-device STT (Silero VAD + ONNX)
- AI backends: Cohere, Gemini, OpenRouter and Mistral, each with a list of API keys (`<PROVIDER>_API_KEYS`, comma-separated) and automatic failover between keys and providers
- Speech-to-text, text-to-speech, chat with tool calling and vision, routed to whichever provider has keys
- Photo capture + AI description
</details>
<details><summary>🧪 Research Tools</summary>
- BLE packet capture/validation
- Hardware behavior characterization
- Seven "blocker" probes (identity, microphone soak, BLE and Wi-Fi photo, gestures and button, A2DP coexistence, RTSP) that write JSON reports
- OTA firmware testing (read-only)
- Audio recording verification
</details>

## Installation
```bash
git clone git@github.com:sctg-development/ai-smart-glasses-e09.git
cd ai-smart-glasses-e09
git submodule update --init --recursive
flutter pub get
flutter build macos --debug
```
Prerequisites: macOS 12+, Git SSH, Swift 5.7+, Flutter 3.22+, Node.js

## Usage
<details><summary>🔧 BLE Probe Tool</summary>

Download the latest release of [ble_probe](https://github.com/sctg-development/ai-smart-glasses-e09-reverse/releases) (use the universal `BleProbe.app` if you need the Wi-Fi probes, because only an app bundle can obtain Location Services), or build it:

```bash
cd app/tools/ble_probe
swift run e09_reverse --list                    # every test with its Swift name
swift run e09_reverse --validate                # the regular validation tests
swift run e09_reverse --blockers                # the MentraOS-integration probes (interactive, long)
swift run e09_reverse --test validateBattery    # a single test
./BleProbe.app/Contents/MacOS/BleProbe --blockers   # from the downloaded .app
```

The voice demo (`validateHiLumaDemo`) needs at least one API key per capability, for example `COHERE_API_KEYS`, `GEMINI_API_KEYS` and `OPENROUTER_API_KEYS` (see the tool's README). The blocker probes create a few photos, a video and an audio file on the glasses and never delete anything.
</details>
<details><summary>📱 Flutter App</summary>
flutter run -d macos
1. Launch app, click "Scan & Connect"
2. Select EYEVUE glasses
3. Use "Hi Luma" tab for voice interaction
</details>

## Documentation
- Protocol: [REVERSE ENGINEERING_EYEVUE_BLE_PROTOCOL.md](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md)
- MentraOS integration (verified facts and how they were verified): [README-MentraOS-integration.md](README-MentraOS-integration.md)
- BLE tool: [ble_probe README](https://github.com/sctg-development/ai-smart-glasses-e09-reverse/blob/main/README.md)
- iOS test app: [e09_lab_ios README](https://github.com/sctg-development/ai-smart-glasses-e09-ios/blob/main/README.md)
- Flutter app: [eyevue_app README](https://github.com/sctg-development/ai-smart-glasses-e09-flutter/blob/main/README.md)
- Android source: `/reverse/com.eyevue.glassapp/`

## Contributing
Contributions welcome! Open issues before PRs.
- Add BLE command implementations
- Port Flutter app to iOS/Android
- Run the blocker probes on other units and firmware versions and share the JSON reports
- Test the open questions a Mac cannot answer: iOS Wi-Fi join prompt, iOS/Android A2DP pairing, HFP
- Improve audio pipeline
- Add unit tests
- Extend AI assistant capabilities

## License
MIT License. See [LICENSE](LICENSE) for details.

---
**Built with curiosity, documented with rigor, open for collaboration.**
