# Daemon Deck — QOL V2

**Optional Bip 6 watch face:** [Pip-Boy English download and installation](watch/watchfaces/pipboy-bip6-english/README.md).

Branch: `QOL_V2` · phone **1.27.1-qol2** · Bip 6 **0.4.1** · bridge **2026.11.1-daemon0.2.0**

[Phone APK](apk/daemon-deck-v1.27.1-qol2.apk) · [Bip 6 watch app](watch/downloads/daemon-deck-bip6-v0.4.1.zab) · [Gadgetbridge Daemon APK](watch/downloads/gadgetbridge-daemon-2026.11.1-v0.2.0.apk)

**Latest QOL V2:** Original note card appearance restored: subtle color tint, colored edge and theme text, with matching readers/editors; new notes save as you type, while edits require Save. Normal HP is 2,000, mission XP healing accumulates unlimited Overheal, and overdue missions no longer reduce recovery. Buffout doubles Attribute weakness circuit damage and boosts Strikes by 50%. [Rules, update behavior and validation](docs/QOL-27.md).

**QOL V2 / 1.26.1:** Fixed mission sync rejecting the new v2 projection while Notes continued working. Native persistence now accepts/preserves v2 sort/filter metadata. Watch data errors retain connection status and mission requests allow background processing time. [Hotfix details](docs/WATCH-SYNC-FIX.md).

**Earlier QOL V2:** Field Patch heals 20 HP/circuit outside the recovery budget; Overclock removes 75% enemy mana. Enemy Info offers confirmed Escape, failing the encounter and resetting both streaks. Optional blank mission estimates, compact borderless user rewards, and independently cycling watch scope/sort controls. [Rules and install](docs/QOL-26.md).

**Earlier QOL V2:** Non Repeatable dropdown filter, watch swipe priority and Notes tab (four fixed rows/page), delayed uploaded-mission reward replay on the phone, and six chore icons. [Update instructions and rules](docs/WATCH-QOL.md).

**Earlier QOL V2:** Missions gain Urgency sorting (↑ 5→1, ↓ 1→5; earliest due first within every group) and a Repeatable tab for active every-day quests and unlimited Side Quests. Failed remains last.

**Earlier QOL V2:** Notes support long-press multi-selection, single-note Edit, Select all and confirmed bulk deletion. Note and mission editors retain their full dimensions while typing and pan upward instead of shrinking; the separate notes toolbar stays at the keyboard edge.

**Earlier QOL V2:** Removed the full-width native top inset while status bars are hidden. The header now uses that row; its existing center camera gap remains. Keyboard resizing and toolbar docking are retained.

**Earlier QOL V2:** Fixed the grey native safe-area strip: the container/window background now follows the app theme. The confirmed note and keyboard layout is retained.

**Earlier QOL V2:** Android now resizes one native container to the keyboard edge, removing mismatched window/CSS calculations. Notes use a more balanced height and the toolbar sits flush above the keyboard.

**Earlier QOL V2:** Keyboard-aware dialogs stay horizontally centered and move upward only as needed, with comfortable margins and scroll space for obscured fields. Notes use a separate full-width toolbar above the keyboard and omit the redundant original-color picker. [Behavior and validation](docs/KEYBOARD.md).

**Earlier QOL V2:** Config → Organization XP lets you choose an existing Skill under Operating System to earn +5 XP per completed quest. Enabled by default once a Skill is selected; nothing is created automatically.

**Earlier QOL V2:** Notes gain a keyboard-aware formatting toolbar, image attachments, automatic bullet/checklist continuation and formatting preview. Pinned cards appear once when All notes is expanded. Missions now support 20 pre-reminders; Resistance level 1 reads Sure.

**Notebook:** Deck now has a local notebook between the operator card and Billboard: color-coded notes, pinned cards, full-text search, mixed text/checklists, copy, information, draft recovery and mission transfer. Link notes to existing missions for live display in Private notes. Description and XP tuning stay open in mission creation; Attributes & Skills sit above payout with redundant tag badges removed. [Notebook rules and validation](docs/NOTES.md). Earlier late-daily completion and compact-dialog updates remain included. [QOL V2 rules](docs/QOL-V2.md).

Install phone 1.27.1 first, then watch 0.4.1 for the new Notes tab and swipe fixes. Keep the existing bridge 0.2.0. The watch app targets your confirmed source **10158337** with an 8% rounded-screen inset. [Watch setup](watch/README.md) · [Complete bridge source](watch/downloads/gadgetbridge-daemon-2026.11.1-v0.2.0-source.zip)

Today/All sync was confirmed working by the user. This update adds watch-side completion with confirmation, a durable offline queue and explicit upload, background phone processing, and protection against duplicate rewards. Mission cards have larger text, urgency borders and original icons. Swipe left/right to page. The watch system title/time bar is hidden, and tapping a mission offers Complete quest or a single scrollable Info view. Both apps use the new gold terminal logo. The bridge no longer requests overlay access.

Validation: 393 automated tests, creator checks at 320/390/844px with 100% and 140% text, landscape navigation checks, and a signed Android build. Physical-device testing remains pending.

New background execution and watch rendering still require physical-device verification. Failures retain saved completions for retry; they never report an unconfirmed payout as successful.

---

## QOL baseline

Branch: `QOL-Updates` · version 1.19.0

