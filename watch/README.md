# Mission sync hotfix — watch 0.4.1 / phone 1.26.1

Install [phone 1.26.1](../apk/daemon-deck-v1.26.1-qol2.apk) over the existing app and open it once. Update [watch 0.4.1](downloads/daemon-deck-bip6-v0.4.1.zab) in place, then Sync. Keep the current bridge and pairing. Do not uninstall or clear local storage; offline completions remain preserved.

The v2 projection produced by the last update was rejected by native v1-only persistence, while Notes read canonical state directly. The phone fix accepts/preserves v2 metadata and rebuilds the projection automatically. Watch server/data errors now say Connected with the actual error, keeping cached pages and unsent completions. Icon fetching pauses during a mission-data error so an icon response cannot hide it. Mission requests wait up to 22 seconds for background processing (native worker can take up to 18); Notes remains fast. No filter or UI reset is required.

[Details/tests](../docs/WATCH-SYNC-FIX.md) · [Watch source](downloads/daemon-deck-bip6-v0.4.1-source.zip).

# Previous releases

# Bip 6 companion 0.4.0 — cycling scope and sorting

Install [phone 1.26.0](../apk/daemon-deck-v1.26.0-qol2.apk), then [watch 0.4.0](downloads/daemon-deck-bip6-v0.4.0.zab). Keep bridge daemon0.2.0. Upload pending completions before updating in place.

Left control cycles Today → All → Overdue → Repeatable → Today. Middle control cycles Due Date → Urgency → Most Recent → Due Date. They work together and reset to Today/Due Date at app startup. Urgency puts 5 first, using earliest due date within each level. Most Recent uses creation time. Overdue excludes undated unlimited quests; Repeatable includes unlimited and every-day quests. Cache keys include the sort, preventing old due-date pages appearing under another order. Notes is still the right control with four rows/page; selecting Notes preserves the last mission scope/sort. Tapping the left control from Notes returns to that scope.

[Source ZIP](downloads/daemon-deck-bip6-v0.4.0-source.zip). [Rules and validation](../docs/QOL-26.md). No new bridge operations or permissions are required.

# Earlier releases and setup

# Bip 6 companion 0.3.0 — Notes and swipe priority

Install [phone 1.25.0](../apk/daemon-deck-v1.25.0-qol2.apk) first, then [watch 0.3.0](downloads/daemon-deck-bip6-v0.3.0.zab). Keep the existing Gadgetbridge Daemon bridge 0.2.0. No re-pairing or new permissions. Upload any pending offline completions before updating; update in place without uninstalling to preserve local storage.

Today, All and Notes are adjacent tabs. Notes has four fixed-height title rows per page; long titles end in ellipses and never expand a row. Tapping loads readable note text, with cached detail available offline. Images remain on the phone, and exceptionally long detail stops at the existing 32,768-character limit. Empty titles use Untitled note. Notes are included under the existing optional watch-sharing switch and signature-protected provider. Disable sharing then open the watch app to clear cached data.

Touch movement over 12px or a recognized gesture invalidates pending taps. A 300ms tap deferral lets the gesture handler take priority; redraws invalidate stale taps too. Swipe left/right to page notes or missions. No new bridge operations were added: the existing list/detail operations carry notes mode. Source: [watch project ZIP](downloads/daemon-deck-bip6-v0.3.0-source.zip).

Phone-side completed-watch history is replayed as a cosmetic uploaded-mission reward summary on next open. XP/money are already saved. Dismissed summaries are acknowledged in history and do not pay rewards again. [Details and validation](../docs/WATCH-QOL.md).

# Earlier releases and setup

# Bip 6 companion — missions, Info and completion uploads

Branch: `Watch-Companion`. Phone **1.20.0-watch**, watch **0.2.1**, bridge **2026.11.1-daemon0.2.0**. Targets Bip 6 source **10158337**, the reported firmware **4.6.0.3**, and GrapheneOS / Android 17.

The user confirmed that the first version's mission sync works on their watch. This release adds new completion/background behavior and watch UI that still need a physical-device check.

## Watch-only 0.2.1 update

If phone 1.20.0-watch and bridge 0.2.0 are already installed, only install the new watch package. Upload pending completions first, then update in place without uninstalling or re-pairing. App ID and local storage keys stay the same.

The package now targets the actual Gadgetbridge-reported device source **10158337** (PamirW64 / product 155, version 257). SDK metadata confirms 390×450 resolution and an 86px corner radius. The compiler image headers match the prior variant, so existing phone-side uploaded-icon previews remain compatible.

