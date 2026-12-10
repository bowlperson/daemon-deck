# Keyboard layout — 1.23.3-qol2

Editing dialogs stay horizontally centered while the software keyboard is open, preserving native cutout padding, side margins and rounded corners. A dialog keeps its original vertical position when it fits; otherwise it moves up just enough to stay inside the usable area with a 12px margin. Notes leave room below the editor for a separate full-width toolbar positioned at the keyboard boundary. Closing the keyboard restores normal centered dialogs. Hardware-keyboard use is not treated as an on-screen keyboard; the note editor's Formatting button can expose its toolbar manually.

Other editors retain scrollable content and have their height constrained to the visible area. Focused fields are brought into that area; page-bottom padding permits scrolling further. Oversized textareas are temporarily constrained and restore their height when the keyboard closes.

Android 11+ reports keyboard visibility and available height through window insets. IME padding has been removed from WebView to avoid applying it twice alongside resizing. The web layer combines native geometry with VisualViewport bounds; browsers and older Android versions use a focused-field/viewport-resize fallback. Browser fallback uses a size threshold to avoid treating browser chrome changes as a keyboard. Floating keyboards that do not resize or report obscured space may require manual scrolling.

Notes keep their normal color swatches/custom color input but opt out of the generic color-library decoration, removing its redundant original-color control. Other appearance/color controls are unaffected.

Verification: 368 existing automated tests, JavaScript syntax checks, signed Android compilation, and APK asset parity. Headless browser checks simulate native keyboard geometry on a 390×844 viewport: centered positioning with margins for notes and mission creator, toolbar outside the form and editor bounds, exact keyboard boundary placement, checklist editing, no note color-library decoration, scrollable creator panels and centered layout restoration. These are simulations; physical Android/GrapheneOS keyboard testing is still pending.
