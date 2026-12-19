# Original card appearance restored — 1.27.1-qol2

Note tiles retain their original subtle tint, colored left edge, spacing and theme text. The editor and reader share that same tint and edge treatment, rather than solid paper colors. New-note autosave and explicit Save for existing edits remain. Keyboard docking/panning and all note features are retained.

Validated in Chromium at 320px/390px portrait and 844px landscape: exact card/editor background, text, left-edge color and width matches; creation autosave, manual edit save and keyboard docking. Signed Android build verified. Physical phone testing remains pending.

# Colored notes and automatic creation saves — 1.27.0-qol2

New notes save immediately as content is entered, with no Save button. Existing edits remain drafts until Save. Reader, editor and two-column tiles share the chosen sheet color and contrasting ink. Full keyboard panning/docking, search, pins, checklists, images, selection and mission tools are retained. [Current behavior and checks](QOL-27.md).

The following sections document earlier releases.

# Notes toolbar update — 1.23.0-qol2

The writing area expands within the existing note dialog. A note-only toolbar offers bullets, checklist markers, image upload and Save, with arrows to access bold, italic, heading, strikethrough, underline, highlight, quote, inline code and Preview. Formatting wraps selected text in lightweight markers; Preview and saved/linked notes render the styling safely. HTML in note text is escaped. Enter continues bullets/checklists; Enter on an empty list item exits the list. Shift+Enter inserts a plain newline. On keyboard resize, the note dialog uses the available viewport and hides secondary controls while preserving the toolbar and Save. This affects note creation/editing only.

Up to six PNG/JPEG/WebP images per note are resized/compressed locally, appear in the reader and linked mission notes, and are included in saved notes, drafts and backups. Remove image is available in the editor. Storage-full failures retain the editor/draft rather than reporting a successful save. Images stay in the source note when transferring text/checklists to a mission.

Pinned notes appear above All notes only while it is collapsed; opening All notes hides that separate pinned strip. Resistance notch 1 is Sure. All reminder timing/delivery modes accept up to 20 pre-reminders, including per-reminder Alarm toggles.

Validation: 364 tests pass. Browser checks cover list continuation, formatting, safe rendering, image save/read, pinned visibility in both states, 20 reminders, Sure label, and simulated keyboard resize with the toolbar Save remaining inside the viewport. Android build and package asset parity pass. Physical keyboard/IME behavior still needs testing on the phone.

# Deck notebook — 1.22.0-qol2

Branch: `QOL_V2`. No new branch, watch build or bridge build.

## Notes

Notes sit between the operator card and Billboard. Pinned cards are shown while All notes is collapsed. All notes includes every saved note; title/body search reveals matching notes, including unpinned ones. Cards use a restrained color border/tint while retaining theme text contrast. Six colors and a custom color picker are available. Search and note text are rendered as text, never HTML.

The note reader has a vertical three-dot menu: Edit, Pin/Unpin, Copy text, Information, Link to mission, Transfer to mission and Delete. Information shows creation/update dates, word count and character count for the title/body. Deletion requires confirmation. Notes sort pinned first, then recently updated.

The editor's Checklist button inserts `[ ] ` at the cursor. Saved `[ ]`, `[x]` and `[X]` markers become interactive checkboxes. Multiple items on a line are supported; each item's content ends at the next marker or newline. Checking an item persists immediately. Ordinary brackets remain text. Empty checkbox markers display but do not generate blank mission subtasks.

An unsaved local draft is updated while typing; Resume unsaved note restores it after a close/reload. Explicitly discarding editing clears that draft. Saved notes, colors, pins, timestamps, check states and links travel in normal full-app JSON backups. The unsaved local editor draft is device-local until saved. There are no accounts or new permissions.

## Transfer versus linking

**Transfer to mission** opens the usual Mission/Side Quest choice, then the existing creator. Title is prefilled from the note; non-checklist prose is the description, and checkbox contents become subtasks with their checked state retained. The source note remains saved. Nothing is created until the mission's Save button is used. Canceling leaves the note intact. The description limit is raised to 100,000 characters so long transferred notes do not silently truncate.

**Link to mission** selects any existing mission(s), including completed/failed ones. The mission's Private notes keeps its original text and displays linked notes underneath it. Note edits and check states are reflected on the next mission view. Save links can also unlink a note. Linking does not award XP or alter the quest's subtasks. Deleting a note removes its links without touching existing private text; deleting a mission leaves its notes intact. Repeated mission copies inherit their linked note IDs like other mission metadata.

## Creator

Description retains its bordered appearance and stays visible without a disclosure arrow. XP tuning sliders remain visible (visually disabled when Earn XP is off), with Earn XP still enabled by default. The existing Attributes & Skills selector sits directly below tuning and before Mission payout. It retains its existing styling, parent/child selection rules and optional expansion. No tag badges are displayed inside it; tag assignment/filtering elsewhere is unchanged.

## Verification

361 automated tests pass, including backup migration, mixed checklist transfer, checked-state edits, note ordering/search, creation timestamps, live linking/unlinking/deletion and invalid imported note data. Existing mission/combat/watch tests remain passing.

Headless Chromium checks cover note creation, pin/unpin, colors, search, checkbox updates, information/copy, live linking, Main and Side Quest transfer, checked subtasks, creator layout, draft recovery/reload and deletion. Layout checks include 320px portrait and 844px landscape with 140% text. Signed Android build, original signing certificate and bundled web-asset equality are verified. Physical Android testing remains pending.
