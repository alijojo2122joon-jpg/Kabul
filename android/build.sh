#!/usr/bin/env bash
set -euo pipefail
ROOT=$(cd "$(dirname "$0")/.." && pwd)
: "${ANDROID_SDK_ROOT:?Set ANDROID_SDK_ROOT to the installed official SDK}"
: "${KABUL_SIGN_KEY:?Set KABUL_SIGN_KEY to your release keystore}"
: "${KABUL_SIGN_PASSFILE:?Set KABUL_SIGN_PASSFILE to your private password file}"
: "${OUTPUT_DIR:?Set OUTPUT_DIR to an external output directory}"
SDK="$ANDROID_SDK_ROOT";BT="$SDK/build-tools/35.0.0";JAR="$SDK/platforms/android-35/android.jar"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT
mkdir -p "$WORK/classes" "$WORK/dex" "$OUTPUT_DIR"
javac --release 8 -classpath "$JAR" -d "$WORK/classes" "$ROOT/android/src/af/kabulclean/MainActivity.java"
"$BT/d8" --lib "$JAR" --min-api 23 --output "$WORK/dex" "$WORK/classes/af/kabulclean/MainActivity.class"
for role in citizen manager; do
 mkdir -p "$WORK/$role/res/values" "$WORK/$role/res/drawable"
 cp "$ROOT/android/res/values/styles.xml" "$WORK/$role/res/values/"
 if [ "$role" = citizen ]; then icon=citizen;name=Kabul-Clean;else icon=admin;name=Kabul-Clean-Manager;fi
 cp "$ROOT/assets/$icon-192.png" "$WORK/$role/res/drawable/app_icon.png"
 "$BT/aapt2" compile --dir "$WORK/$role/res" -o "$WORK/$role/resources.zip"
 "$BT/aapt2" link -I "$JAR" --manifest "$ROOT/android/manifests/$role.xml" -o "$WORK/$role/unsigned.apk" "$WORK/$role/resources.zip"
 (cd "$WORK/dex"; zip -q "$WORK/$role/unsigned.apk" classes.dex)
 "$BT/zipalign" -p -f 4 "$WORK/$role/unsigned.apk" "$WORK/$role/aligned.apk"
 "$BT/apksigner" sign --ks "$KABUL_SIGN_KEY" --ks-key-alias kabulclean --ks-pass "file:$KABUL_SIGN_PASSFILE" --out "$OUTPUT_DIR/$name.apk" "$WORK/$role/aligned.apk"
 "$BT/apksigner" verify --verbose "$OUTPUT_DIR/$name.apk"
 "$BT/aapt2" dump badging "$OUTPUT_DIR/$name.apk" | head -9
done
