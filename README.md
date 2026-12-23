# Kabul Clean | کابل پاک

Independent bilingual civic reporting pilot for public-space litter and maintenance. It is **not** connected to or endorsed by Kabul Municipality; reports are not sent to the municipality. No report data is published here.

## Architecture

- GitHub Pages: informational landing page, no report submission or backend storage.
- Worker ESM: citizen and manager views, authenticated ownership and manager authorization, D1 report metadata, R2 private short videos, prior photos and voice, explicit GPS and camera/microphone consent, tracking, rate limits, content checks and real progress feedback.
- Android: two distinct native launchers opening the secure web app in the browser for normal sign-in. The citizen and manager PWA manifests can also be installed through a mobile browser.

The live pilot is currently restricted to its owner. Source does not include production project IDs, signing keys, account identifiers, credentials, or real reports. Replace the placeholder pilot URL in Android source when building your own deployment. Configure the runtime ADMIN_EMAIL separately as a secret; use a trusted authentication gateway for authenticated identity. The app expects the authentication gateway to strip spoofed identity headers and supply the verified identity. Do not expose its raw worker through an unauthenticated proxy. Before deploying publicly, conduct a privacy and operational review and authorize a real manager workflow.

## Build

Run `bash scripts/build.sh`, `node scripts/validate-artifact.mjs` and `node scripts/test-worker.mjs` (Node 22+ with SQLite and FFmpeg installed for synthetic test videos). Use your cloud project identity and provision D1/R2. Apply the migration before serving traffic. See the Android script for toolchain and signing configuration.

## Fonts

Noto Naskh Arabic (headings) and Noto Sans Arabic (body), distributed under their accompanying open license; Doran is not bundled (requires a separate commercial license).

## Android

Build with Android SDK platform 35, build-tools 35.0.0, JDK 21 and a private keystore. The signed APKs are delivered separately; no signing material is included.
