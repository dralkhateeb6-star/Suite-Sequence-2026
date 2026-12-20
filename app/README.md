# Android app (Capacitor wrapper)

This folder wraps the game (the repo-root `index.html`)
into the Android app **Suite Sequence** (`com.athargames.suitesequence`).
The game HTML is copied byte-for-byte; nothing inside it is changed.

- `scripts/sync-web.sh` (`npm run sync-web`) copies the HTML into `www/index.html`, plus PeerJS 1.5.4
  (`node_modules/peerjs`) and `web-extra/` (the app-only launch screen `app-intro.js` + `img/intro.jpg`).
  It adds one `<script src="app-intro.js">` tag to the app's copy only; the repo's `index.html` is untouched.
- `android/.../OfflineAssetsWebViewClient.java` answers the unpkg PeerJS request from the bundled copy,
  so the game starts and solo play works offline.
- `android/.../MainActivity.java`: keeps the screen awake; the Android back button taps the open
  window's own "close" button (never leaves a game or a room). With nothing to close, a second press
  within 2 s sends the app to the background (the game is autosaved).
- Portrait lock, navy (#1f2a44) window/status-bar background with light icons (SystemBars `DARK`).
- Icon and launch image: cut from the owner's design (`assets/`), then
  `npx @capacitor/assets generate --android`; the portrait launch images come from `assets/splash-portrait.png`.

CI: `.github/workflows/android.yml` builds the debug APK (artifact `SuiteSequence-debug-apk`) and, when
the four signing secrets exist, a signed release AAB + APK. `create-keystore.yml` makes the upload
keystore once. Arabic steps for the owner: `ANDROID-AR.md`.
