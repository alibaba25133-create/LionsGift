LIONS GIFT — Android demo project

What it does:
- Shows a fictional live-room screen.
- Includes Lion, Galaxy, Universe, Rose, Heart and Crown demo gifts.
- Tapping a gift deducts fictional demo coins and displays the gift emoji animation.
- Shows a clearly labelled demo disclaimer.

Important:
- This is not TikTok and does not connect to TikTok accounts, live streams, payments, or real coins.
- The gift artwork is placeholder emoji. Original animations/artwork can be added later.

Build:
1. Install Android Studio on a computer.
2. Open the LionsGift folder in Android Studio.
3. Let Gradle sync.
4. Choose Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Install the generated APK on your Android phone.

Package: com.lionsgift.demo
Minimum Android: 6.0 (API 23)


Update 1.1:
- Full-screen gift overlay with pulsing/rotating gift emoji.
- Short built-in Android confirmation sound when a demo gift is selected.
- No external audio or copyrighted TikTok gift assets are included.


ONLINE APK BUILD (GitHub Actions):
1. Create a GitHub account and a new repository named LionsGift.
2. Upload all files and folders from this project to the repository (keep the .github folder).
3. Open the repository's Actions tab.
4. Select "Build Lions Gift APK" and press "Run workflow" (or push to main).
5. When the workflow finishes, open the run and download the artifact named "LionsGift-debug-apk".
6. Extract the artifact ZIP; it contains app-debug.apk. Install it on your Android phone.
The APK is a debug build for testing, not a Play Store release.
