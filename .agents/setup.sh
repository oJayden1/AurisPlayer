#!/usr/bin/env bash
set -euo pipefail

# Install Temurin JDK 25 if missing
JDK_DIR="/home/antigravity/.jdks/jdk-25"
if [ ! -x "${JDK_DIR}/bin/java" ]; then
  mkdir -p "${JDK_DIR}"
  curl -fsSL "https://api.adoptium.net/v3/binary/latest/25/ga/linux/x64/jdk/hotspot/normal/eclipse" \
    | tar -xz -C "${JDK_DIR}" --strip-components=1
fi

# Ensure Android SDK 37 & Build-Tools 36 are installed
ANDROID_SDK="${ANDROID_HOME:-/opt/android-sdk}"
if [ -x "${ANDROID_SDK}/cmdline-tools/latest/bin/sdkmanager" ]; then
  yes | "${ANDROID_SDK}/cmdline-tools/latest/bin/sdkmanager" --licenses >/dev/null 2>&1 || true
  "${ANDROID_SDK}/cmdline-tools/latest/bin/sdkmanager" "platforms;android-37" "build-tools;36.0.0" || true
fi

chmod +x PipePipeClient/gradlew || true
