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
