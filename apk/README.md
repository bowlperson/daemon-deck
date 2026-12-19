# Latest Android build / v1.27.1 QOL V2

[Download APK](https://raw.githubusercontent.com/bowlperson/daemon-deck/refs/heads/QOL_V2/apk/daemon-deck-v1.27.1-qol2.apk)

Restores the original small note cards: subtle color tint, colored left edge, original spacing and theme text. The reader and editor now match that original card treatment. Solid-colored sheets and folded corners are removed. Automatic creation saves, explicit edit Save, keyboard behavior and all Dungeon changes remain included.

Install over the existing phone app. No watch or bridge update needed. Browser checks at 320px/390px portrait and 844px landscape verify matching card/editor colors, creation/edit save behavior and keyboard docking. Signed APK and asset parity verified.

# Previous Android build / v1.27.0 QOL V2

[Download APK](https://raw.githubusercontent.com/bowlperson/daemon-deck/refs/heads/QOL_V2/apk/daemon-deck-v1.27.0-qol2.apk)

Colored note sheets with matching editors/readers. Creation saves automatically as you type; editing still requires Save. Normal health is 2,000 HP with uncapped mission healing as Overheal. The overdue-mission healing penalty is removed. Buffout now doubles Attribute weakness circuit damage and gives 1.5× Strike damage, without the former recovery capacity/+10 effect.

Install over the existing phone app. Current HP and saved data are preserved. Keep watch 0.4.1 and bridge 0.2.0; no re-pairing is needed. [Rules and checks](../docs/QOL-27.md).

# Previous Android build / v1.26.1 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.26.1-qol2.apk)

Fixes mission sync failing while Notes worked: the new v2 mission snapshot was rejected by a v1-only persistence layer. Supports both versions and retains urgency, creation time and repeat classification. Saved mission state and completion receipts are unchanged.

Install over the existing phone app and open it once, then Sync on the watch. [Watch 0.4.1](../watch/downloads/daemon-deck-bip6-v0.4.1.zab) improves error messages and processing timeout. Keep the current bridge; no reinstall, re-pair or data reset is needed. [Diagnosis and checks](../docs/WATCH-SYNC-FIX.md).

# Previous Android build / v1.26.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.26.0-qol2.apk)

Field Patch heals 20 HP per destroyed circuit and bypasses/does not spend combat recovery. Overclock removes 75% of enemy mana. Enemy Info now offers Escape with confirmation: encounter failure, no rewards, both streaks reset. New missions have blank optional estimated minutes; existing estimates are preserved. User-made reward cards are compact and borderless, retaining all actions.

Install phone first, then [watch 0.4.0](../watch/downloads/daemon-deck-bip6-v0.4.0.zab). The existing bridge remains compatible. [Detailed rules and validation](../docs/QOL-26.md).

# Previous Android build / v1.25.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.25.0-qol2.apk)

Adds Non Repeatable to the Calendar scope dropdown; it excludes unlimited and every-day repeats and disables the Repeatable tab while selected. No second Repeatable dropdown entry is added.

Uploaded watch missions receive a cosmetic reward replay on next phone open, including older unpresented completions. The list shows mission names/dates/earnings and animates XP/balance, without granting rewards again. Six new line icons: trash can, trash bag, broom, mop, laundry basket, cleaning spray.

Use [watch 0.3.0](../watch/downloads/daemon-deck-bip6-v0.3.0.zab) for the Notes tab and swipe fixes. Keep the existing bridge. [Details](../docs/WATCH-QOL.md).

# Previous Android build / v1.24.1 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.24.1-qol2.apk)

Mission sort dropdown now includes Urgency. Arrow up puts levels 5→1; arrow down puts 1→5. Within each level, deadlines always sort earliest first, using effective/extended deadlines. Undated quests go last within their urgency group; stable IDs break remaining ties.

The new Repeatable tab sits before Failed and shows active unlimited repeatable Side Quests and daily recurrence with interval 1. Every-two-days, weekly, biweekly, monthly and yearly quests are excluded. Search, Calendar and organization filters remain applicable. Due date remains the default sort after reopening.

372 tests, mobile browser sorting/tab checks and signed Android build pass. Install over the current phone app. No watch/bridge update is required.

# Previous Android build / v1.24.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.24.0-qol2.apk)

Removed the extra reader Edit note button; Edit remains in the three-dot menu. Long-press a note card to select notes. One selection offers Edit/Delete/Select all; multiple selections omit Edit. Every deletion requires confirmation. Select all includes all stored notes, and deleting linked notes removes their links without deleting mission private text.

Note and mission editor dimensions are frozen at their resting size while the keyboard is open. The editor pans upward, tracks the caret and can be swiped/scrolled to recover off-screen content. Its normal bottom sits 6px above the keyboard (or 6px above the separate 50px notes toolbar). Focusing a top field can temporarily bring more of the editor down to keep that field readable. Content scrolls internally where possible; at its edge, swiping pans the full dialog. Closing the keyboard restores normal layout.

369 automated tests, browser selection/deletion and full-size/panning checks, plus signed Android build pass. Actual Android touch/IME behavior still needs phone verification. Install over the current phone app.

# Previous Android build / v1.23.6 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.6-qol2.apk)

Removes the unused native top cutout/status-bar padding instead of recoloring it. With the system bars hidden, the app header uses that space and keeps its existing empty center column for the Pixel camera. Side cutout padding, keyboard container sizing and toolbar docking are unchanged. Explicit edge-to-edge decor prevents the framework reserving another status-bar row.

Signed Android build, header-position checks and keyboard viewport regression checks pass. Actual phone confirmation remains pending. Install over the current phone app.

# Previous Android build / v1.23.5 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.5-qol2.apk)

Fixed the grey top strip introduced by the native keyboard container. The safe-area padding now uses the app's background color, including theme changes, rather than exposing Android's default grey window. Camera-safe spacing, confirmed note placement and keyboard toolbar geometry are retained. Status-bar contrast enforcement is disabled alongside navigation-bar contrast to avoid an extra system scrim.

Signed Android build, theme-to-native bridge checks and keyboard-layout regression checks pass. Physical Android confirmation remains pending. Install over the current phone app.

# Previous Android build / v1.23.4 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.4-qol2.apk)

Corrects the keyboard gap by resizing a single native container to the IME edge; the toolbar uses that actual viewport boundary. Notes no longer fill nearly all the remaining space and retain a larger upper margin when space permits. System-bar/camera safe areas remain protected.

Signed Android build and browser viewport checks pass. Physical Android/GrapheneOS keyboard testing remains pending. Install over the current phone app.

# Previous Android build / v1.23.3 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.3-qol2.apk)

Editing dialogs stay horizontally centered and shift upward only enough to fit above the keyboard, retaining side margins and rounded corners. Notes expand within the available space with a small margin; the separate toolbar remains above the keyboard. Closing the keyboard restores the usual layout.

Layout checks and signed Android build pass. Actual phone keyboard behavior still needs testing. Install over the current phone app.

# Previous Android build / v1.23.2 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.2-qol2.apk)

Keyboard update: editing dialogs dock at the safe top-right while typing. Focused fields can scroll above the keyboard. The notes toolbar is a separate full-width strip above the keyboard rather than inside the note box. Removed the redundant original-color picker from notes. Native IME padding no longer duplicates keyboard resizing. [Details and checks](../docs/KEYBOARD.md).

Install over the current phone app. No watch/bridge update or new permissions. Physical keyboard/IME testing remains pending.

# Previous Android build / v1.23.1 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.1-qol2.apk)

Config → Organization XP: choose an existing Skill beneath Operating System. Every completed Main/Side Quest gives it +5 XP, in addition to any normal assigned XP. Enabled by default; choose a Skill to activate. No Attribute or Skill is created automatically. Supports regular, repeatable, watch and late/catch-up completions through the shared completion engine. Disabled/deleted/ineligible selections give no bonus. Backups retain the setting. No parent/character XP is added by this bonus.

368 tests, settings browser checks and signed Android build pass. Install over the current phone app; watch and bridge need no update. Physical Android testing remains pending.

# Previous Android build / v1.23.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.23.0-qol2.apk)

Notes: larger writing area, paged input toolbar above the keyboard, automatic bullet/checklist continuation, photos, formatting and preview. Pinned cards are displayed once when All notes is expanded. Maximum mission pre-reminders is 20; Resistance level 1 is Sure.

Formatting uses lightweight text markers, displayed as styling in Preview and saved notes. Images are compressed locally and included in backups. Physical Android keyboard testing remains pending. [Notebook details](../docs/NOTES.md).

# Previous Android build / v1.22.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.22.0-qol2.apk)

Deck notebook with colors, pins, search, checklists, note information/copy, draft recovery, transfer to new missions and live links to existing missions. Creator Description and XP tuning are always visible. Attributes & Skills now sit above payout without tag badges. [Details and validation](../docs/NOTES.md).

Install over the existing phone app. No watch or bridge update is needed. No new permissions.

# Previous Android build / v1.21.0 QOL V2

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL_V2/apk/daemon-deck-v1.21.0-qol2.apk)

Failed daily quests can be completed within 48 hours of their deadline with normal rewards once. Compact mission creation retains all settings, with expandable sections and five-second info bubbles. Portrait dialogs use up to 65% screen height; landscape navigation scrolls normally. Existing watch and bridge apps remain compatible.

[Rules and validation](../docs/QOL-V2.md). Update over the existing phone app; no uninstall is needed.

# Previous Android builds

# Latest Android build / v1.19.0

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.19.0-qol.apk)

