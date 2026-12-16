VOID Mobile — GitHub cloud APK build

This project builds a personal-use debug APK through GitHub Actions. No Play Store developer account or local PC/Android SDK is required. A free GitHub account is required.

PHONE STEPS
1. Open github.com in Chrome and sign in / create a free account.
2. Create a NEW repository. Choose Public (GitHub-hosted Actions standard runners are free for public repositories). Do not upload passwords, API keys, or private data.
3. In the repository choose Add file > Upload files.
4. Extract this ZIP on your phone first, then upload the CONTENTS of VOID_Android_Project (including the hidden .github folder). If your file manager hides dot-folders, use the GitHub web UI's Add file > Create new file and create .github/workflows/android.yml with the contents from this ZIP.
5. Commit the files to main. Or open Actions > Build VOID APK > Run workflow.
6. When the workflow completes, open the run, scroll to Artifacts, and download VOID-debug-apk. Extract the artifact ZIP to get app-debug.apk.
7. Tap app-debug.apk and allow Chrome/Files to install unknown apps if Android asks. Install.

IMPORTANT
- Keep the repository public only if you are comfortable making this source code public. The workflow artifact is only available to repository users through GitHub.
- This is a debug APK for personal testing, not a Play Store release.
- Android may warn about installing apps from outside Play Store.
- The app is a local editor/launcher/overlay UI only. It does not inject scripts into Roblox or bypass Roblox protections.
