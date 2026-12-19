# Script Book for Android

This repository packages the original Script Book HTML app in a lightweight Android WebView shell.

## Build the APK with GitHub Actions

1. Open the **Actions** tab.
2. Select **Build Script Book APK**.
3. Wait for the run to complete.
4. Open the successful run and download the **ScriptBook-debug-apk** artifact.
5. Extract the ZIP to get `app-debug.apk`, then install it on your Android device.

Every push to the default branch triggers a new build. You can also start one manually using **Actions → Build Script Book APK → Run workflow**.

The app stores projects in Android WebView local storage on the device. Internet access is used for the app's externally hosted font and JSZip library.