## v1.19.0 — Catch-up Review, Billboard and Attribute progress rows

Inactive days mean 0–2 completed quests; 3+ is active. Catch-up Review offers missed occurrences from the previous seven days, including auto-failed repeats, for full rewards once. Its two-hour window survives closing, restart and backup transfer, with notification links at opening, one hour left and thirty minutes left. Deck's dated Billboard keeps app notices, status labels, alarm badges and expired-review explanations. Last-seen/presence and claim history travel in full app JSON backups. Expanded Attribute detail now uses grouped horizontal Skill bars. [Setup, rules, exports and validation](../docs/ENGAGEMENT.md).

# Previous Android build / v1.18.3

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.18.3-qol.apk)

**v1.18.3 — Jet nerf:** +1 bonus mana per Attribute collected in a clear, rather than doubling every circuit. A 3-circuit clear gives 4 mana; Batteries give 3 instead of 4. Locks, Field Patch restrictions, 30-mana caps, encounter duration and prices remain unchanged. Existing active Jet buffs use the new rules immediately. 304 tests and Android build pass.

**v1.18.2:** refined the chess icon to use centered, explicit line geometry. The four new icons use the same 24px grid, 1.6px stroke, rounded line ends and theme color as the shared collection. The Exchange single-currency fix is included.

