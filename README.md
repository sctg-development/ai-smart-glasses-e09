# 👁️ EYEVUE Smart Glasses Research & Reverse Engineering

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)[![GitHub Issues](https://img.shields.io/badge/github-issues-brightgreen.svg)](https://github.com/sctg-development/ai-smart-glasses-e09-reverse/issues)[![GitHub Stars](https://img.shields.io/github/stars/sctg-development/ai-smart-glasses-e09-reverse.svg?style=social)](https://github.com/sctg-development/ai-smart-glasses-e09-reverse)

> **Explore. Document. Reimplement.**  
>Open-source reverse engineering of EYEVUE (E09) smart glasses via BLE, with testing tools and alternatives.

## About
Smart glasses market is dominated by closed systems. We document the complete BLE protocol, provide validation tools, and build open-source alternatives for anyone to experiment with.

<details><summary>📋 **What we discovered</summary>
- 60+ BLE commands with custom CRC (byte-wise sum mod 256)
- Opus audio streaming, OTA updates, photo capture
- "Hi Luma" wake word detection
- WebSocket-to-cloud AI integration
- BLE thumbnails + Wi-Fi full-resolution photos
- Encrypted OTA firmware (read-only testing)
</details>

## Components
| Tool | Lang | Purpose |
|------|------|---------|
| [ble_probe](app/tools/ble_probe) | Swift | macOS CLI for BLE testing, voice demo |
| [eyevue_app](app/eyevue_app) | Dart | Flutter app for BLE connection and AI |
| [Protocol Spec](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md) | MD | Complete protocol documentation |
| [Android Source](reverse/com.eyevue.glassapp) | Java/Kotlin | Decompiled reference implementation |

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
- AI responses (Mistral, OpenAI, any API)
- Photo capture + AI description
</details>
<details><summary>🧪 Research Tools</summary>
- BLE packet capture/validation
- Hardware behavior characterization
- OTA firmware testing (read-only)
- Audio recording verification
</details>

## Installation
```bash
git clone git@github.com:sctg-development/ai-smart-glasses-e09-reverse.git
cd ai-smart-glasses-e09-reverse
git submodule update --init --recursive
flutter pub get
flutter build macos --debug
```
Prerequisites: macOS 12+, Git SSH, Swift 5.7+, Flutter 3.22+, Node.js

## Usage
<details><summary>🔧 BLE Probe Tool</summary>
cd app/tools/ble_probe
swift run
- `probe` - Scan/connect to glasses
- `validate-audio` - Test mic streaming
- `validate-photo` - Test photo workflow
- `demo` - Voice assistant with Mistral AI
</details>
<details><summary>📱 Flutter App</summary>
flutter run -d macos
1. Launch app, click "Scan & Connect"
2. Select EYEVUE glasses
3. Use "Hi Luma" tab for voice interaction
</details>

## Documentation
- Protocol: [REVERSE ENGINEERING_EYEVUE_BLE_PROTOCOL.md](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md)
- BLE tool: [ble_probe README](app/tools/ble_probe/README.md)
- Flutter app: [eyevue_app README](app/eyevue_app/README.md)
- Android source: `/reverse/com.eyevue.glassapp/`

## Contributing
Contributions welcome! Open issues before PRs.
- Add BLE command implementations
- Port Flutter app to iOS/Android
- Improve audio pipeline
- Add unit tests
- Extend AI assistant capabilities

## License
MIT License. See [LICENSE](LICENSE) for details.

---
**Built with curiosity, documented with rigor, open for collaboration.**

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)[![GitHub Issues](https://img.shields.io/badge/github-issues-brightgreen.svg)](https://github.com/sctg-development/ai-smart-glasses-e09-reverse/issues)[![GitHub Stars](https://img.shields.io/github/stars/sctg-development/ai-smart-glasses-e09-reverse.svg?style=social)](https://github.com/sctg-development/ai-smart-glasses-e09-reverse)

> **Explore. Document. Reimplement.**  
>Open-source reverse engineering of EYEVUE (E09) smart glasses via BLE, with testing tools and alternatives.

## About
Smart glasses market is dominated by closed systems. We document the complete BLE protocol, provide validation tools, and build open-source alternatives for anyone to experiment with.

<details><summary>📋 **What we discovered</summary>
- 60+ BLE commands with custom CRC (byte-wise sum mod 256)
- Opus audio streaming, OTA updates, photo capture
- "Hi Luma" wake word detection
- WebSocket-to-cloud AI integration
- BLE thumbnails + Wi-Fi full-resolution photos
- Encrypted OTA firmware (read-only testing)
</details>

## Components
| Tool | Lang | Purpose |
|------|------|---------|
| [ble_probe](app/tools/ble_probe) | Swift | macOS CLI for BLE testing, voice demo |
| [eyevue_app](app/eyevue_app) | Dart | Flutter app for BLE connection and AI |
| [Protocol Spec](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md) | MD | Complete protocol documentation |
| [Android Source](reverse/com.eyevue.glassapp) | Java/Kotlin | Decompiled reference implementation |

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
- AI responses (Mistral, OpenAI, any API)
- Photo capture + AI description
</details>
<details><summary>🧪 Research Tools</summary>
- BLE packet capture/validation
- Hardware behavior characterization
- OTA firmware testing (read-only)
- Audio recording verification
</details>

## Installation
```bash
git clone git@github.com:sctg-development/ai-smart-glasses-e09-reverse.git
cd ai-smart-glasses-e09-reverse
git submodule update --init --recursive
flutter pub get
flutter build macos --debug
```
Prerequisites: macOS 12+, Git SSH, Swift 5.7+, Flutter 3.22+, Node.js

## Usage
<details><summary>🔧 BLE Probe Tool</summary>
cd app/tools/ble_probe
swift run
- `probe` - Scan/connect to glasses
- `validate-audio` - Test mic streaming
- `validate-photo` - Test photo workflow
- `demo` - Voice assistant with Mistral AI
</details>
<details><summary>📱 Flutter App</summary>
flutter run -d macos
1. Launch app, click "Scan & Connect"
2. Select EYEVUE glasses
3. Use "Hi Luma" tab for voice interaction
</details>

## Documentation
- Protocol: [REVERSE ENGINEERING_EYEVUE_BLE_PROTOCOL.md](REVERSE_ENGINEERING_EYEVUE_BLE_PROTOCOL.md)
- BLE tool: [ble_probe README](app/tools/ble_probe/README.md)
- Flutter app: [eyevue_app README](app/eyevue_app/README.md)
- Android source: `/reverse/com.eyevue.glassapp/`

## Contributing
Contributions welcome! Open issues before PRs.
- Add BLE command implementations
- Port Flutter app to iOS/Android
- Improve audio pipeline
- Add unit tests
- Extend AI assistant capabilities

## License
MIT License. See [LICENSE](LICENSE) for details.

---
**Built with curiosity, documented with rigor, open for collaboration.**
