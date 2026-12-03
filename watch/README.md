# Bip 6 companion — experimental local sync

This work lives on `Watch-Companion`; `QOL-Updates` is unchanged. It targets the user's Bip 6 device source **9765121**, Zelp firmware listing **4.6.0.3**, Gadgetbridge **2026.11.1**, and GrapheneOS / Android 17.

**This is a hardware-test prototype, not verified watch compatibility.** Watch installation, Zepp message routing and actual Bluetooth delivery must be checked on a Bip 6. A successful local build does not prove those three things. Do not replace your working setup just to obtain mission lists.

## Components and downloads

- [Daemon Deck phone preview](downloads/daemon-deck-v1.19.1-watch-preview.apk): same phone app ID and signing certificate as the existing Daemon Deck build; adds an optional Config → Bip 6 companion switch. Default off.
- [Bip 6 watch package](downloads/daemon-deck-bip6-v0.1.0.zab): a Zepp mini-app, **not an Android/Wear OS APK**.
- [Gadgetbridge Daemon preview](downloads/gadgetbridge-daemon-2026.11.1-preview.apk): separately installed local bridge, based on 2026.11.1. Stock Gadgetbridge cannot sync this mini-app. [Complete corresponding bridge source](downloads/gadgetbridge-daemon-2026.11.1-source.zip) · [patch/build instructions](gadgetbridge/README.md).

## Behavior

**Today** shows active, dated quests whose effective deadline falls on the phone's local current date, including those already overdue earlier today. It excludes undated repeatable side quests and earlier days' overdue missions. **All** shows every active quest, including overdue, future and undated repeatable side quests; completed/failed quests are excluded. Both use the phone's default earliest-due order. Phone search and optional organization filters do not restrict the watch lists.

Three missions fit on each watch page, with Main/Side labels, deadline and overdue accent. Previous/next buttons page through the full list. Titles are shortened to 240 UTF-16 units for transmission and may be visually truncated in the compact rows. This version reads lists only; it cannot complete, edit, delete or claim mission rewards.

The watch requests data on opening, when switching Today/All or pages, when pressing Sync, and every 30 seconds **while the watch app is open**. There is no always-running watch service. The phone supplies its last saved projection; changes made on the phone refresh it. If the phone app has been closed for a long time, open it to run mission lifecycle updates before refreshing the watch.

The watch caches its 20 most recently viewed pages, not every unseen mission. Offline pages show their phone update date and time. Disabling phone sharing clears the phone projection immediately and clears the watch cache **when it next connects and refreshes**. Uninstalling the watch mini-app clears its local storage. Turning off the phone switch cannot remotely erase an offline watch.

## Privacy and permissions

Mission **titles, effective due dates, Main/Side type and repeatable status** are projected. Private notes, descriptions, images, Attribute progress, reward balances, history, backups, pairing keys and contacts are not projected.

Daemon Deck gains no Internet, location, contacts or Bluetooth runtime permissions. Its exported read-only provider requires a signature permission; the bridge must be signed with the same certificate. Sharing stays off until explicitly enabled on that phone, and that consent is not restored from a JSON backup.

The custom Gadgetbridge application retains its existing Android permissions. Nearby devices/Bluetooth access and background operation may need enabling for the separately installed copy. Contacts, calls, location, notification access and Zepp cloud access are not requirements of this mission-list feature. The watch package requests local storage for its offline cache. Zelp remains useful for the existing pairing/device setup; it does not supply the missing mission transport.

## Installation test procedure

1. Export your Daemon Deck backup and Gadgetbridge's own database/settings backups locally. Retain the existing paired-device credentials securely; never publish pairing keys or raw Bluetooth logs.
2. Install the Daemon phone preview first, then the matching signed **Gadgetbridge Daemon** APK. The bridge uses a different package/provider ID, so it must not overwrite stock Gadgetbridge. Keep the existing app installed for rollback.
3. Use Gadgetbridge's supported local backup/restore procedure to configure the separate copy with your already-paired Bip 6. Stop the stock Gadgetbridge connection before connecting with the test copy. Only one companion should control the watch at a time. No factory reset or watch unpairing is part of this procedure.
4. Download the `.zab` to the phone and open it with the connected test Gadgetbridge's **FW/App installer**. This is a mini-app installation, not a firmware update. Check that the installer identifies Daemon Deck and the correct target. Do not flash it through Zelp's firmware page.
5. In Daemon Deck → Config, enable watch sharing, then open Daemon Deck on the watch. Check Today and All against the phone. Test a title edit, completion, a dated repeat, an undated side quest, date override, Bluetooth disconnect/reconnect, and sharing off.
6. If it remains offline, return to the original Gadgetbridge connection. Record watch error text, whether the watch package installed, and the bridge version. Any diagnostic request should target the Daemon app ID/endpoint only, with titles, addresses and pairing credentials removed.

## Validation and remaining uncertainty

Automated checks cover the phone list projection, date overrides, local-day filtering, UTF-8 framing, request isolation, watch paging, delayed responses, offline fallback and sharing-off cache clearing. Native Java checks exercise the bridge protocol with real JSON parsing. The complete Gadgetbridge APK, phone Android APK and Zepp bytecode package compile. Both Android APKs have the same Daemon signing certificate. Mobile browser checks exercise the optional sharing UI.

**Not yet tested:** physical Bip 6 installation/routing, Android 17 permission grants between the two real APKs, firmware behavior, Bluetooth reconnect behavior, battery use, actual watch text rendering and long-term package behavior. Zepp's packager writes its standard `expiredTime: 172800` metadata; its behavior on this firmware has not been verified. This build is for a near-term installation test, not a promise of permanent deployment.

## Build the watch package

With Node 22+ and npm:

```sh
cd watch/bip6
npm ci
npm run build
```

The pinned ZPM 3.5.0 compiler builds locally for device source 9765121. `--ip false` excludes intermediate source products. No Zepp account, preview upload or cloud mission service is used. Output is under `watch/bip6/dist/`. Source is in `bip6/`; `dist/watch.js` is the phone projection.

## Research

- [Gadgetbridge Zepp OS support](https://gadgetbridge.org/basics/topics/zeppos/): app package installation is supported; generic app integrations are not.
- [Gadgetbridge Watch App Messages API](https://gadgetbridge.org/internals/automations/intents/#watch-app-messages-api): documents Garmin/Xiaomi, not Zepp OS.
- [Exact Gadgetbridge 2026.11.1 source](https://codeberg.org/Freeyourgadget/Gadgetbridge/src/tag/2026.11.1/app/src/main/java/nodomain/freeyourgadget/gadgetbridge/service/devices/huami/zeppos/services/ZeppOsAppsService.java): `handleJsPayload` is unimplemented.
- [Zepp device list](https://docs.zepp.com/docs/reference/related-resources/device-list/) and [BLE API](https://docs.zepp.com/docs/reference/device-app-api/newAPI/ble/).
- [ZML source](https://github.com/zepp-health/zml): reference for the 16-byte app envelope. Daemon's payload is its own bounded, read-only JSON protocol, not a general Side Service runtime.
