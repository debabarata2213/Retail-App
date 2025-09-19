#!/usr/bin/env bash

export PACKAGE="system-images;android-${API};google_apis;x86_64"
export ABI="google_apis/x86_64"
export EMULATOR_NAME="${EMULATOR_TARGET}_${API}"

# KVM setup
echo "KVM setup"
sudo apt install qemu-kvm
echo "Checking installed KVM user permissions"
ls -al /dev/kvm
echo "changing owner of /dev/kvm to $USER"
sudo chown "$USER" /dev/kvm

# Create emulator
if [ -d ~/.android/avd/$EMULATOR_NAME.avd ]
then
  echo "$EMULATOR_NAME already exists. Skip creating a new Emulator."
  echo "=========================================="
else
  # Install AVD files
  echo "Installing AVD files ..."
  echo yes | $ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --install $PACKAGE
  echo "AVD files has been downloaded."
  echo "=========================================="

  echo "Creating emulator : $EMULATOR_NAME"
  echo no | $ANDROID_HOME/cmdline-tools/latest/bin/avdmanager create avd -n "$EMULATOR_NAME" -d "$EMULATOR" --abi "$ABI" --package $PACKAGE --force
  echo "Emulator : $EMULATOR_NAME has been created"
  echo "=========================================="
fi

echo "Checking Emulator List"
$ANDROID_HOME/emulator/emulator -list-avds
echo "=========================================="

echo "Checking Intel HAXM"
$ANDROID_HOME/emulator/emulator -accel-check
echo "=========================================="

# Start emulator in background
echo "Starting emulator ${EMULATOR_NAME}"
nohup $ANDROID_HOME/emulator/emulator -avd $EMULATOR_NAME -no-snapshot-save -no-window -gpu swiftshader_indirect -noaudio -no-boot-anim -camera-back none > /dev/null 2>&1 & sleep 5s

echo "Waiting for device..."
$ANDROID_HOME/platform-tools/adb wait-for-device shell true
echo "Android is booting..."