Content is scaled to 92% around the center. The full-screen background remains 390×450. The last-sync timestamp moved from y=455 (outside the screen) into the page-count row. Fixed mission/action/confirmation screens fit within the rounded display. No scroll lock or swallowed vertical gestures is introduced; long Info and saved-upload lists still extend and scroll naturally. Fonts and icons scale with their containers. Physical edge/font rendering still needs a look on the watch.

## Components for a first installation

1. [Daemon Deck phone APK](downloads/daemon-deck-v1.20.0-watch.apk). Update the existing phone app, then **open it once**. This initializes the revisioned local state used by background completion. Keep your usual JSON backup.
2. [Gadgetbridge Daemon APK](downloads/gadgetbridge-daemon-2026.11.1-v0.2.0.apk). Update the existing Daemon bridge; it uses the same package and signing certificate. No re-pairing is required for this update. Keep the original stock Gadgetbridge disconnected while using Daemon. The unused display-over-other-apps permission has been removed.
3. [Bip 6 watch package](downloads/daemon-deck-bip6-v0.2.1.zab). Download to the phone and open with the connected Daemon bridge's FW/App installer. This is an app package, not firmware. Keep the same watch app ID; do not uninstall it to update.

[Complete corresponding Gadgetbridge source](downloads/gadgetbridge-daemon-2026.11.1-v0.2.0-source.zip) · [Bridge patch and build notes](gadgetbridge/README.md) · [Download checksums](downloads/SHA256SUMS)

## On the watch

- **Today / All** retain the existing phone rules: Today contains active quests due on the phone's local date; All includes all active quests, including overdue, future and undated repeatable side quests. Completed/failed quests are excluded.
- **Swipe left/right** to page through the mission cards. Arrow buttons are gone. Titles are 20px instead of 18px; deadline text is 16px instead of 14px. Card borders carry the theme's configured urgency color beneath clear, independent text.
- The watch's system app-name/time bar is hidden while this app is open. The compact Daemon header and filters use the full available screen. The system bar is restored when leaving.
- Tap a card for **Complete quest** or **See info**. Completion requires confirmation and warns when it will finish remaining subtasks. Active child quests block completion, as on the phone.
- **Info** is one vertically scrollable view: description, effective/original deadline, time slots including date overrides, recurrence, subtasks, child quests, private/calendar notes, location, manual tags, rewards, urgency/effort settings and reminders/sound names. Attribute/Skill XP and progress are omitted. The most recently opened Info page is cached for offline reading.
- Both app launchers use the supplied terminal-mark direction, drawn as a clean gold `>_` symbol on a dark background.

## Completing offline

When the phone cannot be reached, the watch says **“Phone is not connected.”** Confirming a quest saves a local completion record; it does not pretend the phone has awarded anything. Pending quests show a saved/upload-pending indicator.

**Upload (N)** opens the saved records. If any were recorded during disconnection—or an acknowledgement was lost—the page warns that these are watch-side completions and explicitly asks before pushing them. Reconnection or normal automatic refresh **never silently uploads old offline completions**. Press **Push N completions** to confirm. That button can also reconnect before sending the confirmed batch.

Each record stays on the watch until the phone returns a confirmed result. The exact request ID, quest occurrence, repeatable-use counter and timestamp survive app restart and retries. The phone checks its current state:

- **Completed:** normal mission rewards, including XP, Eurodollars, Attribute/Skill XP and mission healing, are applied by the same engine as the phone UI.
- **Already completed:** skip; no additional XP, money, healing or repeat generation. This also covers a repeatable quest use already credited on the phone.
- **Changed, failed, deleted or blocked:** keep a readable record for review rather than paying or completing a different occurrence. Blocked child quests can be completed on the phone, then the upload retried. Discarding a saved record requires a separate confirmation and does not alter the phone mission.

Only one unconfirmed use of a given repeatable side quest can be saved at a time. Upload it and refresh before completing the next use. Ordinary repeats have distinct occurrence IDs. Offline records older than 30 days or with an implausible future timestamp require phone review. A recorded offline completion **before** an automatic repeat cutoff can reconcile that auto-failed occurrence once, without duplicating its next quest. Manual failures and records made after the cutoff still require review. The audit retains the original failure and records the reconciliation.

## Background completion

