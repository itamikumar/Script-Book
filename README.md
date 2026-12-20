# Script Book (Android app)

Same design and features as the web version: projects, video plan, sections with On screen / You say, word count, Export (JSON, Word, Markdown, Text, CSV, HTML) and Import (restores everything on any device).

Built with Capacitor, so the app is the exact same HTML/CSS/JS inside a native Android shell. Everything works offline.

## Get the APK (pick one)

**A. No Android Studio (GitHub builds it for you)**
1. Create a new GitHub repository and upload this whole folder (without `node_modules`).
2. Open the repo, go to **Actions**, choose **Build Android APK**, press **Run workflow**.
3. When it finishes, download the **script-book-apk** artifact, unzip it, and copy `app-debug.apk` to your phone.
4. Open it on the phone and allow "install unknown apps" when asked.

**B. Android Studio**
1. Install Node 22+ and Android Studio.
2. In this folder run: `npm install`, then `npx cap sync android`, then `npx cap open android`.
3. In Android Studio press **Build > Build APK(s)**, or press Run with your phone connected.

**C. Command line** (needs JDK 21 and the Android SDK)
`npm install && npm run apk`
The APK is at `android/app/build/outputs/apk/debug/app-debug.apk`.

## Logo
The app icon and splash screen use the Script Book logo (frosted glass tile with a play button). A 512x512 copy for Google Play is in `store-icon-512.png`.

## Changing the app
Edit `www/index.html`, then run `npx cap sync android` and build again.

## Notes
- Data is stored inside the app on the phone. Use Export > Backup (.json) now and then, and Import to restore.
- Export opens the Android share sheet: choose "Save to device", Drive, WhatsApp, etc.
- The debug APK is fine for personal use. For Google Play you need a signed release build (create a keystore in Android Studio: Build > Generate Signed Bundle / APK).

## Structure
- `www/` the app (index.html, fonts, JSZip)
- `android/` the native Android project (Gradle, manifest, icons)
- `capacitor.config.json` app id `com.scriptbook.app`, name, system bar style
- `.github/workflows/build-apk.yml` cloud APK build
