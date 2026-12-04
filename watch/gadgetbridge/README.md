# Daemon Gadgetbridge bridge

Experimental patch against upstream tag `2026.11.1`, commit `0a56a2c2a2e9c1ceb0b80703bd35b5cb28e5647f`.

Upstream Gadgetbridge and this extension are licensed **AGPL-3.0-or-later**. Preserve upstream notices and provide complete corresponding source with any distributed binary. Do not publish signing keys, pairing keys, backups or Gradle credentials.

The patch adds a dedicated handler for Daemon's private test app ID **12583001**, using the existing Zepp Apps endpoint `0x00a0`. Other apps' payloads are ignored. It reads only Daemon's signature-protected mission provider and returns up to three compact missions per request; Info and small uploaded-icon previews are requested on demand. It exposes no incoming Android broadcast or network endpoint. The existing signature permission protects phone operations. Handshake, close, list, detail, icon and confirmed completion requests are supported. Completion IDs are passed to the phone, which owns validation, rewards and durable receipts.

Package ID: `nodomain.freeyourgadget.gadgetbridge.daemon`. The Pebble provider authority is also distinct, avoiding a conflict with the installed stock app. Application label: **Gadgetbridge Daemon**. This is an unofficial fork, with manual updates; it is not an upstream/F-Droid signed update.

## Build

```sh
git clone --branch 2026.11.1 --depth 1 https://codeberg.org/Freeyourgadget/Gadgetbridge.git
cd Gadgetbridge
git apply /path/to/daemon-deck/watch/gadgetbridge/gadgetbridge-2026.11.1.patch
cp /path/to/daemon-deck/watch/gadgetbridge/src/DaemonWatchBridge.java app/src/main/java/nodomain/freeyourgadget/gadgetbridge/service/devices/huami/zeppos/services/
./gradlew :app:assembleMainlineDebug
```

Use JDK 21, Android SDK Platform **37.0**, Build Tools 36.0.0 and upstream Gradle 9.8.2. SDK licenses must be accepted. No dependency or SDK downgrade is part of this patch.

**Re-sign the resulting APK with the same keystore as your Daemon Deck phone APK.** A normal upstream/debug key will not satisfy the provider's signature permission. Keep the established Daemon key when updating an existing phone install. `apksigner verify --print-certs` must report identical signer SHA-256 fingerprints for both APKs. `zipalign` must precede signing if repackaging.

The source archive accompanying a binary contains the complete upstream tree, this handler, the applied patch and build notes; it excludes generated build products and private keys. The separate patch plus `src/DaemonWatchBridge.java` are also provided for review.

## Protocol

Every frame starts with little-endian fields:

| Offset | Bytes | Value |
|---|---:|---|
| 0 | 1 | flag 1 |
| 1 | 1 | version 1 |
| 2 | 2 | type: 1 handshake, 2 close, 4 data (client also accepts 5) |
| 4 | 2 | device port 20 |
| 6 | 2 | bridge port 1 (0 before handshake) |
| 8 | 4 | app ID 12583001 |
| 12 | 4 | reserved 0 |
| 16 | ≤3584 | UTF-8 JSON, or empty for handshake/close |

Request: `{"v":1,"op":"list","seq":1,"mode":"today","page":0}`. Response echoes the request identity and supplies `rows`, `total`, `updatedAt`, or an error. The phone's local time zone decides Today; the phone app decides active status, effective deadlines and sort order. A response from an old mode/page/sequence cannot replace the current page. No generic eval, arbitrary app selection, HTTP or file access is exposed.

`test/WatchBridgeTest.java` is a standalone Java assertion runner. Compile it with the handler, an Android API JAR and a real `org.json` JAR, then run with the JSON JAR (not Android stubs) on the runtime classpath. Java 17+ is sufficient for that isolated test; the full upstream application requires JDK 21.

Actual transport routing remains a physical-device test. Do not describe a successful compilation or envelope test as confirmed Bluetooth compatibility.
