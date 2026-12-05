# Pip-Boy English for Amazfit Bip 6 — 1.1.1

An English adaptation of the watchface supplied by the user (original app ID 1018575, Fallout pip-boy 1.0.5). Original character art, character animation, clock digits and sensor value digits are retained. This is an unofficial personal adaptation, not an official Fallout product.

[Download watch face (.zab)](https://raw.githubusercontent.com/bowlperson/daemon-deck/refs/heads/QOL_V2/watch/watchfaces/pipboy-bip6-english/pipboy-bip6-english-1.1.1.zab) · [Alternative .bin](https://raw.githubusercontent.com/bowlperson/daemon-deck/refs/heads/QOL_V2/watch/watchfaces/pipboy-bip6-english/pipboy-bip6-english-1.1.1.bin)

## Install

1. Keep the Bip 6 connected to Gadgetbridge.
2. Open `pipboy-bip6-english-1.1.1.zab` with Gadgetbridge and install it as a watch face. If your file picker does not offer that extension, use the supplied `.bin` file: it is the extracted device package Gadgetbridge also supports.
3. Select **Pip-Boy English** on the watch.

The app ID matches the supplied face, so this replaces that face, not Daemon Deck. It does not change watch firmware or the Daemon Deck phone/watch app. No new repository or branch is created.

Target: **Bip 6, source 10158337, 390×450**, API 3.0+. A successful build does not replace a physical-watch test; this adaptation has not yet been tested on the user's watch.

## Display

The original full-screen CRT sweep/green flash is removed. The background uses a static quiet scanline frame; the character animation remains.

- Five stat rows: **Heart rate, Calories, Battery, Steps, Distance**. Existing row layout is retained, replacing blood oxygen with battery. Icons remain original except the replacement battery icon.
- **STATS · ITEMS · INFO** headings and English weekdays. Headings remain decorative; no additional pages are implemented.
- Time/date, current weather, humidity and wind remain. Existing AQI/UV weather indicators are retained.
- Current temperature remains native `WEATHER_CURRENT`. Its suffix reads the watch temperature setting via `getTemperatureUnit`, using exported constants. Fahrenheit and Celsius are independent of distance settings. Unknown/unavailable settings show just ° rather than a false unit. The label refreshes when returning to the face after changing settings.
- Distance uses native km/mi formatting with matching unit images.
- Wind is labeled **Bft**: the legacy native WIND field is a force level, not metres per second. No fabricated wind speed or daily-high temperature substitution is used.
- The duplicate battery display in the footer is removed, leaving a centered date and English weekday.

Weather is whatever Gadgetbridge has most recently sent to the watch. This face cannot refresh Breezy Weather or guarantee its reading is current. A 59/54 discrepancy should be checked against the watch's built-in weather app after synchronization.

## Build

Install Node.js and `@zeppos/zpm` 3.5.0, then run:

```
zpm build -p . -t bip6 --sources 10158337 --jsc bin --prune true --compress true --ip false
```

`app.js`, `app.json`, `watchface/index.js` and `assets/bip6/` are the complete build input. `tools/check.cjs` runs mocked-runtime checks with Node; `tools/preview.py` renders illustrative preview data with Pillow. Preview screenshots contain sample readings, not live sensor values. The optional asset preparation scripts document conversion from the uploaded package and require the original files at their recorded workspace paths; they are not required to rebuild.

## Checks

- JavaScript bundling and Zepp bytecode compilation.
- Temperature getter tested for Fahrenheit, Celsius, unknown value and exception, with all six locale/unit fields matched.
- Required sensor bindings, absence of SpO2, no new clickable tabs, correct device source and no GPS permission.
- Every referenced image and animation frame is present.
- Original image hardware row padding removed using SOMH logical widths; clock glyphs/art keep original visible dimensions.
- Preview inspected through an 86px rounded-screen mask in both unit systems.

References: Zepp [temperature settings](https://docs.zepp.com/docs/reference/device-app-api/newAPI/settings/getTemperatureUnit/), [native widget data types](https://docs.zepp.com/docs/watchface/api/hmUI/widget/data_type/) and [device list](https://docs.zepp.com/docs/reference/related-resources/device-list/).
