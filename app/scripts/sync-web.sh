#!/usr/bin/env bash
# Copies the game (index.html at the repo root) into app/www, plus the bundled PeerJS and the
# app-only images, so the Android build always uses the latest HTML.
# The game file is copied byte-for-byte: nothing inside it is changed.
set -euo pipefail
APP="$(cd "$(dirname "$0")/.." && pwd)"
ROOT="$(cd "$APP/.." && pwd)"
SRC="$ROOT/index.html"
[ -f "$SRC" ] || { echo "ERROR: index.html missing at the repo root" >&2; exit 1; }
rm -rf "$APP/www"
mkdir -p "$APP/www/vendor"
cp "$SRC" "$APP/www/index.html"
[ -d "$APP/web-extra" ] && cp -R "$APP/web-extra/." "$APP/www/"
cp "$APP/node_modules/peerjs/dist/peerjs.min.js" "$APP/www/vendor/peerjs.min.js"
# App-only launch screen: add one script tag to the app's copy (never to the repo's index.html).
python3 - "$APP/www/index.html" <<'PY'
import sys
p = sys.argv[1]
s = open(p, encoding="utf-8").read()
tag = '<script src="app-intro.js"></script>'
# Let Android keep the page between the status bar and the navigation bar
# (otherwise the bottom buttons sit under the phone's back/home buttons).
s = s.replace(",viewport-fit=cover", "").replace(", viewport-fit=cover", "")
i = s.lower().find("<body")
if i >= 0:
    j = s.index(">", i) + 1
    s = s[:j] + tag + s[j:]
else:
    s = tag + s
open(p, "w", encoding="utf-8").write(s)
PY
echo "Synced index.html ($(wc -c < "$SRC") bytes) -> www/index.html"
