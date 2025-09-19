#!/usr/bin/env bash

ready=false
first_launcher=1
n=0
errors=0
echo 1 > /tmp/failed

echo "Waiting for emulator launcher to be ready"
while [ $ready = false ]
do
    echo "Test for current focus"
    #Get the current focus
    # $ANDROID_HOME/platform-tools/adb shell dumpsys window
    currentFocus=$("$ANDROID_HOME"/platform-tools/adb shell dumpsys window 2>/dev/null | grep -i mCurrentFocus)
    echo "Current focus: ${currentFocus}"
    #Check for Launcher or Errors
    case $currentFocus in
        *"Launcher"*|*"launcher"*)
            if [[ "$first_launcher" -eq 1 ]]; then
              echo "Launcher seems to be ready, wait 10 sec for another popup..."
              sleep 10
              first_launcher=0
            else
              echo "Disabling Autofill on device..."
              $ANDROID_HOME/platform-tools/adb shell settings put secure autofill_service null
              echo "Autofill is now disabled"
              echo "========================"
              echo "Launcher is ready, Android boot completed"
              ready=1
              rm /tmp/failed
            fi
        ;;
        *"Not Responding: com.android.systemui"*)
            echo "Dismiss System UI isn't responding alert"
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_ENTER
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_DPAD_DOWN
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_ENTER
            first_launcher=1
        ;;
        *"Not Responding: com.google.android.gms"*)
            echo "Dismiss GMS isn't responding alert"
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_ENTER
            first_launcher=1
        ;;
        *"Not Responding: system"*)
            echo "Dismiss Process system isn't responding alert"
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_ENTER
            first_launcher=1
        ;;
        *"Not Responding: com.google.android.apps.messaging"*)
            echo "Dismiss Messaging isn't responding alert"
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_ENTER
            first_launcher=1
        ;;
        *"com.android.quicksearchbox"*)
            echo "Dismiss com.android.quicksearchbox"
            "$ANDROID_HOME"/platform-tools/adb shell input keyevent KEYCODE_BACK
            first_launcher=1
        ;;
        *)
          n=$((n + 1))
          echo "Waiting Android to boot 10 sec ($n)..."
          sleep 10
          if [ $n -gt 90 ]; then
              echo "Android Emulator does not start in 15 minutes"
              exit 2
          fi
        ;;
    esac
done