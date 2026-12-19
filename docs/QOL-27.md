> Appearance correction in phone 1.27.1: original note cards restored (subtle tint, colored edge, original layout and theme text). Reader/editor now match those cards. Automatic creation saves, explicit edit Save and all health/Buffout rules below remain current. See [Notes](NOTES.md).

# QOL V2 — colored notes, Overheal and Buffout

Phone 1.27.0-qol2 (Android version code 66). Install over the current app; existing notes, missions, encounters and current HP are preserved. No watch or bridge reinstall, permissions or pairing changes.

## Notes

Note tiles are colored sheets in a compact two-column phone grid. The reader, title field and writing area use that same chosen color, with black or white ink chosen for readable contrast. Selection, pinning, search, formatting, images, checklists and mission links/transfer remain available.

Creating a note saves each text, pin, image or color change immediately after its first content is entered. There is no Save button in creation or its formatting toolbar; Done or Close leaves the saved note available. Opening an empty creator creates no blank record. If all content in an already-saved note is cleared, the empty record remains rather than silently restoring deleted text.

Editing an existing note keeps changes in a local draft until Save is pressed, including formatting, images, color and pin changes. Cancel/Close asks before discarding unsaved edits. Checking a checklist item in the reader still saves that checkbox immediately. Failed saves leave the editor open and report the failure; a local recovery draft is kept when storage permits. Successful new notes and saved edits travel in full app backups, unlike unsaved edit drafts.

Keyboard docking and full-size editor panning are retained: the note does not shrink while typing, and its separate formatting toolbar sits above the keyboard.

## Health and Overheal

New profiles start at 2,000 HP. Existing profiles keep their actual HP on update; the normal recovery ceiling becomes 2,000.

Every mission XP point adds one HP, including mission completions made on the watch and eligible catch-up completions. Mission healing has no gameplay ceiling: 2,000 HP plus 260 mission XP becomes 2,260 HP, displayed as **Overheal +260**. Re-entering Dungeon, turns, victory, repair, backups and reloads preserve remaining excess HP; incoming damage consumes current HP normally. Health bars fill to their normal ceiling while labels retain the full number.

Non-mission healing cannot add Overheal. At or above 2,000 HP, Stimpacks do nothing and cannot spend Eurodollars or free stock. Below 2,000 they heal up to 700 HP, capped by the normal ceiling and remaining encounter recovery budget. Combat recovery remains 1,300 HP per encounter. Field Patch retains 20 HP per destroyed circuit, bypasses that budget and stops at the normal ceiling without deleting Overheal.

Win recovery is always up to 300 HP, subject to ordinary ceiling/budget limits. The overdue/extended-mission reduction and its popup are removed. Overdue counters and mission deadlines remain separate from health.

## Buffout

Buffout lasts for the current encounter and multiplies damage from cleared circuits before armor/shields:

- Attribute circuits matching an enemy weakness: **7 → 14 damage per circuit**.
- Strike circuits: **28 → 42 damage per circuit**.
- Field Patch Strikes: **14 → 21 damage per circuit**; its other restrictions remain.

Direct ability casts such as Overclock, Turrets, Mines and Cloak reflection keep their existing damage. Buffout no longer adds a flat 10 damage or increases recovery capacity. Existing active Buffout effects adopt these rules. Saves with previously spent recovery above 1,300 still load and retain that usage; no further budget-based healing is granted during that encounter. Historical combat replays retain their recorded results.

## Validation

393 automated tests pass, including real native watch projection checks, Overheal retention across ordinary/watch completion and replay reloads, legacy Buffout imports, damage multipliers and note color contrast. Browser checks cover 320px/390px portrait and 844px landscape, immediate creation saves, explicit editing, discard confirmation, reload, matching sheet colors and simulated keyboard docking. Signed APK, original update signing certificate and bundled asset equality are verified. Physical phone/IME testing remains pending.