## v1.18.1 — Routine/game icons and Exchange balance cleanup

Added four consistent 24px line icons: Inhaler, Syringe, Checkered board and Chess (king). All 266 shared icon choices work in the existing selectors, including Dungeon item customization. Existing saved icon IDs remain unchanged.

The Exchange balance retains its leading Eurodollar icon and now formats only the numeric amount beside it, removing the redundant second currency prefix. Header balances and ordinary prices still use their single currency prefix.

304 tests pass. Mobile checks confirm exactly one Eurodollar symbol in the balance banner, all four icon choices and persistent Inhaler selection. Android compilation and exact bundled-asset parity pass.

# Previous Android build / v1.18.0

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.18.0-qol.apk)

## v1.18.0 — Compact Dungeon shop and optional item icons

Dungeon consumables use compact adjacent cards (two columns on phones). Short effect summaries, prices, free-use counts and activation remain visible. The diamond button opens full rules and optional icon editing: existing icon library, custom symbol or uploaded PNG/JPEG/WebP/GIF. Save/clear changes explicitly; choices persist in backups. Assigned icons replace active consumable text on the player card with small accessible icons; unassigned buffs retain text. Stimpack has no ongoing buff to display.

Prices are Stimpack 9,000 €$, Buffout 7,000 €$, Jet 9,000 €$ and Med-X 11,000 €$. Free uses remain free. Overall loot chances stay Mid 35% / High 65%. Given a drop, Stimpack/Buffout/Jet each have 30% and Med-X 10%, identically across tiers. Thus Med-X drops on 3.5% of Mid wins or 6.5% of High wins. Nothing auto-activates on collection.

304 tests pass, covering prices, deterministic loot distribution, icon backup validation and existing combat/recovery behavior. Mobile browser checks verify adjacent 143px sample cards, icon selection/save/reload, active icon versus text fallback, removal and 140% text on 320/390px viewports. Android compilation and exact bundled web-asset parity pass. Physical-device testing remains pending.

# Previous Android build / v1.17.0

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.17.0-qol.apk)

## v1.17.0 — Grid Reboot fix, List typography and saved loot uses

Grid Reboot clears deployed devices and pending setup together with the replaced board. This fixes the reported Battery record surviving its tile and causing repeated validation/AI failures. Verified against the exact uploaded pre-failure state and covered by a Battery/Machine Gun regression test with subsequent AI action.

Appearance now has a separate **Mission List text size** slider (60–200%, default 100%), saved through the existing appearance Save flow and included in backups. It controls List typography independently of the global text-size slider; Tiles retain global typography.

The death counter is removed. Zero health is displayed/logged as **Downed**: restore health to continue. Only enemy timeout fails an encounter. Internal legacy status names and historical records remain compatible; no progress or old streak records are rewritten.

Mid/High drops now select only Stimpack, Buffout, Jet or Med-X, retaining the 35%/65% chances. Each successful drop banks **one free use**, carried between encounters and saved in backups. Drops never activate automatically and never consume user-made reward stock. Existing user reward inventories remain intact. Each Dungeon shop item shows its free-use count; **Use free** applies the item on demand, consuming one credit only after successful application and charging no Eurodollars. Once free uses are exhausted, its normal Buy & use price returns. Failed/duplicate uses consume neither inventory nor money. Ongoing buffs still cannot stack with themselves.

Validation: 301 tests, independent slider save/reload, free-use shop/count/activation/no-charge browser checks, removed-counter checks, Android compilation and bundled-asset parity. Physical-device testing remains pending.

# Previous Android build / v1.16.0

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.16.0-qol.apk)

**v1.16.0 — Diagnostics & compact layouts:** Export Dungeon diagnostics from failure popups or Config → Dungeon recovery. Captures recent before/after combat state before repair, with privacy redaction and copyable summaries. Deck is a compact retro terminal matching the Attribute Network panel. Mission List now uses real compact rows, scaling with text settings and retaining all metadata except tags. [Reporting guide and validation](../docs/DUNGEON-DIAGNOSTICS.md).

# Previous Android build / v1.15.1

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.15.1-qol.apk)

## v1.15.0 — Operator terminal and encounter consumables

Deck is now a cyberpunk biometric terminal: name/designation, level, XP, balance, completed and overdue missions, health/Vitals, Attribute network and activity. Character creation is replaced by identity editing; existing character data remains in backups for compatibility. The body illustration has been removed entirely; Deck now uses a full-width identity header and a grid of stat panels.

Player Cloak reduces damage by 75% for its existing two enemy actions and keeps reflection. Exchange Dungeon Items are buy-and-use, requiring a current encounter:

| Item | Price (€$) | Effect |
|---|---:|---|
| Stimpack | 5,000 | Up to 700 HP, respecting missing health and recovery capacity |
| Buffout | 3,000 | Total combat recovery capacity becomes 2,400 HP; +10 per damaging player hit, before enemy defenses; no immediate healing |
| Jet | 5,000 | Double mana gains, including Batteries, respecting channel caps, mana locks and Field Patch's no-mana rule |
| Med-X | 5,000 | 50% incoming damage reduction; Cloak takes priority at 75%, without stacking |

