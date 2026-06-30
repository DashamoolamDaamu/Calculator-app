# Calculator (Jetpack Compose, Material 3)

A modern iOS-style calculator built with Kotlin + Jetpack Compose: dark theme, circular orange operator
buttons, percent / sign-toggle / clear functions, and a running expression line above the result.

## Build the APK in GitHub Codespaces

1. Push this folder to a new GitHub repo, then open it in a Codespace
   (or open the repo in Codespaces directly from GitHub's "Code" button).
2. In the Codespace terminal, make sure a JDK 17 is available:
   ```bash
   sudo apt-get update && sudo apt-get install -y openjdk-17-jdk
   export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
   ```
3. Generate the Gradle wrapper jar (only needed once, since it isn't checked into git):
   ```bash
   gradle wrapper --gradle-version 8.7
   ```
   If `gradle` isn't preinstalled, install it first: `sudo apt-get install -y gradle`.
4. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
5. The APK will be at:
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

## Install on your phone

- **Easiest:** in Codespaces, right-click `app-debug.apk` in the file explorer → Download,
  then transfer/open it on your Android phone and tap to install (enable "Install unknown apps" for
  your browser/file manager first).
- **Via adb** (if your phone is connected, e.g. through `adb` over Wi-Fi or USB-over-network):
  ```bash
  adb install app/build/outputs/apk/debug/app-debug.apk
  ```

## Project structure

```
app/src/main/java/com/example/calculator/
  CalculatorEngine.kt   - calculation logic (BigDecimal-based, handles chained ops, %, sign toggle)
  MainActivity.kt        - Compose UI (display, expression line, button grid)
  ui/theme/Theme.kt       - dark color scheme
```

## Customizing

- Colors live in `ui/theme/Theme.kt`.
- Button layout/labels live in the `rows` list inside `CalculatorScreen()` in `MainActivity.kt`.
- App name/icon: `res/values/strings.xml` and `res/mipmap-anydpi-v26/ic_launcher.xml`
  (currently a plain colored icon — swap in real PNG/vector assets if you want a custom icon).