The bridge calls the signature-protected phone provider. A short-lived, offscreen WebView runs the existing local engine inside the phone app process; no phone screen, cloud account, overlay or foreground-service notification is needed. The provider IPC stays open while it works. The worker does **not** start the app's UI, Dungeon AI or animations.

A revisioned state store prevents the worker from overwriting newer phone changes. State and its successful completion receipt commit together in a SQLite transaction with full synchronous writes. Large state is chunked to avoid Android cursor-size limits. A retry after a lost acknowledgement returns the stored result, with no second payout. If the foreground app was editing stale data, it reloads the newer progress and asks the user to reopen that editor; unsaved editor changes are not automatically merged.

The visible app checks a small revision number, rather than repeatedly loading a full backup, and refreshes health, balances, quests and reminders after watch updates. Full JSON exports continue to contain normal progress/history. On a new phone, open/import your full backup before uploading pending watch records.

Actual Android cold-start/background scheduling still needs testing on the user's device. Android force-stop, unavailable WebView, device restrictions or timeouts can prevent immediate execution. Such a failure is not reported as success: the completion remains on the watch for a safe retry. Opening the phone app and retrying is the fallback.

## Icons and performance

All **266 shared icons** are compiled once into the watch package. Only the three visible cards render their assets. Custom text/symbol icons remain text. Uploaded PNG/JPEG/WebP/GIF icons get a **24×24 preview** on the phone; GIFs use the first frame. Previews are locally encoded into Zepp's paletted image format, with SDK-compatible row padding. Images with more than 256 colors are quantized; full original images stay on the phone.

A preview is a fixed **1,856 bytes**, transferred on demand and cached by content hash. At most 64 downloaded previews are retained. No original photo is sent to the watch, and no remote image-conversion service is used. Shared PNG assets are converted by ZPM at build time.

List responses remain bounded to the Zepp transport's 3,584-byte payload. Card titles are shortened for transfer; Info retrieves the full title. Info arrives in Unicode-safe 500-code-unit chunks. Descriptions, private notes and calendar notes each have a **2,000-character limit**, ending in `...` when shortened. The whole Info page is bounded to 8,000 characters, also ending in `...` if needed. Full originals remain on the phone. The watch retains 20 recently viewed list pages, one Info page and up to 250 pending completions. Upload pending records before uninstalling or replacing the watch app; uninstalling clears its local data.

## Privacy and permissions

Config → **Bip 6 companion** sharing remains optional and off by default on a new phone. The updated label explains that mission details, including private notes requested through Info, are shared with the paired watch. The bridge must have the same signing certificate as the phone app. Phone sharing off blocks new reads/completions; the next watch refresh clears cached lists/Info but keeps unsent completion records for the user's decision. An offline watch cannot be remotely erased.

No Internet, location, contacts, storage or Bluetooth runtime permission is added to Daemon Deck. The custom Gadgetbridge copy still needs its normal Bluetooth/background access. Overlay permission is not needed and is no longer declared in this build. The watch requests local storage for offline data.

## Build and validation

```sh
# Watch: pinned ZPM 3.5.0, Node 22+
cd watch/bip6
npm ci
npm run build
```

To regenerate shared watch icons from their original SVG definitions, run `scripts/build-watch-icons.mjs` with `WATCH_SHARP` pointing to an installed Sharp module. Phone builds use `scripts/build-android.sh`. Bridge compilation/signing is documented separately.

Automated validation covers duplicate/occurrence/use protection, reward parity, subtasks and blockers, offline queue persistence, explicit upload consent paths, lost acknowledgements, paging/gesture behavior, status-bar visibility, Info assembly and native image/header encoding. Headless browser QA runs the actual worker module with a concurrent phone-edit conflict and lost-ACK retry. Physical GrapheneOS cold-start, new watch gestures and downloaded-image rendering remain device-test requirements.

Research: [Zepp BLE](https://docs.zepp.com/docs/reference/device-app-api/newAPI/ble/), [square-screen status bar](https://docs.zepp.com/docs/reference/device-app-api/newAPI/ui/setStatusBarVisible/), [gesture events](https://docs.zepp.com/docs/reference/device-app-api/newAPI/interaction/onGesture/), [image conversion requirement](https://docs.zepp.com/docs/reference/side-service-api/image-convert/), and [Zepp TGA layout reference](https://github.com/melianmiko/zmake/blob/master/zmake/tga_save.py). Encoding is implemented locally in `WatchImage.java`; no third-party converter code is bundled.
