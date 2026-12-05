# QOL V2 — 1.21.0-qol2

Branch: `QOL_V2`, based on merged `main`.

## Late daily completion

Open a failed daily quest from the Failed list and choose **Complete missed daily**, or use its small completion control. The usual confirmation and unfinished-subtask checks still apply. Availability ends 48 hours after its effective deadline (including any valid extension), inclusive. Both manual and automatic failures qualify. Weekly/monthly/yearly failures do not gain this shortcut; the existing Catch-up Review remains separate.

Completion grants normal XP, Eurodollars, Attribute/Skill XP and mission healing once. The record keeps its original occurrence and credits activity to the original effective due day. An already-generated next occurrence stays intact without a duplicate. Existing audit history remains available.

## Compact mission creation

Quest, Schedule, Rewards and Customize keep all existing fields and behaviors. Optional descriptions, subtasks, private notes, reminders, delivery sounds, repeat details, effort tuning, Attribute/Skill assignments, tags and image upload expand on demand. Existing selected reward assignments stay expanded when editing. Appearance uses the existing icon collection and color controls. Editing actions are collected under **More** beside the persistent Save/Cancel footer.

Long explanations become small **i** buttons. Click to read a compact bubble, which disappears after five seconds; click outside or press Escape to close it sooner. Tabs support keyboard arrows, Home and End as well as existing gestures. Each panel scrolls independently so Save stays reachable.

The core-fields-first pattern draws on [Todoist Quick Add](https://www.todoist.com/help/todoist/features/use-task-quick-add-in-todoist-va4Lhpzz) and [TickTick task help](https://help.ticktick.com/articles/7055782422935240704). This reduces initial information density without removing advanced settings.

## Dialogs and navigation

In portrait, app dialogs are centered and capped at 65% viewport height; the creator uses that height consistently. Longer content scrolls. Landscape dialogs may use 90–92% height. Main navigation remains scrollable in short landscape layouts, both the horizontal phone bar and wider-screen sidebar.

## Validation and install

355 automated tests pass, including late-completion boundaries, duplicate prevention, recurrence preservation and completion blockers. Browser checks cover all four creator tabs at 320×640, 390×844 and 844×390 with 100%/140% text, persistent Save, five reminders, yearly recurrence, calendar opt-in, five-second help and end-to-end late completion. Landscape navigation was also checked at 640×360 and 1024×600. Android compilation and signature verification pass. Physical-device testing remains pending.

Install the signed phone APK over the existing app. Watch 0.2.1 and bridge daemon0.2.0 remain compatible; neither needs replacing for this release. No new permissions or data reset are required.