Buffout, Jet and Med-X persist for the current enemy through death, saves and board recovery; they end when the encounter ends. Repeat purchases of an active buff are rejected without charge. Jet's unfinished duration wording was interpreted as the current encounter, consistent with the other items. Buffout sets a 2,400 total budget, rather than adding 2,400; used healing is preserved. Mission XP healing still bypasses recovery limits. Player maximum HP remains 1,400.

296 automated tests pass, including consumable costs, capacity, no stacking, mana gains, Med-X/Cloak priority, damage and save validation. Mobile browser checks cover the Deck, identity editor, shop and runtime errors. Android compilation and bundled-asset parity pass; physical-device testing remains pending.


# Previous Android build / v1.14.0

[Download APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.14.0-qol.apk)

## v1.14.0 — Alarm dismissal and Dungeon recovery

Ringing alarms expose an in-app Dismiss control and a permanent Config backup button. Combat replay validation no longer rejects otherwise valid encounter progress: invalid replay cache is dropped, with a narrow combat-history repair fallback. Config → Dungeon recovery refreshes a stuck grid and clears replay/audit data after confirmation, preserving HP, enemy HP, mana, currency, streak, healing budget and deadline. Recovery does not undo rewarded turns. Failed combat actions pause AI retry until recovery/resume.

Deaths no longer break streaks. New Low/Mid/High encounters expire after 2/4/6 days; existing encounters keep their deadline. Historical death-loss records remain historical. The consecutive High-tier Boss Streak still ends after a Low/Mid victory.

Exchange separates Dungeon Items and User-made Items. A Combat Stim costs 1,000 €$ and heals up to 300 HP, limited by missing HP and the shared 1,300-HP recovery budget; no charge when healing is unavailable. Mission healing still bypasses the budget.

Missions have a saved Tiles/List toggle. List hides tags visually and compacts layout while retaining icons, descriptions, dates, recurrence, step progress, rewards and controls. Filters apply to both views.

Validation: 291 tests; mobile browser checks for alarm bridge dismissal, saved list selection, shop sections and recovery controls; signed Android build. The exact reported save was unavailable, so the specific replay failure was not reproduced. Device alarm/full-screen behavior still needs physical-phone testing.


# Previous Android build / v1.13.0 — QOL

[Download v1.13.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.13.0-qol.apk)

Android version code 39, same signing certificate. Adds nine selectable routine/health/Eurodollar icons, configurable overdue notifications (default every two days), in-app sort/Calendar dropdowns and reverse ordering, recurrence failure/release rules, extension boundaries and contextual Calendar swipes. Native scheduling rearms future repeats and overdue notices without requiring the app to stay open. Quest records reconcile on launch/resume with scheduled timestamps, without awarding XP or currency. Validation: 288 automated tests, Android/web recurrence parity, mobile UI/clock/swipe tests and native-bridge notification-plan checks. Physical-device delivery/audio/Doze testing remains pending. [Full details](../docs/QOL.md).

# Previous Android build / v1.12.0 — Streak records and tougher opponents

[Download v1.12.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.12.0-dungeon.apk)

Android version code 38, same signing certificate. Encounter odds advance every five consecutive wins, reaching 50% Mid/50% High at 20 and 100% High at 45. Small Streak History control opens dated current/highest runs and a Boss Streak section for consecutive High-tier victories. First death per enemy preserves streaks; the second breaks them. Timeout loses both streaks and encounter. Mid/High maximum and existing remaining HP double once; player HP and rewards stay unchanged. Backups preserve counters/history, and old replays retain original health/damage accounting. Validation: 271 tests, mobile dialog/combat/reload checks and 560 simulated combat commands. Physical-device testing remains pending.

# Previous Android build / v1.11.0 — Mine health and ownership

[Download v1.11.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.11.0-dungeon.apk)

Android version code 37, same signing certificate. Mine placement is top-row only for Mine Kits and Minefield. Both sides can swap a Mine if it makes a legal move; it explodes immediately regardless of health. Mines have 2 HP shared between falling and clears above in the same column, with no damage from side clears. Health-triggered explosions wait for gravity to settle. The mover takes damage; the creator takes half (rounded up), retaining a 30% self-cripple chance. Mystery cap increases to six. Full top rows offer a Mine Kit discard so setup cannot block combat. Validation: 260 tests, mobile controls and 583 simulated combat commands across 13 enemy loadouts. Physical-device testing remains pending.

# Previous Android build / v1.10.1 — Mystery spawning and one-time board reset

[Download v1.10.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.10.1-dungeon.apk)

Android version code 36, same signing certificate. Fresh boards, no-moves reshuffles and double-Wildcard wipes contain no Mysteries. Normal refills can introduce them only in the top row, up to five on the board. Existing fights receive a one-time board reset on first Dungeon entry after updating; board objects and pending setup choices clear while health, mana, enemy, currency and deadline persist. Validation: 249 tests and browser upgrade/entry/reload checks. Physical-device testing remains pending.

# Previous Android build / v1.10.0 — Special circuits and mission selection

[Download v1.10.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.10.0-dungeon.apk)

