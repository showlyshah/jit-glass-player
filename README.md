# JIT Glass Player

A standalone Android audio player prototype. This project is intentionally separate from all existing repositories.

## Current status
- Project scaffold and architecture specification.
- Native Android app shell using Kotlin and Android Views (not Compose).
- Media3 playback dependency and a starter player screen.
- Extensible codec capability registry model.
- CI workflow to build a debug APK on GitHub Actions.

**Not yet implemented:** FFmpeg integration, specialist decoders, complete codec coverage, gapless playback, ReplayGain, CUE parsing, lyrics, bit-perfect output, and comprehensive device testing. The registry must never claim a codec works until a real decoder is integrated and tested.

## Build
Open this folder in Android Studio (JDK 17+ / Android SDK Platform 35 and Build Tools 35.0.0) and sync Gradle. The GitHub Actions workflow provisions these SDK packages and Gradle 8.9, then builds a debug APK on pushes to `main` or `develop`, or by manual workflow dispatch.

## Decoder policy
1. Media3 / Android platform decoders where supported.
2. Integrated FFmpeg decoder fallback.
3. Specialist decoder adapters for DSD, MIDI, tracker and game-audio families.
4. Capability-based reporting and per-format playback tests.

Native failure detection and seamless decoder handoff still need implementation.
