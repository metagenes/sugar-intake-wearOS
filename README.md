# Sugar Tracker for Wear OS

A Wear OS application to track daily sugar intake, view history, and monitor weekly/monthly trends.

## Prerequisites

*   **Android Studio** (recommended) or Command Line Tools.
*   **Java Development Kit (JDK)** 11 or higher.
*   **Wear OS Device** or **Emulator** (API Level 30+ recommended).
*   **ADB (Android Debug Bridge)** installed and added to your system PATH.

## Installation Guide

### Step 1: Enable Developer Options on Watch

1.  On your watch, go to **Settings** > **System** > **About**.
2.  Tap **Build number** 7 times until you see "You are now a developer".
3.  Go back to **Settings** > **Developer options**.
4.  Enable **ADB debugging**.
5.  Enable **Debug over Wi-Fi** (recommended for speed) or Bluetooth.

### Step 2: Connect Watch via ADB

1.  Make sure your computer and watch are on the **same Wi-Fi network**.
2.  On the watch, note the IP address displayed under "Debug over Wi-Fi" (e.g., `192.168.1.100:5555`).
3.  Open a terminal on your computer and run:
    ```bash
    adb connect <WATCH_IP_ADDRESS>
    ```
    *Example: `adb connect 192.168.1.100:5555`*
4.  Check your watch for a prompt to **Allow Debugging** and tap "OK" or "Always allow".
5.  Verify connection:
    ```bash
    adb devices
    ```
    You should see your device listed.

### Step 3: Build the Application

Open a terminal in the project root directory and run:

**On Linux/macOS:**
```bash
./gradlew assembleDebug
```

**On Windows:**
```cmd
gradlew.bat assembleDebug
```

This will compile the code and generate an APK file located at:
`app/build/outputs/apk/debug/app-debug.apk`

### Step 4: Install via ADB

Run the following command to install the generated APK onto your connected watch:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

*The `-r` flag allows reinstalling the app if it already exists without uninstalling it first.*

### Step 5: Run the App

1.  Press the **Power/Home button** on your watch to open the App Launcher.
2.  Look for **Sugar Tracker**.
3.  Tap to open.

## Troubleshooting

*   **"Device unauthorized"**: Check your watch screen for the RSA key prompt and allow it.
*   **"Connection refused"**: Ensure "Debug over Wi-Fi" is actually active on the watch (sometimes it goes to sleep).
*   **Build failures**: Ensure you have the Android SDK Platform for API 34 installed. You can install it via Android Studio SDK Manager.
