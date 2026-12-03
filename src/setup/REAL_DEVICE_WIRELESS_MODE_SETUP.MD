# Setting Up a Real Android Device for Appium Testing Using Wireless Debugging

This guide explains how to connect a physical Android device to your computer wirelessly using **ADB (Android Debug Bridge)**, mirror the device using Android Studio, and configure Appium Inspector to execute automation tests on the real device.

## 1. Enable Developer Options on the Real Device

Before connecting your Android device to your computer, you need to enable Developer Options.

### General Android Devices

1. Open **Settings** on your Android device.
2. Navigate to **About Device** (the name may vary depending on the manufacturer).
3. Locate **Build Number**.
4. Tap **Build Number** approximately 7–8 times until you see a message confirming that Developer Options have been enabled.
5. If prompted, enter your device PIN, password, or pattern.

### Samsung Devices

For Samsung devices, follow these steps:

1. Open **Settings**.
2. Navigate to **About Phone**.
3. Select **Software Information**.
4. Locate **Build Number**.
5. Tap **Build Number** 8 times.
6. Enter your device PIN, password, or pattern when prompted.

Once Developer Options are enabled:

1. Navigate back to the main **Settings** screen.
2. Scroll down to find **Developer Options**, usually located just below About Phone.
3. Open Developer Options.

## 2. Enable Wireless Debugging

Once Developer Options are enabled, configure Wireless Debugging.

1. Open **Developer Options**.
2. Locate **Wireless Debugging**.
3. Toggle Wireless Debugging to **ON**.
4. Open the Wireless Debugging settings.

You should see two pairing options:

- **Pair Device with QR Code**
- **Pair Device with Pairing Code**

5. Select **Pair Device with Pairing Code**.

Your device will display pairing information similar to the following:

**Example:**

```text
Pair with Device

Wi-Fi pairing code

778204

IP address and port

192.168.0.103:43879
```

Keep this screen open because you will need the pairing code and IP address with port number to establish the ADB connection.

## 3. Pair the Android Device Using ADB

Now that Wireless Debugging is enabled, open **Command Prompt** on your computer.

Make sure that ADB is installed and accessible through your system PATH.

Execute the following command using the IP address and port displayed on your Android device:

```bash
adb pair 192.168.0.103:43879
```

When prompted, enter the Wi-Fi pairing code displayed on your device:

```text
Enter pairing code: 778204
```

If the pairing is successful, you should see an output similar to the following:

```text
Successfully paired to 192.168.0.103:43879
[guid=adb-RZCW20SZQ3K-p0ZnFw]
```

This confirms that your computer has successfully paired with your Android device.

**Note:** The IP address, port number, and pairing code shown above are examples. Always use the values displayed on your actual device.


## 4. Verify the ADB Connection

After successfully pairing the device, execute the following command in Command Prompt:

```bash
adb devices
```

If the connection is successful, you should see an output similar to this:

```text
List of devices attached

adb-RZCW20SZQ3K-p0ZnFw._adb-tls-connect._tcp    device
```

The `device` status indicates that your Android device is successfully connected and available for ADB commands.

**Important:** Pairing and connecting are two separate operations. If your device does not appear after pairing, open the Wireless Debugging screen and check the IP address and port listed under the device connection information. Then execute:

```bash
adb connect <IP_ADDRESS>:<PORT>
```

For example:

```bash
adb connect 192.168.0.103:45678
```

Run `adb devices` again to verify the connection.

## 5. Mirror the Real Device Using Android Studio

Once the physical device is connected successfully through ADB, you can access it through Android Studio.

1. Open **Android Studio**.
2. Navigate to **Device Manager**.
3. Locate your connected physical Android device.
4. You should see your real device listed alongside your configured Android Virtual Devices (AVDs).

Unlike virtual devices, which provide a **Start** button, connected physical devices provide a **Start Mirroring** option.

5. Click **Start Mirroring**.

Android Studio will start mirroring your physical device on your computer.

You can now:
- View the real device screen directly in Android Studio.
- Interact with the device using your computer.
- Perform operations on the device while monitoring its screen.

This is particularly useful when debugging and executing Appium automation tests on physical devices.
## 6. Configure Appium Inspector for the Real Device

After connecting the physical device through ADB, the next step is to configure Appium Inspector to establish an automation session.

1. Open **Appium Inspector**.
2. Create a new capabilities configuration, similar to the one you use for your Android Virtual Device.
3. Update the `appium:deviceName` capability to specify the actual device name instead of the virtual device name.
4. Provide the APK file path that you want to install and test.

For example, the following capabilities can be used:

```json
{
  "platformName": "Android",
  "appium:automationName": "uiautomator2",
  "appium:deviceName": "samsung SM-M336BU",
  "appium:app": "G:\\My Projects\\vsrkp-appium-java\\apk files\\Android_Appium_Demo.apk"
}
```

**Important:** Replace the device name and APK file path with the appropriate values for your environment.
## 7. Start the Appium Inspector Session

Once you have configured the capabilities:

1. Click **Start Session** in Appium Inspector.
2. Appium Inspector will attempt to establish an automation session with your connected physical Android device.
3. It will initiate the APK installation process on the real device.
4. Your Android device may display a confirmation or permission prompt to allow the application installation.

In some cases, you may need to authenticate the installation using your device's biometric authentication, such as fingerprint verification.

**Important:** You must physically authenticate on your Android device when prompted. This authentication cannot be completed remotely through Android Studio mirroring or Appium Inspector.

Once you approve the installation and the session starts successfully, Appium Inspector will display the application screen and its UI hierarchy.

You can now inspect UI elements, identify locators, and interact with the application on your physical Android device.

## 8. Disable Developer Options After Testing

Once you have completed your testing, you can disable Developer Options if you no longer need them.

1. Open **Settings**.
2. Navigate to **Developer Options**.
3. Toggle the Developer Options switch to **OFF**.
4. You can also turn off **Wireless Debugging** independently.

Disabling Developer Options will prevent further developer-level debugging access until you enable it again.

---

## Summary

You have now successfully configured your physical Android device for wireless Appium automation.

The overall workflow is:

1. Enable Developer Options on the physical Android device.
2. Enable Wireless Debugging.
3. Pair the device with your computer using `adb pair`.
4. Verify the connection using `adb devices`.
5. Open Android Studio and start device mirroring.
6. Configure Appium Inspector with the physical device capabilities.
7. Start the Appium Inspector session and authorize APK installation on the device.
8. Inspect and automate the application running on the real device.