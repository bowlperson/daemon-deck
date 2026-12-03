# Billboard and Catch-up Review — v1.19.0

## Daily rule and eligible quests

A local calendar day with **0, 1 or 2 quest completions is inactive**. Three or more is active. Time away from the app is recorded separately; it does not decide this classification. The first safe moment on a return/new day opens one Catch-up Review if an inactive date from the previous seven days has eligible missed quests. It waits for an open editor/dialog or Dungeon animation to finish instead of overwriting work.

Eligible quests are dated, unpaid occurrences from those dates: active overdue missions and recurring occurrences automatically failed at their repeat cutoff. Each recurring occurrence is listed separately. Today's quests, manually failed quests, deleted missions, already rewarded completions and infinite undated Repeatable side quests are excluded. The review snapshots its eligible IDs. Later confirmations can make a past day active without removing the remaining items from that already-open review.

The review always uses compact selectable rows, independently of Tiles/List on the Missions page. It uses the Mission List text-size setting. Each row shows its due date, payout, steps, current status and Alarm indicator where configured. Mission titles open full details, including notes/subtasks, above the review. Bulk confirmation also confirms the listed subtasks; active child missions must be completed first (selected children are processed before parents).

## Fixed window and notifications

The two-hour window begins when the review is first presented. Its absolute `openedAt` and `endsAt` timestamps are saved. Closing/reopening, restarting, changing a calendar date or restoring the backup on another phone does not start another window for those occurrences. A fresh review can be offered once per local day for new eligible occurrences; previously offered occurrences do not get reissued merely because their window expired.

The initial notice says to tap to reopen Catch-up Review. Android schedules three notification events: approximately immediately (1 second after creation), at 60 minutes remaining and at 30 minutes remaining. All are **notifications**, using the global notification sound, regardless of individual mission Alarm modes. Every notice carries its exact review ID. The queue runs natively while the WebView is stopped and is restored by the existing boot/update/time-change receiver. Old reminders delivered after expiry are suppressed. System permissions, Do Not Disturb, channels and Android battery policy still govern actual delivery. Web notifications retain the browser's foreground/session limitations.

A visible countdown continues from the same saved deadline. At expiry, claim controls disable. Unfinished review notices alone get muted red styling in Billboard; tapping explains expiry. Completed reviews are marked Reviewed, and further review reminders are cancelled. Expiry introduces no additional mission failure: ordinary active quests retain normal completion, and newer repeat occurrences remain intact.

## Rewards and activity attribution

Confirmation pays the normal full XP, Eurodollars, Attribute XP, assigned Skill XP and mission-XP healing once. Health is applied now using normal mission-healing rules, not backdated to a past Dungeon encounter. There is no extra successor if the recurring series already generated one. Duplicate taps, completed quests, expired windows and repeat confirmations are rejected. A claim ledger plus completion history survives exports/imports.

The confirmation explains that activity is credited to the displayed due date. It does **not** claim to measure the actual moment the user performed the task. The audit records the real confirmation time (`at`) separately from the attributed scheduled time (`creditedAt`) and local `activityDay`, and identifies corrections of automatic failures. Activity views and the Deck completion signal use that credited day, preventing an administrative catch-up session from making today appear to be the day all that work happened. The failed historical audit event is retained; the mission's current status becomes Completed.

Bulk claims provide one compact reward summary and the configured completion/XP/credit/level sounds rather than a separate reward overlay for every row.

## Billboard

Billboard is a compact scrolling panel on Deck. Date arrows page from **Today back seven days** (eight date pages); Today is the default on entry/resume and advances with the calendar. It contains app reminder/deadline/overdue notices, completion/failure updates and review notices. Scheduled history is reconstructed from saved mission records; native deliveries made while closed are retained separately and acknowledged only after the app saves them. These are app notices, not an import of every Android notification from other applications.

Mission targets store the series and occurrence as well as the record ID, so projected native repeats resolve after lifecycle catch-up. Each Android notification has a distinct content-intent identity. Cold starts and warm notification taps route to the appropriate review or mission. Existing editor drafts remain intact beneath notice dialogs. Alarm screens include Open mission in addition to Dismiss.

Status labels are live: **Completed**, **Overdue**, **Overdue+** (an unpaid past occurrence already has a newer occurrence), Pending or Failed as appropriate. Overdue+ details explain the distinction. Deleted targets give a short unavailable explanation. An alarm-clock badge appears wherever a dated mission has Alarm delivery configured, including mission cards, Calendar, details, review and Billboard. Ordinary completed/overdue mission notices never acquire the expired-review styling.

## Recorded presence and moving phones

The full app JSON backup includes `engagement`: last opened/seen times, last measured absence, recorded daily visits and foreground seconds, Billboard history, review IDs/deadlines/offered items and claim records. Use **Config → Export backup**, then Import backup on the other phone. Calendar-only exports do not carry app progress or this data. Native receipt queues are ingested into the saved app data on resume, while open and before ordinary saves.

Tracking starts with this update. Existing completion history is used for past completion counts, but past app opens/time away are not invented. Presence uses foreground/background hooks, native background timestamps and a 30-second heartbeat; foreground duration is recorded approximately. Catch-up Activity distinguishes dates with no recorded visit data. Attributed local days are preserved across backup transfer. This is local data, with no account, cloud upload or automatic cross-phone synchronization.

## Attribute detail

The Deck's small main-Attribute overview remains. Clicking it now opens grouped vertical Attribute/Skill rows with icons, levels, total XP and horizontal next-level progress bars. Skills sit under their parent Attribute; the expanded subskill radar has been removed.

## Verification

321 automated tests pass, including inactive-day boundaries, migration/backup round-trips, cross-midnight presence, fixed expiry, repeated opening, independent recurring claims, Attribute/Skill rewards, healing, zero-XP missions, duplicate protection, successor uniqueness, notice deduplication, native targets, expired claims and malformed backups.

Mobile browser checks cover the compact review, Activity, private notes in linked mission details, reward confirmation, Billboard day paging, reopening/reload without resetting expiry, expired red notices, nine Skills grouped under three Attributes and full JSON export. Native-bridge simulation checks all three alert times/types, occurrence and review routes, durable receipt acknowledgement and expired deep links. Offline reload/claim and 320px layout at 140% global / 200% List text pass. Android compilation/signature and exact web-asset parity are verified for the downloadable APK. Physical-device notifications, cold-start taps and lock-screen behavior still need handset testing.
