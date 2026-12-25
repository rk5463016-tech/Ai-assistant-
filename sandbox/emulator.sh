#!/usr/bin/env bash
set -euo pipefail
[[ "${GITHUB_ACTIONS:-}" == true && "${HOSTED_RUNNER:-}" == github-hosted ]]
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/emulator:$ANDROID_HOME/platform-tools:$PATH"
export ANDROID_AVD_HOME="$RUNNER_TEMP/avd"
export ANDROID_SERIAL=emulator-5554
mkdir -p "$ANDROID_AVD_HOME"
image='system-images;android-35;google_apis;x86_64'
sdkmanager --install 'emulator' "$image" > "$RUNNER_TEMP/sdk.log" || { tail -c 1500 "$RUNNER_TEMP/sdk.log"; exit 1; }
echo no | avdmanager create avd --name test35 --package "$image" --device pixel_6
df -h "$RUNNER_TEMP"
if [ -e /dev/kvm ]; then
  sudo chgrp "$(id -gn)" /dev/kvm
  sudo chmod g+rw /dev/kvm
fi
emulator -version
emulator -accel-check
emulator -list-avds
adb start-server
log="$RUNNER_TEMP/emulator.log"
emulator -avd test35 -port 5554 -no-window -no-snapshot -no-boot-anim -no-audio \
  -gpu software -no-metrics -cores 2 -memory 2048 -camera-back none -camera-front none > "$log" 2>&1 &
emulator_pid=$!
cleanup() {
  local result=$?
  if [ "$result" -ne 0 ]; then
    adb devices
    tail -100 "$log"
  fi
  kill "$emulator_pid" 2>/dev/null || true
}
trap cleanup EXIT
for i in {1..120}; do
  kill -0 "$emulator_pid" 2>/dev/null || { echo "Emulator exited early"; exit 1; }
  state="$(timeout 6 adb -s "$ANDROID_SERIAL" shell getprop sys.boot_completed 2>/dev/null | tr -d '\r' || true)"
  if [ "$state" = 1 ]; then
    echo "Virtual phone started after $i polls"
    python3 -u sandbox/check_restart.py AI-Assistant-TEST.apk
    exit 0
  fi
  sleep 3
done
echo "Virtual phone boot timeout"
exit 1