Android version code 35, same signing certificate. Mystery health now responds to falls and orthogonal clears. Grenade, Mine Kit, Turret, Machine Gun and Battery replace the old reveal pool. Random Mines are removed; Minefield and Mine Kits provide Mines. Setup choices persist across reloads and are implemented for AI. Mission cards use their artwork and a small corner completion control; hold to select multiple missions, then confirm deletion. [Rules, migration and validation](../docs/DUNGEON.md#special-circuit-rework-v1100). Physical-phone testing remains pending.

# Previous Android build / v1.9.3 — Fewer player-card hints

[Download v1.9.3](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.9.3-dungeon.apk)

Android version code 34, same signing certificate. Removes the Mine drop warning from the player card and hides the Attribute-tap hint in compact mode. Expanded mode retains the ability hint. Combat rules, counters and controls are unchanged.

# Previous Android build / v1.9.2 — Tighter player card

[Download v1.9.2](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.9.2-dungeon.apk)

Android version code 33, same signing certificate. The compact player card matches the supplied five-tile layout, reducing its default 390 px height from 208 to approximately 165 px. Tight name/HP, a thin health bar, short status/recovery rows and one-line Attribute labels retain every ability, cost and active status. Expand/collapse preferences persist. Charge remains removed and Field Patch still costs 12. Mobile checks include 320–430 px widths, 100–160% text, active status visibility, ability gating and combat-state integrity. Physical-phone testing remains pending.

# Previous Android build / v1.9.1 — Charge removed

[Download v1.9.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.9.1-dungeon.apk)

Android version code 32, signed with the existing certificate. Charge ×2 is removed from both actors, AI and combat UI. Four-match extra turns and five-match Wildcards remain. Existing saves lose only obsolete live Charge progress; historical replays preserve their original accounting. Automated gameplay/migration tests and mobile browser checks cover the removal and enlarged text. Physical-phone testing remains pending.

# Previous Android build / v1.9.0 Player card and turret retirement

[Download v1.9.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.9.0-dungeon.apk)

Android version code 31, same signing certificate. Turrets retire when they reach the bottom; one created there fires once and disappears. Its gravity and cascades grant normal mana/damage and resolve all objects. Player cards gain a compact layout with a saved expand/compact toggle, retaining every ability control and status. Field Patch costs 12 BODY mana. Validation: 235 automated tests plus mobile browser layout, cost gating, bottom-shot/cascade accounting and replay checks. Physical-phone testing remains pending.

# Previous Android build / v1.8.0 Falling objects and tactical AI

[Download v1.8.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.8.0-dungeon.apk)

Android version code 30, same signing certificate. Mines and Mystery tiles cannot be selected. Mines detonate after falling two cumulative rows, damaging whoever caused the final drop. Mystery tiles activate after three rows or in horizontal/vertical groups of three; all group outcomes resolve before gravity and protect one another from group Grenades. Mimic copies the piece below at landing or disappears if there is none. Fuse counters persist across turns/reloads. Minefield now maintains up to two physical Mines with the same fall rules. All enemy tiers use tactical search for damage, mana, Mine self-damage, Mystery rewards, abilities, extra turns, Turrets and player counterplay; higher tiers search more replies. The AI samples unknown outcomes independently of combat RNG. Existing fights and historical replays migrate without replaying rewards. [Full rules](../docs/DUNGEON.md).

Validation: 230 automated tests, 2,000 object swaps, a full 64-Mystery batch and 43 complete simulated fights over 1,937 actions. Browser checks cover counters, immutable tiles, protected group animation, Mine explosions, Mimic disappearance, replays and migration from a real v1.7.1 save. Physical-phone testing remains pending.

# Previous Android build / v1.7.1 Compact enemy cards

[Download v1.7.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.7.1-dungeon.apk)

Android version code 29, same signing certificate. Character Info now shows only the assigned talent’s values. Delroy no longer lists Mine, Plating or Countercharge statistics. New compact cards retain the original icons, every weakness, attacks, HP, level/tier, Charge/status, talent timer, all paid ability names/costs/mana meters and rewards/loot availability in shorter rows. The previous compact card becomes Expanded and replaces the former large view. Class and full linked Attribute names remain in Info. Existing view preferences, saved fights and combat rules are preserved. [Full rules](../docs/DUNGEON.md).

Validation: 202 automated tests; all 43 Info/card layouts; dynamic status/mana controls, persistent view switching, unchanged combat state when inspecting, and enlarged mobile text. Physical-phone testing remains pending.

# Previous Android build / v1.7.0 Charge and Mystery objects

[Download v1.7.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.7.0-dungeon.apk)

Android version code 28, same signing certificate. Field Patch restores 10 HP per cleared circuit while retaining no mana, half-Strike-only damage and its three-swap limit. Enemy mana theft/drain is halved. Persistent Charge doubles the next valid swap after two separate 4+ moves. Normal Strike hits can cripple at 15%, critical hits at 30%, locking one random regular type for one action. Four Mystery outcomes—Stim, Grenade, Mimic and a half-weight Turret—plus separate swap-only Mines add board decisions. Turrets fire for 25 on owner actions and break after three cumulative rows of falling. Short Strike rounds and card impacts return; four-matches gain bright sparks and five-matches rainbow glow. Compact enemy telemetry is shorter. The six object icons are reusable in the shared library. Existing saves and replays migrate. [Full rules](../docs/DUNGEON.md).

Validation: 202 automated tests, all 43 enemies simulated over 2,166 actions, special-board stability, mobile browser effects/controls, offline play, native scheduling and exact replay accounting. Physical-phone gameplay/audio/performance still need testing.

# Previous Android build / v1.6.0 Strategic enemy talents

[Download v1.6.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.6.0-dungeon.apk)

Android version code 27, same signing key. Field Patch heals 5 HP per cleared circuit, gains no mana and deals only half-strength Strike damage (14 each) during its three swaps. Low/Mid enemies have one attack Attribute and one active ability; High enemies have two of each. All 43 have curated strategic abilities and an automatic free talent. Eight talents include visible mines, two-action refill concealment, one-action double Strikes, mana theft, flat armor, a mana-channel lock, Countercharge and High-only Grid Reboot. Compact cards, Info and combat logs show effects and timing. Existing fights and saved replays migrate without resetting progress. See [complete rules](../docs/DUNGEON.md). 172 automated tests, all-opponent simulation and mobile browser checks passed; physical-phone testing remains pending.

# Previous Android build / v1.5.2 Field Patch balance

[Download v1.5.2](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.5.2-dungeon.apk)

Android version code 26, same signing key. Field Patch heals 10 HP per destroyed circuit, including cascades and Wildcards. Its three-swap sequence, 10 BODY mana cost and shared 1,300-HP encounter recovery budget are unchanged. Descriptions and the active status reflect the new amount.

# Latest Android build / v1.5.1 Clean combat cards

[Download v1.5.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.5.1-dungeon.apk)

Android version code 25, same signing key. Removes glass cracks, bullet holes, scorch marks and projectile visuals from combat and replays. Keeps clean stat cards, damage numbers, card shake, sounds, mana glow and Cloak outlines. Existing fights and replays load normally; combat rules are unchanged. Physical-phone testing remains pending.

# Latest Android build / v1.5.0 Dungeon mechanics

[Download v1.5.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.5.0-dungeon.apk)

Android version code 24, same signing certificate. Permanent 1,400 HP; a 1,300-HP non-mission healing budget per encounter with Stim Fatigue; missions bypass the budget. Encounters expire after seven days. New TECH damage, three-swap Field Patch, damaging Recompile and two-action reflecting Cloak. Persistent glass damage, compact weaknesses and replayable last player/enemy actions. Existing fights migrate with seven days from upgrade; old logs stay readable. See [complete rules](../docs/DUNGEON.md). Physical-phone testing remains pending.

# Latest Android build / v1.4.0 Combat feedback

[Download v1.4.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.4.0-dungeon.apk)

Android version code 23, same signing key. Glowing mana, distinct match-four/five sound and visual cues, single-shot Strike projectiles, fading scorch marks, card shake and half-size damage numbers. Win recovery is 300 HP, reduced to 150 by active extended missions at least 14 days beyond the original deadline; a once-per-local-day notice lists them. The boss health-cap bonus no longer adds 800 HP separately. Effects respect mute/volume and reduced motion. Physical-device audio/performance testing remains pending.

# Latest Android build / v1.3.1 Icon cleanup

[Download v1.3.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.3.1-dungeon.apk)

Android 8+, version code 22, same development signing certificate. Replaces the custom enemy drawings with simple, standard Lucide symbols matching the existing icon library. Mongrel uses Dog; Yao Guai uses Bear Face. All 43 enemy assignments and saved icon IDs remain distinct and stable. [Preview and source credits](../docs/ICON-SOURCES.md). Combat, centering and timed mana counters are preserved. Physical-phone testing remains pending.

# Latest Android build / v1.3.0 Dungeon

[Download v1.3.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.3.0-dungeon.apk)

Android 8+, version code 21, same development signing certificate. Replaces all 35 portrait icons with specific item emblems, adds Radroach, Mole Rat, Mongrel, Yao Guai, Mister Gutsy, Protectron, Assaultron and Deathclaw encounters, and expands the shared library to 244 icons. Centers circuit art and counts mana point by point as motes arrive, including enemy absorption and Field Patch. Saved IDs/fights, fixed damage and encounter odds are preserved. See [full rules and validation](../docs/DUNGEON.md). Physical-phone touch/audio/performance testing remains pending.

# Latest Android build / v1.2.0 Dungeon

[Download v1.2.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.2.0-dungeon.apk)

Android 8+, version code 20, same development signing certificate. Random encounters with streak pity, fixed Strike damage, revised player abilities, tier-specific enemy abilities/criticals, personalized portraits, Attribute icon mirroring, staged particles/swaps, compact cards, Zen and an open combat log. Existing fights migrate without removing progress; aliases in old Dungeon logs/history are replaced with regular names. See [full rules and validation](../docs/DUNGEON.md). Export a backup before updating. Physical-phone gameplay, audio and interruption testing remain pending.

# Latest Android build / v1.1.0 Dungeon

[Download v1.1.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Dungeon_Focus/apk/daemon-deck-v1.1.0-dungeon.apk)

Android 8+, version code 19, signed with the existing development certificate. Adds the 35-boss Dungeon campaign, Attribute mapping, health from mission XP, five abilities, tiered AI, rewards and loot. Health carries between encounters; mid/high victories grant a 48-hour 1,600 maximum-HP bonus. See [full rules and validation](../docs/DUNGEON.md). Export a backup before updating. Physical-device gameplay, sounds and interruption testing remain pending.

# Latest Android build / v1.0.3

[Download v1.0.3](https://github.com/bowlperson/daemon-deck/raw/refs/heads/New_UI_and_Mechanics/apk/daemon-deck-v1.0.3-ui2.apk)

Extend due date from quest details. Original deadlines remain visible alongside extended deadlines and an original-date age counter. Android version code 18, same signing key.

# UI 2.0 update — v1.0.2

[Download v1.0.2](https://github.com/bowlperson/daemon-deck/raw/refs/heads/New_UI_and_Mechanics/apk/daemon-deck-v1.0.2-ui2.apk)

Android version code 17, same signing key. Urgency is border-only by default. Each theme/level has separate border and optional card-fill controls. Custom fills sit beneath content; scoped text contrast protection keeps labels readable. Use normal theme fill resets the fill independently. Physical-device testing remains pending.

# UI 2.0 update — v1.0.1

[Download v1.0.1](https://github.com/bowlperson/daemon-deck/raw/refs/heads/New_UI_and_Mechanics/apk/daemon-deck-v1.0.1-ui2.apk)

Android version code 16, same signing key. Reorganized Customize, mission-only title-color control removed, visual Urgency 1–5, independent theme urgency palettes, and saved/original color swatches across pickers. Reward dialog uses tap-to-skip and a three-second hold after effects (three seconds total in reduced motion). Physical-device testing remains pending.

# UI and Mechanics 2.0 branch — v1.0.0

[Download v1.0.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/New_UI_and_Mechanics/apk/daemon-deck-v1.0.0-ui2.apk)

Android 8+, version code 15, existing development signing key. Calmer interface controls, expanded character studio and centered animated reward transfers. Currency, balances and prices scale together 100× to €$ units once; export a backup before updating. Character controls and GIF support remain local. Reduced motion and a Continue button let you limit reward presentation. Physical-phone usability/audio testing remains pending. See [UI rationale](../docs/UI-2.0.md).

# Notification/Alarm Audio branch — v0.9.0

[Download v0.9.0](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Notification_Alarm_Audio/apk/daemon-deck-v0.9.0-alerts.apk)

Android 8+, version code 14, same signing key. All alerts default to notifications. Toggle Alarm separately for pre-reminders and deadlines in Schedule. Config offers Android sound lists and audio-file selection for notification and alarm defaults; missions can override either type when used.

Volume-button dismissal defaults on and works while the alarm screen is active, including over the lock screen when Android allows it. Grant alarm-screen access on Android 14+; without it Android may keep the alarm behind a notification, where hardware keys cannot be globally intercepted. A Dismiss notification action is available. Ringing auto-stops after ten minutes; simultaneous alarms replace the current ringing audio.

Phone testing is pending: verify screen-off delivery, uploaded audio and OS jingles for both types, mission override/global fallback, volume-key dismissal on/off, full-screen permission denied/granted, reboot restoration, and deletion/completion canceling pending reminders. Audio file references are device-local and must be reselected after backup transfer.

# Latest Android build / v0.8.5

[Download v0.8.5](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.5-overhaul.apk)

Most Recent is the default mission sort. Suggested is removed. Android version code 13, same signing key.

# Latest Android build / v0.8.4

[Download v0.8.4](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.4-overhaul.apk)

Today is the default mission view; All replaces Pending. Most recent orders by creation time. Settings ends with a completion audit and typed-CONFIRM XP reset. Credits, missions and history survive reset. Android version code 12, same signing key. Device testing remains pending.

# Latest Android build / v0.8.3

[Download v0.8.3 — Attribute & Skill Description Previews](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.3-overhaul.apk)

Android 8+, version code 11, same development signing key. Hold or tap Attribute/Skill icons in Mission or Side Quest Rewards to read their descriptions. Locked Skills remain inspectable. Previews preserve the draft and XP selections. Physical-device testing remains pending.

# Latest Android build / v0.8.2

[Download v0.8.2 — XP Assignments, Tab Spacing & Battery](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.2-overhaul.apk)

Android 8+, version code 10, same development signing key. Attributes and Skills use contrasting colors and type labels in Rewards. Enable an Attribute to unlock its Skills; disabling it clears those selections. Bottom tabs size to their labels and scroll, including enlarged text. The header shows actual battery percentage, charging and low-battery state without new permissions. Physical-phone testing remains pending.

# Latest Android build / v0.8.1

[Download v0.8.1 — Swipe Navigation & Mission Labels](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.1-overhaul.apk)

Android 8+, version code 9, same development signing key. Mission cards show one quest-type tag, with Main shortened on the mission list. Calendar presentation is preserved. Swipe across content to switch main tabs or mission editor sections; editor drafts remain intact. Input controls and scrolling areas retain their gestures. Physical-device testing remains pending.

# Latest Android build / v0.8.0

[Download v0.8.0 — Completion, Attributes & Protected Tags](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.8.0-overhaul.apk)

Android 8+, version code 8, signed with the same local development key as v0.7.0. Export a backup before updating. Physical-device testing remains pending.

Test completion from the board, quest details and Calendar, including remaining subtasks, child blockers, zero-XP missions and repeatable side quests. Completed events should remain desaturated with a checkmark in the calendar list and timed Day/Week/Schedule views. Optional history cleanup is in Config: disabled by default, 4 years initially, adjustable 1–8 years from quest creation.

Open Attributes to create a Skill. Each automatically gets a required named tag; selecting the entity on a quest applies its tag. Test tag reassignment in the entity editor, protected deletion, immutable Main Mission/Side Quest tags, and mixed multi-select Attribute/Skill/tag filters in Missions and Calendar. Confirm existing XP and assignments survive the update.

On a Pixel, verify status/navigation bars and the gesture line hide during normal use, swipe temporarily reveals them, and the camera cutout and keyboard remain usable. Android controls final navigation visibility.

# Latest Android build / v0.7.0

[Download v0.7.0 — Quest Details, Time Slots & Date Overrides](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.7.0-overhaul.apk)

Android 8+, version code 7, signed with the same local development key. Export a backup before updating. Physical-device testing remains pending.

Tap quests to read details and check subtasks; use three dots or a long press for editing. In the creator, switch between Quest, Schedule, Rewards and Customize. Test optional Calendar time slots, Any-time quests, daily/yearly recurrence, and date-only slot/deadline edits. Verify the following day keeps its original slots and that custom reminder times are preserved when only slots change. Try icon search across all 200 icons and Calendar JSON/ICS export/import.

# Latest Android build / v0.6.0

[Download v0.6.0 — Mobile Calendar & Colored Tags](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.6.0-overhaul.apk)

Android 8+, version code 6, same development signing key as previous downloadable builds. Export a backup before updating. Physical-device testing remains pending.

Test the month date grid and selected-day agenda, Today/date/view sheets, and color-coded quest names. Use Skills → Add tags to create a tag and subtag, select multiple tags on a quest, choose its primary title color, and verify parent filtering and shared color changes. Config contains palette, tag, and individual untagged-quest colors. Confirm calendar exports/imports preserve tags and that enlarged text works on your phone.

# Latest Android build / v0.5.0

[Download v0.5.0 — Quests, Calendar & Sound Deck](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.5.0-overhaul.apk)

Android 8+, version code 5, same development signing key as earlier downloadable versions. Export a backup before updating. Physical-device testing remains pending.

Test Mission/Side Quest creation, half-credit side payouts, infinite Repeatable uses, detailed recurrence and opt-in calendar notes/tags. Verify month/week/day/agenda, file import/export, and completion confirmation. Preview each of the four sound categories, upload a short local clip, and test level-up playback. On a Pixel, check that the system status bar hides, swipe temporarily reveals it, the local clock/date remains visible, and centered camera cutouts do not overlap controls. Tab navigation scrolls sideways.

# Latest Android test build / v0.4.0

[Download v0.4.0 — Credits, skill web & part colors](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.4.0-overhaul.apk)

Android 8+. Signed with the same local development key; version code 4 supports an in-place update over earlier downloadable builds. Export a backup first. Physical-device testing remains pending.

Test automatic XP-based credits, manual overrides and reset, the Deck’s expandable radar, separate eye controls, and switching outfits/equipment after coloring their parts. Colors should persist on save/relaunch and backup restore. Existing mission payouts remain manual until reset; existing balances do not change.

# Latest Android test build / v0.3.0

[Download v0.3.0 — Vitals & subskills](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.3.0-overhaul.apk)

Android 8+. Export a backup before installation. Uses the same development signing key as previous downloadable builds; version code 3 permits an in-place update. Device testing remains pending.

Test Vitals against overdue deadlines, create subskills from a main skill, assign multiple sibling subskills to a mission and check each receives 45%, try all icon choices, and save the expanded character editor. Check enlarged text/interface controls on your phone and verify alarm permissions after upgrading.

# Android test builds

[Download v0.2.0 Extensive Overhaul](https://github.com/bowlperson/daemon-deck/raw/refs/heads/Extensive_Overhaul/apk/daemon-deck-v0.2.0-overhaul.apk)

Android 8+. Open the downloaded APK and allow installation from your browser/file manager when prompted. This is a signed development build. Export a backup first. On first launch, enable the three alarm access settings before proceeding.

Test due alerts and 0–5 pre-reminders with the app closed, reboot restoration, permission denial/regrant, mission editing/completion cancellation, and your phone’s battery controls. Device testing remains pending; no app can bypass Android force-stop or Do Not Disturb.

# Download & test Daemon Deck for Android

[Download Daemon Deck v0.1.0 APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/main/apk/daemon-deck-v0.1.0-debug.apk)

This signed development build installs directly on Android 8.0 or newer. No computer, build tools, or website account is required. It is intended for sideload testing, not a Play Store release. Physical-device testing is still pending.

## Install

1. Open the download link on your Android phone and download the APK.
2. Open the downloaded file. If Android asks, allow **Install unknown apps** for the browser or file manager you used.
3. Tap **Install**, then open **Daemon Deck**.

The app bundles its interface and fonts and can run offline. No Android permissions are requested. Keep Android System WebView up to date.

## Try it

- Create a mission with a custom image, skill, and coin reward.
- Add and finish its subtasks, then complete the mission. Check your XP and coins.
- Redeem a reward and use it from the reward shop inventory.
- Close and reopen the app to check that progress persists.
- In Settings, export a backup, then import it to verify restore. Import replaces local progress after confirmation.
- Switch to airplane mode and reopen the app to test offline use.

## Updating

Export a backup before replacing or uninstalling the app. Uninstalling removes local progress. Android only installs updates over an existing app when both APKs have the same signing key; independently built or CI-generated debug APKs may use different keys and require uninstalling first. Restore your backup afterward.

The build uses package ID `app.daemon.deck`, version `0.1.0`, minimum Android API 26 and target API 35. See [SHA256SUMS](SHA256SUMS) to verify the download. Build instructions are in the [project README](../README.md#android).