[Download the QOL APK](https://github.com/bowlperson/daemon-deck/raw/refs/heads/QOL-Updates/apk/daemon-deck-v1.19.0-qol.apk)

## v1.19.0 — Catch-up Review, Billboard and Attribute progress rows

Inactive days mean 0–2 completed quests; 3+ is active. Catch-up Review offers missed occurrences from the previous seven days, including auto-failed repeats, for full rewards once. Its two-hour window survives closing, restart and backup transfer, with notification links at opening, one hour left and thirty minutes left. Deck's dated Billboard keeps app notices, status labels, alarm badges and expired-review explanations. Last-seen/presence and claim history travel in full app JSON backups. Expanded Attribute detail now uses grouped horizontal Skill bars. [Setup, rules, exports and validation](docs/ENGAGEMENT.md).

**v1.18.3 — Jet nerf:** +1 bonus mana per Attribute collected in a clear, rather than doubling every circuit. A 3-circuit clear gives 4 mana; Batteries give 3 instead of 4. Locks, Field Patch restrictions, 30-mana caps, encounter duration and prices remain unchanged. Existing active Jet buffs use the new rules immediately. 304 tests and Android build pass.

**v1.18.2:** refined the chess icon to use centered, explicit line geometry. The four new icons use the same 24px grid, 1.6px stroke, rounded line ends and theme color as the shared collection. The Exchange single-currency fix is included.

## v1.18.1 — Routine/game icons and Exchange balance cleanup

Added four consistent 24px line icons: Inhaler, Syringe, Checkered board and Chess (king). All 266 shared icon choices work in the existing selectors, including Dungeon item customization. Existing saved icon IDs remain unchanged.

The Exchange balance retains its leading Eurodollar icon and now formats only the numeric amount beside it, removing the redundant second currency prefix. Header balances and ordinary prices still use their single currency prefix.

304 tests pass. Mobile checks confirm exactly one Eurodollar symbol in the balance banner, all four icon choices and persistent Inhaler selection. Android compilation and exact bundled-asset parity pass.

## v1.18.0 — Compact Dungeon shop and optional item icons

Dungeon consumables use compact adjacent cards (two columns on phones). Short effect summaries, prices, free-use counts and activation remain visible. The diamond button opens full rules and optional icon editing: existing icon library, custom symbol or uploaded PNG/JPEG/WebP/GIF. Save/clear changes explicitly; choices persist in backups. Assigned icons replace active consumable text on the player card with small accessible icons; unassigned buffs retain text. Stimpack has no ongoing buff to display.

Prices are Stimpack 9,000 €$, Buffout 7,000 €$, Jet 9,000 €$ and Med-X 11,000 €$. Free uses remain free. Overall loot chances stay Mid 35% / High 65%. Given a drop, Stimpack/Buffout/Jet each have 30% and Med-X 10%, identically across tiers. Thus Med-X drops on 3.5% of Mid wins or 6.5% of High wins. Nothing auto-activates on collection.

304 tests pass, covering prices, deterministic loot distribution, icon backup validation and existing combat/recovery behavior. Mobile browser checks verify adjacent 143px sample cards, icon selection/save/reload, active icon versus text fallback, removal and 140% text on 320/390px viewports. Android compilation and exact bundled web-asset parity pass. Physical-device testing remains pending.

## v1.17.0 — Grid Reboot fix, List typography and saved loot uses

Grid Reboot clears deployed devices and pending setup together with the replaced board. This fixes the reported Battery record surviving its tile and causing repeated validation/AI failures. Verified against the exact uploaded pre-failure state and covered by a Battery/Machine Gun regression test with subsequent AI action.

Appearance now has a separate **Mission List text size** slider (60–200%, default 100%), saved through the existing appearance Save flow and included in backups. It controls List typography independently of the global text-size slider; Tiles retain global typography.

The death counter is removed. Zero health is displayed/logged as **Downed**: restore health to continue. Only enemy timeout fails an encounter. Internal legacy status names and historical records remain compatible; no progress or old streak records are rewritten.

Mid/High drops now select only Stimpack, Buffout, Jet or Med-X, retaining the 35%/65% chances. Each successful drop banks **one free use**, carried between encounters and saved in backups. Drops never activate automatically and never consume user-made reward stock. Existing user reward inventories remain intact. Each Dungeon shop item shows its free-use count; **Use free** applies the item on demand, consuming one credit only after successful application and charging no Eurodollars. Once free uses are exhausted, its normal Buy & use price returns. Failed/duplicate uses consume neither inventory nor money. Ongoing buffs still cannot stack with themselves.

Validation: 301 tests, independent slider save/reload, free-use shop/count/activation/no-charge browser checks, removed-counter checks, Android compilation and bundled-asset parity. Physical-device testing remains pending.

**v1.16.0 — Diagnostics & compact layouts:** Export Dungeon diagnostics from failure popups or Config → Dungeon recovery. Captures recent before/after combat state before repair, with privacy redaction and copyable summaries. Deck is a compact retro terminal matching the Attribute Network panel. Mission List now uses real compact rows, scaling with text settings and retaining all metadata except tags. [Reporting guide and validation](docs/DUNGEON-DIAGNOSTICS.md).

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

## v1.14.0 — Alarm dismissal and Dungeon recovery

Ringing alarms expose an in-app Dismiss control and a permanent Config backup button. Combat replay validation no longer rejects otherwise valid encounter progress: invalid replay cache is dropped, with a narrow combat-history repair fallback. Config → Dungeon recovery refreshes a stuck grid and clears replay/audit data after confirmation, preserving HP, enemy HP, mana, currency, streak, healing budget and deadline. Recovery does not undo rewarded turns. Failed combat actions pause AI retry until recovery/resume.

Deaths no longer break streaks. New Low/Mid/High encounters expire after 2/4/6 days; existing encounters keep their deadline. Historical death-loss records remain historical. The consecutive High-tier Boss Streak still ends after a Low/Mid victory.

Exchange separates Dungeon Items and User-made Items. A Combat Stim costs 1,000 €$ and heals up to 300 HP, limited by missing HP and the shared 1,300-HP recovery budget; no charge when healing is unavailable. Mission healing still bypasses the budget.

Missions have a saved Tiles/List toggle. List hides tags visually and compacts layout while retaining icons, descriptions, dates, recurrence, step progress, rewards and controls. Filters apply to both views.

Validation: 291 tests; mobile browser checks for alarm bridge dismissal, saved list selection, shop sections and recovery controls; signed Android build. The exact reported save was unavailable, so the specific replay failure was not reproduced. Device alarm/full-screen behavior still needs physical-phone testing.

Dungeon now uses weighted random encounters (starting 60% Low / 30% Mid / 10% High), progressive odds every five wins, fixed 28-damage Strike gems, revised player abilities and character-specific enemy loadouts/criticals. Staged swaps and viscous mana particles make turns easier to follow. A compact header, collapsible enemy card, mana-icon ability controls, Zen and an always-open log focus the game screen. All 43 enemies now use simple Lucide symbols matching the existing library, including Dog for Mongrel and Bear Face for Yao Guai. [Preview the icons](docs/ICON-SOURCES.md). All icons are reusable. Circuit art is centered and mana counters rise in order as particles arrive. Dungeon can mirror linked Attribute icons/images. Read the [full rules and validation](docs/DUNGEON.md). Android version code 39, same signing certificate. Physical-device testing remains pending.

**v1.13.0 — QOL:** nine routine/health/Eurodollar icons; notification-only overdue nudges every two days by default, configurable in Reminders & alarm audio. Due date is the default sort, with app-owned dropdowns, reverse order and independent All/Calendar/Non-Calendar filtering; return/reopen resets those defaults. Recurring quests fail at the 24-hour-before-next-repeat cutoff, release successors at cycle start after failure and reject extensions past that limit. Daily quests fail at their deadline. Calendar swipes move days, weeks or months; weekly timelines move one day while the week strip moves a full week. [Rules and validation](docs/QOL.md).

**v1.12.0:** five-win odds progression reaches 50% Mid/50% High at 20 wins and 100% High at 45. Small Streak History control shows dated win runs, highest records and consecutive High-tier Boss Streaks. The first death per enemy preserves streaks; a second death breaks both, while timeout also loses the encounter. Mid/High health and remaining HP in older active fights double once; rewards and player HP remain unchanged. Historical replay accounting stays original.

**v1.11.0:** Mine Kits and Minefield place Mines only in the top row. Both actors can swap Mines when the swap makes a legal move, detonating them immediately. Mines have 2 shared health, lost to falling and destroyed circuits above in their column; side clears do nothing. Health-triggered explosions happen after gravity. Creators take half damage (rounded up), with the same 30% self-cripple chance. Mystery cap is now six.

**v1.10.1:** base boards, no-moves reshuffles and double-Wildcard wipes are Mystery-free. Mysteries enter only at the top row during normal refills, capped at five. On first Dungeon entry after updating, existing fights receive a fresh board once, preserving encounter health, mana, currency and deadline.

**v1.10.0:** special-circuit rework: no random Mines; Mystery has 4 shared health, lost to falls and orthogonal clears. Reveals Grenade, Mine Kit, Turret, Machine Gun or Battery. Setup choices persist before turn completion and the AI makes equivalent choices. Mission cards lead with artwork and a small completion control in the upper-right; hold to select multiple missions for confirmed deletion. [Updated rules](docs/DUNGEON.md#special-circuit-rework-v1100).

**v1.9.3:** removed the player-card Mine warning. Compact mode also hides the Attribute-tap hint; expanded mode retains it.

**v1.9.2:** the compact player card now follows the reference layout: one-line name/HP header, 4 px health bar, tight vitals/recovery rows and five short ability tiles. At 390 px/default text it is approximately 165 px tall (previously 208 px). Long Attribute names use an ellipsis with full accessible names; ability costs and all active statuses remain visible, and expanded mode is preserved.

**v1.9.1:** Charge ×2 has been removed for both sides, including its UI, accumulation and AI valuation. Four-match extra turns and five-match Wildcards remain. Old live Charge progress is discarded without changing health, mana, rewards or recorded replay totals.

**v1.9.0:** compact/expanded player cards with a saved independent toggle and the existing assets. Field Patch costs 12 BODY mana. Turrets retire at the bottom row; a bottom-created Turret fires once, disappears and fully resolves resulting falls/matches.

**Falling objects:** Mines and Mystery gems are immovable. Mines explode on their second cumulative row of falling and hurt the mover; Mystery gems activate after three rows, or together in a line of three. Every group member resolves before gravity, protected from its group’s Grenades. Mimic copies its landing piece below, disappearing if there is none. Every AI tier now uses tactical lookahead for objects, abilities, mana and player replies; higher tiers search more options. Saved fights/replays migrate.

**Card layout:** enemy Info shows only its assigned talent’s values. A shorter compact card keeps every weakness, attack circuit, health, status, talent timer, paid ability name/cost/mana meter and reward/loot display. The previous compact card is now Expanded; the former large card has been removed. Icons and combat controls are preserved.

**Combat feedback:** Strike rounds hit the stat cards, four-matches explode in bright sparks and five-matches in rainbow glow. Strike hits can inflict a one-action circuit lock (15%; critical hits 30%). Mystery objects reveal Stim, Grenade, Mimic or a rarer stationary Turret; separate Mines use their visible fall fuses. Compact enemy cards use horizontal telemetry. Enemy mana theft/drain is halved. [Complete object and combat rules](docs/DUNGEON.md).

Field Patch now heals **10 HP per destroyed circuit**, gains **no mana**, and deals damage only through half-strength Strikes (**14 each**) during its three swaps. Every enemy has an attack Attribute (High enemies have two), dealing 7 damage per matching circuit. All enemies now have strategic board/control abilities and one automatic free talent: Minefield, Signal Veil, Strike Overdrive, Mana Siphon, Reactive Plating, Mana Lock, Countercharge or Grid Reboot. Compact cards show attack channels and talent timing. Mines stay visible, and concealment cooldown starts after its two-action effect ends.

Dungeon has permanent 1,400 maximum HP, a shared 1,300-HP non-mission recovery budget per encounter, Stim Fatigue, seven-day encounter deadlines, redesigned player abilities, clean stat cards and replayable last actions. Mission XP always bypasses the combat-healing budget. Glass cracks, bullet holes and persistent scorch overlays remain removed. Strike projectiles now use short, clean card impacts. Damage numbers, card shake, sounds, glowing mana and Cloak outlines remain. Compact cards retain weaknesses. Read the [full combat rules, migration and validation](docs/DUNGEON.md).

Cyberdeck interface, a 24×32 pixel operator with 18 hairstyles, accessories and colors, operator analytics, four theme presets, three subthemes, custom colors, and explicit appearance saves. Editing colors or subthemes marks the theme Custom; navigation prompts to save unsaved appearance changes.

Missions require due dates and times. Select 0–5 evenly spaced pre-reminders between creation and deadline, or edit their individual times. The due alert is separate. Completed, failed, and deleted missions cancel their pending alarms. Repeating missions generate fresh schedules. Existing v1 progress and JSON backups migrate to v2; old missions receive zero pre-reminders until configured.

XP can be disabled per mission. Base XP is 20, Friction and Resistance each contribute 0–48, Slip Rate contributes 0–48, and Drain contributes 0/24/56/96. Automatic credits follow XP (including a zero payout when XP is disabled); manual credit overrides remain independent.

## UI and mechanics 2.0 (1.0.0)

A calmer, more readable cyberdeck with spaced quest cards, larger controls and consistent color roles. Calmer Interface is on by default; reward motion can be reduced independently. OS reduced-motion preferences are respected. No universal ADHD font/color claim is made. Read [design rationale and research](docs/UI-2.0.md).

**Character studio 2.0:** live preview, focused sections and silhouette galleries; 36 hairstyles, 18 outfits, 18 accessories, 8 faces, 6 expressions, 6 brow styles, 6 facial-hair styles, 6 eye styles and 3 builds. Individual clothing/item palette controls, additional face/outline colors and existing GIF support are preserved.

**€$ currency:** automatic max-rated missions pay €$5,200. Existing balances, mission amounts, reward prices/increases and historical currency entries scale together 100× once, preserving purchasing power. Stock, XP and inventory stay unchanged. New manual amounts use the new units; backups carry an explicit unit marker.

**Reward transfer:** a centered earned-versus-total dialog animates particles, money, XP-bar progress and level-ups with selected reward sounds. Accounting saves first. The panel closes one second after its last effect; Continue/Escape/Android Back can skip it. Transfers use bounded visual/sound bundles, avoiding thousands of simultaneous sound events. Reduced-motion mode shows a short static summary.

Android version code 15, same signing certificate. Domain and mobile browser validation passed; phone testing remains pending.

## Notification-first reminders and alarm audio (0.9.0)

All pre-reminders and deadline alerts now default to **notifications**, including migrated quests. In each mission’s Schedule section, toggle **Alarm** separately for each pre-reminder and deadline. Scheduling remains exact using Android AlarmManager; delivery mode determines notification versus ringing alarm, not the scheduler API.

**Config → Reminders & alarm audio** provides independent Android notification/alarm sound lists and file uploads. Mission Schedule includes separate notification/alarm overrides, greyed out and disabled when that delivery type is unused. Empty mission selections inherit global defaults; empty global selections use Android’s system defaults. Overrides are preserved when temporarily disabled. Reward/XP/credit sound settings remain separate.

Uploaded audio uses Android’s document picker with retained URI access; it stays local and is not uploaded to a server. Backups keep sound references, not the audio files. Reselect audio on another phone. Missing/unreadable files fall back to the relevant system default. Android channels are keyed by notification sound so each mission can use its own selected jingle. Channel overrides made in Android settings remain authoritative.

Alarm-mode events start a foreground media playback service with looping alarm-stream audio, a Dismiss action, and a lock-screen alarm activity via a full-screen intent. One alarm rings at a time; a newer alarm replaces the currently playing one. Ringing stops automatically after ten minutes. A default-on **Volume buttons dismiss ringing alarms** setting applies while that alarm activity is active, including over the lock screen. Android does not allow global interception of those keys when it keeps the activity in the background. On Android 14+, use **Android alarm-screen access** to allow full-screen alarms. Users can always dismiss through the notification action. Android controls full-screen eligibility, channels, volume and Do Not Disturb; bypass is not claimed.

Validation: 77 domain tests, mobile browser native-picker simulation, override persistence and conditional control checks, Android compilation and signature verification. Hardware sound playback, locked-screen presentation, provider-specific file access and physical volume-button behavior require phone testing. This is a development APK (version code 14), signed with the existing development certificate.

## Attribute and Skill description previews (0.8.3)

In Mission and Side Quest Rewards, hold an Attribute or Skill icon to read its description without leaving the draft or changing XP selections. Locked Skills can still be inspected. Tapping the icon or activating it with the keyboard also opens the preview; close it with × or Escape. Empty descriptions show a clear fallback, and moving to scroll cancels the hold. Android version code 11, same development signing key; physical-device testing remains pending.

## XP assignments, scalable navigation, and battery (0.8.2)

Rewards groups Attributes and their Skills using contrasting theme colors, explicit type/XP labels, and indentation. Skills are greyed out and disabled until their parent Attribute is checked. Turning an Attribute off clears its selected Skills. Opening an older child-only assignment checks its parent automatically, preserving the existing XP relationship. XP formulas and awards remain unchanged.

Bottom navigation buttons now grow to their full label width, including user text scaling, with space between buttons. The strip scrolls horizontally and keeps the active tab visible. Labels do not require reducing text size below default.

The header shows a battery icon, percentage, charging indicator and low-battery color. Android reads its current sticky battery broadcast without a new permission and refreshes approximately every 15 seconds while open. Web uses the Battery Status API where supported and hides the indicator when unavailable. Camera-cutout clearance remains intact.

Validation: 73 domain tests; mobile browser checks for gating, legacy selections, contrasting states, battery bridge simulation, and 320–430px layouts at 100–140% text / 120% interface scaling. Native compilation/signature verification passed; physical-phone battery behavior still needs device testing. Android version code 10.

## Swipe navigation and mission labels (0.8.1)

Mission cards show only the automatic quest-type tag, without a second plain type indicator. The mission-list Main Mission tag displays as **Main**; Calendar retains its existing type headers and tag labels.

Swipe left/right across page content to move forward/backward through the main navigation tabs. Inside the mission creator/editor, swipes switch Quest, Schedule, Rewards and Customize without saving or discarding the draft. Vertical scrolling, sliders, text inputs, horizontally scrolling controls and other dialogs retain their own gestures. Navigation stops at the first/last tab, and unsaved appearance changes still use the existing save prompt.

Validation: 73 domain tests plus mobile browser checks for both swipe directions, editor draft preservation, control/vertical gesture exclusions, mission-only labels and unchanged Calendar presentation. Android version code 9; physical-device testing remains pending.

## Completion, Attributes, and protected organization (0.8.0)

Android now hides both status and navigation bars in immersive mode, including the gesture line where Android permits it. Swiping can temporarily reveal system navigation. Camera-cutout safety and keyboard insets are preserved. Native behavior still needs physical-device verification.

The mission board and Calendar use one completion confirmation. Unchecked subtasks can be finished together with the quest after explicit confirmation; unfinished child missions are listed with direct links. Confirmation guards prevent stale/double awards, including unlimited side quests. Zero-XP quests and unavailable audio do not block completion. Validation/storage errors leave progress unchanged and permit retry.

Completed Calendar-opted quests remain in the month agenda, Day/Week timeline, and Schedule. They are slightly desaturated with a visible **✓ Completed** indicator. **Config → Completed Calendar history** offers optional automatic cleanup, **off by default**, with **4 years** selected initially and a **1–8 year** range. Age is measured from the individual occurrence’s creation date. Cleanup runs when opening/saving the app and removes only completed, opted-in quest records; earned XP, credits, Attribute/Skill progress and the activity log are preserved. The app does not run a background deletion service.

The former main Skills are now **Attributes**; former subskills are **Skills**, opened inside their Attribute. Existing assignments and XP are preserved: an Attribute receives its full mission XP once, and each selected Skill receives 45%. Every Attribute/Skill has a required **Paired tag** in its editor. A same-name tag is created automatically; choose another existing tag to move the pairing. Automatically generated names follow entity renames until the tag is manually renamed. Paired tags apply only through selected Attributes/Skills, and selecting a Skill also applies its parent Attribute’s tag. They are excluded from manual quest-tag selection. Tag colors still control linked Calendar text.

A tag cannot be deleted while paired with any Attribute or Skill, including paired descendants of a tag being deleted. Move all pairings first; deleting an Attribute/Skill releases its pairing. **Main Mission** and **Side Quest** are automatic, fixed, undeletable tags. The mission board and Calendar each have separate **Attributes**, **Skills**, and **Tags** multi-select controls with visible checkmarks. Options within Attributes/Skills match any selection; groups combine to narrow results. Tags supports any/all matching and includes the two fixed quest tags, while paired tags are represented by their entity filters.

Validation: **73 domain tests**, browser completion flows, protected tag/reassignment workflows, combined filters, narrow mobile/enlarged-text layouts, and offline checks. The downloadable APK uses version code 8 and the same development signing certificate as v0.7.0. Physical-device testing remains pending.

## Quest details, time slots, and per-date edits (0.7.0)

Tapping a quest on the mission board or Calendar opens the same read-first detail view: description, tags, actual deadline, slots, payout, schedule, effort estimate, checkable subtasks, child missions, **private notes**, Calendar notes, skills and location. Projected dates show template notes/subtasks without presenting them as completed progress. Three dots or a long press opens the full editor. Completion still requires confirmation.

The creator/editor has four focused sections — Quest, Schedule, Rewards, Customize — with all existing controls retained. Switching sections keeps the draft. Required-field validation opens the relevant section. Icons are searchable and the original 50 IDs remain unchanged.

**Time slots** are optional when Add to Calendar is enabled: up to eight non-overlapping same-day start/end ranges. Blank slots appear separately at the top as **Any time**, without reserving hours. Slots reserve their exact hours in Day/Week and show their ranges in Schedule. A quest with a 19:00–22:00 slot appears only on its actual/repeated dates; slot duration never creates extra calendar days. Recurrence now includes **Yearly** with the existing interval/end/month-pattern controls; no biannual option was added.

From an occurrence’s details, or the date’s agenda card, choose **Edit this specific date’s Timeslots & Deadline**. Save or reset that date independently of the series. The change updates the actual occurrence’s displayed deadline, alarms, reminders and Vitals. Its original recurrence anchor is preserved. Changing only slots preserves custom reminder times; changing the deadline redistributes that occurrence’s pre-reminders evenly. Projected dates remain projections until the recurring quest engine creates the next actual quest on completion.

Full backups and Calendar JSON v3 preserve date overrides. ICS exports slots as real timed events, untimed entries as dates, and overridden dates with exclusions/replacement events. Daemon metadata preserves exact slot/deadline/override settings on direct round-trip; external calendar clients may omit that metadata. External arbitrary recurrence exceptions remain unsupported. Slots are restricted to one local day; repeat the quest to schedule several days.

The library offers **262 named icon choices**: the original 200, 43 enemy assignments, COOL shades and six reusable object symbols. Enemy symbols use standard Lucide artwork, including exact reuse of existing library symbols where appropriate. Lucide attribution and ISC license are bundled in [icons-LICENSE.txt](dist/icons-LICENSE.txt).

Validation: 56 domain tests and mobile browser checks for read-first details, subtasks/private notes, three-dot/long-press editing, creator sections, yearly recurrence, untimed entries, daily time blocks, isolated date overrides, and JSON/ICS exchange. APK compilation/signature checks pass; physical-device testing remains pending.

## Mobile Calendar and stable tags (0.6.0)

Calendar now opens with an Android-style month grid: large tappable dates, colored event dots, a selected-day agenda with full-size colored quest titles, and focused controls for Today, search, date navigation, and creation. View selection opens a sheet for Month, Week, Day, or Schedule. Week shows a seven-day strip and timeline. Search, any/all tag filters, cleared-event visibility, and import/export tools are available without crowding the month view. Existing quest, skill XP, recurrence, confirmation, notes, and calendar file integration remain intact.

**Skills → Add tags** opens the shared tag library. Create, rename, recolor, or delete reusable tags; turn on **Subtag** and select a parent for one-level tag groups. Mission/skill/reward editors now select multiple tags rather than typing categories. Tags can also be created inline without losing the quest draft. A primary selected tag determines the Calendar title color. Parent filters include their subtags; Calendar supports matching any or all selected filters.

Untagged quests receive a saved random color from an editable palette, balanced across existing colors when created. In **Config → Calendar colors & tags**, edit/add/remove palette colors, shuffle untagged colors, manage tags, or manually choose a color for an individual untagged quest. Tagged quests use their tag's shared color; editing that tag updates every linked event. Hue is preserved while text shades are adjusted for readability in light/dark themes.

Existing categories and old calendar tag strings migrate into reusable tags. Progress, balances, skills, deadlines, and earned history are preserved. Renaming uses stable IDs. Deleting a tag removes assignments (and its subtags when deleting a parent), without deleting quests/skills or changing XP.

Backups preserve the catalog and assignments. Calendar JSON v2 includes tag definitions, hierarchy, primary colors, and quests, and still accepts v1 calendar files. ICS includes ordinary categories/color plus Daemon tag metadata for exact hierarchy round-trips. Import merges matching tag paths and keeps the existing local library's colors.

Validation: 43 domain tests plus mobile browser workflows for tags/subtags, multi-tag assignment, shared colors, parent filtering, inline creation, calendar file exchange, and narrow/enlarged-text layouts. APK build/signature checks pass; physical-device testing remains pending.

## Quests, recurrence, Calendar, and sound deck (0.5.0)

Creating a quest begins with **Mission** or **Side Quest**. Side quests keep 100% of profile/skill XP and pay exactly 50% of the calculated/manual base credits (half credits are retained to two decimal places). Every completion requires a confirmation showing the actual payout.

Only side quests offer **Repeatable**: infinite uses, no deadline, no pre-reminders, no calendar date, and no automatic removal from the board. Each confirmed use increments the use count, grants the payout, and resets subtasks. Delete manually when finished.

Scheduled quests support daily, weekly, biweekly (two-week), monthly, and yearly recurrence; an interval multiplier; weekday selection; monthly day-of-month with clamp/skip for short months, or ordinal weekday (including last); and never/date/count endings. Completion generates the next future occurrence while respecting missed dates and end rules. The on-device local clock time is preserved through DST.

### Integrated local Calendar

Calendar has month, week, day/hour, and agenda views, date navigation, Today, quest-type filters, additional tag filters, text search, cleared-event visibility, event details, and completion/edit actions. The primary tags are **Main** and **Side Quest**. Only quests with **Add to Calendar** enabled appear. Enabling it reveals event duration, color, all-day/busy flags, tags, and separate calendar notes. The quest deadline is the event start. Timed durations can span days; the all-day setting represents one local day. Recurring future dates are projected, without granting progress. Editing a projected event edits the current quest/series.

Calendar JSON preserves exact quest settings. iCalendar `.ics` exports to other calendar apps and imports ordinary timed/all-day events, IANA time zones, daily/weekly/monthly RRULEs, tags, descriptions, and locations. Imports preview the count and event list, merge rather than replace existing quests, skip duplicate identities, and never grant XP/credits. Future imported quests can schedule deadline alarms. Imported recurring times follow the device’s local clock after conversion.

This is an offline local calendar, with no Google/Outlook account sync. Arbitrary iCalendar recurrence exceptions, RDATE/EXDATE, and unsupported complex combinations are rejected with a message; export such calendars as individual events. JSON is the lossless option for Daemon-specific settings. Scheduled background alarms remain Android-only. Projected future dates are not yet separate scheduled Android alarms: an actual next occurrence is created on completion.

### Reward sounds and Android display

Completion, XP, credits, and level-up each have **four original synthesized cues**, preview controls, and local audio upload. The original Wasteland terminal level-up cue uses retro sci-fi arpeggios; no game audio is copied. Mute/volume apply globally. Accepted local clips are up to 12 seconds and 550 KB, stored in backups. Browser/app storage quotas apply.

Android auto-hides the status bar, allows transient reveal by swipe, reserves system/cutout insets, and shows a local live clock/date in the cyberdeck header. The center of the mobile header is empty for a centered camera. The bottom tab strip scrolls horizontally and keeps the selected tab visible.

Validation: 34 domain tests, browser workflows for confirmations, repeatable quests, scheduled recurrence, Calendar import/export and duplicate handling, custom audio persistence, and four mobile widths with enlarged type. APK compilation and signature verification pass. Physical-device audio, alarm, cutout, and status-bar testing remains outstanding.

## Credits, skill web, and part colors (0.4.0)

New mission credits default to `round(XP / 5)`. Rating changes update the displayed amount immediately. Typing a different amount marks a manual override; **Reset to XP default** returns to automatic calculation. Completion and history use the same calculated payout, and repeated missions retain their auto/manual setting. Existing balances/history are unchanged; payouts from pre-0.4 backups are preserved as manual, with the reset button available to adopt the new default.

The Deck displays operator telemetry, analytics, and a connected skill radar instead of mission cards. The compact radar covers all main skills. Tap it for a larger web containing all main skills and subskills, with a complete numbered legend. Points represent cumulative XP on one common linear scale, so lower stats sit nearer the center. Zero XP remains at the center. One/two skills and empty profiles are handled; dense graphs can be panned inside the expanded dialog.

The operator editor separates Body & Hair, Eyes, Outfit Parts, and Equipment Parts. Six eye shapes include iris, white/highlight, and pupil color controls. Every clothing style and equipment item has its own saved palette with selectors matching actual sprite regions (fabric, lining, plates, lenses, straps, lights, and other parts where applicable). Trousers and footwear are included in outfit palettes. Changing styles preserves their individual colors. Saves and JSON backups include all palettes; older profiles receive defaults without losing previous hair, skin, outfit, or iris colors.

## Vitals, subskills, and mobile customization (0.3.0)

- Energy controls and direct hairstyle cycling have been removed. Hair changes happen in the operator editor.
- Vitals is green with a tall heartbeat when no unfinished mission is overdue; orange with smaller peaks from the first overdue instant up to 72 hours; red at 72 hours overdue for even one unfinished mission. Failed missions remain unfinished; completing/deleting the oldest overdue mission updates the display. It refreshes every minute while open and on resume.
- The mission and skill editors include 50 original vector icons. Existing emoji and image uploads are preserved.
- Open a main skill to see/add/edit its subskills. Select subskills in the mission editor. Each selected subskill earns exactly 45% of its main skill’s XP for that mission (two-decimal precision), without splitting the amount. Selecting a subskill credits its main skill the full mission XP once, even if that main skill or sibling subskills are also selected. Unselected subskills receive no XP. The profile still receives only the mission’s original XP. Disabling mission XP also disables subskill XP.
- The editor includes 18 distinct hairstyles, nine clothing silhouettes, and 12 item options, plus colors and a 60–160% character-size slider. Appearance includes 85–140% text size and 85–120% interface-size sliders, with the same Custom/Save workflow.
- Mobile layout puts the character screen first, with Vitals and identity below. Touch targets, icon grids, skills, configuration, and editors adapt to narrow screens and enlarged type.
- V1 and earlier v2 backups migrate without changing earned progress. Deleting a main skill deletes its subskills and removes their mission links, while preserving historical XP and event records.

## Android alarm setup

Onboarding requires notification access, exact alarm access, and a battery optimization exemption before entering the deck. Alarms use AlarmManager, a high-importance alarm sound channel, persistent schedules, and reboot/update/time-change restoration. Config includes a test alert.

Android **cannot guarantee unrestricted delivery**. Do Not Disturb, notification-channel configuration, force-stop, Doze throttling for closely spaced alarms, and manufacturer power controls remain in effect. Web notifications require an open tab; background scheduling is Android-only. Physical-device alarm, reboot, and permission testing is outstanding. Browser/domain tests and APK signature/build verification pass.

Export a backup before updating or uninstalling. This APK uses the same local development signing key as v0.1.0, enabling in-place updates for that build. Independently generated CI APKs may use another key.

## Start locally

Requires Python 3 and Node.js 22+ for checks. No npm dependencies or frontend build step.

```sh
npm run dev
# Open http://localhost:5173
npm run check
npm test
```

`dist/` is the complete web app and can be served by any static host over HTTPS. The `.openai/hosting.json` file connects the owner-private Sites deployment. That deployment is distinct from GitHub repository visibility.

## Included in v0.1.0

- Create/edit/delete missions, skill associations, categories, descriptions, private notes, locations, and estimated durations.
- Difficulty, urgency, and fear determine XP; successful missions award configurable coins.
- Parent missions and checkable subtasks gate completion; duplicate, fail, and reopen failed missions.
- Daily, weekly, and monthly recurrence creates a fresh occurrence on completion.
- Search, category/status filters, suggested/due/XP/name sorting; deadline-based suggestions.
- Custom skills with individual XP and quadratic levels.
- Reward shop with stock, escalating costs, purchases, inventory, and consumption.
- Custom uploaded images for mission/skill/reward icons, avatar, and dashboard cover; local image resizing.
- Theme accent, light appearance, compact layout, and activity history.
- JSON backup export/import, including images and progress, across web and Android.
- Offline app shell and bundled fonts; responsive layouts and reduced-motion support.

New profiles start at zero XP/coins. Example missions, skills, and rewards are editable starting points. Web and Android currently have independent device storage. Export/import transfers progress; there is no automatic synchronization or server database.

## Android

Minimum Android 8.0 (API 26), target API 35. Install an up-to-date Android System WebView.

Install JDK 21, Android SDK platform 35 and build-tools 35.0.0, plus `zip`. Accept the Android SDK licenses.

```sh
export ANDROID_SDK_ROOT=/path/to/android-sdk
bash scripts/build-android.sh
```

Output: `android/app/build/daemon-deck-debug.apk`. This is a signed development APK for sideloading, not a Play Store release. Its development signing key is generated locally and ignored by Git. Preserve that key securely for future updates to the installed build. Different CI runs produce different debug keys; uninstalling loses local data, so export before replacing an installation signed by another key.

The native shell serves only bundled assets at a fixed HTTPS origin, disables file URL access and mixed content, and provides Android file picking and document saving. No Internet permission, analytics, or account requirement. The Android build uses official `aapt`, `d8`, `zipalign`, and `apksigner` without Gradle dependencies. The GitHub workflow checks the web app and builds an APK artifact when repository access is configured.

## Storage and privacy

LocalStorage holds app data, including resized uploaded images. Browser storage quotas apply; export backups regularly. Clearing site/app data removes progress. Backups contain personal notes and images: treat them as private. Backup imports validate the schema and require confirmation before replacing local data.

## Reference and scope

See [APK feature review](docs/APK-REVIEW.md). This is an original implementation inspired by LifeRPG's workflows; no source code, branding, icon pack, or other assets were copied from the supplied APK. The APK was inspected statically, not run in an Android emulator. Exact behavioral parity has not been established. XP/priority algorithms are original and documented in `dist/engine.js`.

Not included yet: scheduled/background notifications, custom notification sounds, home-screen widgets, calendar/map views, automatic sync, or importing LifeRPG's proprietary database. See the feature review for details. These are explicit follow-up work, not hidden working controls.

## 0.8.4

Missions opens on Today; All replaces Pending and includes all unfinished missions. Most recent sorts by creation time, newest first. Config ends with a completion-only audit log and an experience reset requiring exact typed CONFIRM. Reset clears character, Attribute and Skill XP, returning levels to 1, while keeping credits, quests and history.

## 0.8.5

Most Recent is now the default mission sort; Suggested has been removed from the menu. Android version code 13.

## Customize, urgency and shared colors (1.0.1)

Mission Customize is grouped into Quest appearance, Organization and expandable Connections & location. The mission-only Title color from tag control is removed; existing stored Calendar color choices are preserved.

Urgency is a separate 1–5 slider in Quest, affecting mission-card emphasis without changing XP or alert delivery. Level 1 retains the theme’s standard card appearance; levels 2–5 progressively tint the card and border. Config → Urgency colors lets you customize/reset each of Neon, Acid, Amber, Ghost and Custom independently. A visible urgency number accompanies the color. Calendar retains its tag/event colors.

All color pickers provide a shared saved palette (up to 48 colors) and an Original swatch. Original captures the color before its first edit for that theme/control, is retained in backups, and remains available after editing. Save color adds the current value; saved colors can be removed in Config. This applies to appearance, character parts, tags, Calendar colors and urgency palettes.

Reward presentation now has a subtle Tap to skip hint and no Continue button. Tapping the dialog or backdrop, Enter/Space, Escape or Android Back dismisses it without changing awards. Animated rewards close three seconds after the last effect; reduced-motion summaries remain for three seconds. Android version code 16; physical-device testing remains pending.

## Urgency borders and independent fills (1.0.2)

Urgency now changes only the border by default; the previous automatic background tint is removed. Appearance → Urgency colors offers separate Border color and optional Card fill controls for each of the five levels in every theme. Use normal theme fill removes that level’s custom fill; restoring theme urgency defaults resets both border and fill overrides. Existing border choices are preserved.

Custom fill is applied as the background color, never as an overlay/filter/opacity across card content. Text/accent colors remain unchanged when legible, otherwise they are adjusted within that card to reach 4.5:1 contrast against the selected fill. Custom-filled tag labels use readable neutral text while retaining their colored markers/borders. Mission-button hover brightness is removed to avoid washing out text. Saved/Original swatches remain available for both color controls. Android version code 17; physical-device testing remains pending.

## Deadline extensions (1.0.3)

Active dated quests offer Extend due date beside Complete quest. Extensions retain the first original deadline, show both dates on the card and details, and display calendar days since the original date (or days until it when still future). The extension changes one occurrence via date overrides; recurrence anchors remain intact. Future reminders redistribute to the extended deadline. New recurring occurrences start without extension metadata.

QOL validation requires a JDK on PATH for the Android/web recurrence parity test (`javac` and `java`; CI uses Java 21). Android delivery/rearming is implemented natively; web notifications remain session-only.
