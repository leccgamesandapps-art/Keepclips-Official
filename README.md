# Keepclips Official (V2)

**Keepclip** — save TikTok videos & photos to your private cloud. Watch and download even if the original is deleted.

| Piece | Path | Notes |
|-------|------|--------|
| Official website | `/web` | Interview page + APK download |
| Android app | `/android` | Native Kotlin project — build APK 1.0.0 |

## URLs

- **V2 site:** https://official-keepclip.vercel.app  
- **V1 web (locked):** https://keepclip.vercel.app — private / access-code only  

## APK

Put the release APK at:

```
web/public/downloads/keepclip-1.0.0.apk
```

Then set `APK_READY = true` in `web/index.html` (or follow the comment there). Until then the download button stays disabled.

## Build Android

Open `/android` in Android Studio (Giraffe+), sync Gradle, run on device/emulator or **Build → Generate Signed Bundle / APK**.

Package: `app.keepclip.official`  
Min SDK 24 · Target SDK 35 · Kotlin
