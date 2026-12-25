# Mini Alan Android app project

This is the Android Studio source project for an installable Mini Alan Android shell.

## Build from an Android phone using GitHub Actions
1. Install Termux from F-Droid.
2. Download and extract this ZIP in Termux.
3. Create a new empty GitHub repository named `MiniAlan`.
4. In Termux, initialize Git, commit the files, and push them to your repository.
5. Open the repository on GitHub, select **Actions**, and run **Build Mini Alan APK** (or let the push trigger it).
6. Open the completed workflow run, download the `Mini-Alan-debug-APK` artifact, and extract it.
7. Tap `app-debug.apk` to install. Android may ask you to allow installs from your browser or file manager.

## Termux setup
Run:
```sh
pkg update -y
pkg install git unzip -y
termux-setup-storage
cd ~
unzip ~/storage/downloads/Mini_Alan_Android_Phone_Build_fixed.zip
cd MiniAlanAndroid
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
git init
git add .
git commit -m "Build Mini Alan Android app"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_USERNAME/MiniAlan.git
git push -u origin main
```
Replace `YOUR_GITHUB_USERNAME` with your GitHub username. GitHub may require a Personal Access Token instead of your account password when Git asks for credentials. A classic token needs the `repo` and `workflow` scopes.

## Connect to the AI server
The app requires a deployed Mini Alan web/API server with an HTTPS address. Paste that address into the app and tap CONNECT. Keep your OpenAI API key on the server in its `.env` file; never put it in the Android app.

## Build details
- Android application ID: `com.minialan.app`
- Minimum Android version: Android 6.0 (API 23)
- This ZIP contains source code and a cloud build workflow, not a precompiled APK.
