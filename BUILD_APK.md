# Build Keepclip APK without a PC

This environment cannot finish a local Android compile (memory limit).
Use **free GitHub Actions** instead.

## One-time setup (phone is OK)

1. Unzip the Google AI Studio project on any device, or use the ZIP you already have.
2. Upload the project contents into this repo under the folder **`android/`**  
   (GitHub website → Add file → Upload files, or GitHub mobile).
3. Open: https://github.com/leccgamesandapps-art/Keepclips-Official/actions
4. Select **Build Keepclip APK** → **Run workflow** → Run.
5. When the green check appears, open the run → **Artifacts** → download **keepclip-1.0.0-debug**.
6. On your phone: open the APK and allow install from that source.

Package name: `app.keepclip.official`  
Version: `1.0.0`

## TikTok Auth (Web only)

Redirect URI:

`https://official-keepclip.vercel.app/auth/tiktok/callback`

Do not enable Android platform on TikTok Developer Portal if you have no Play Store URL.
