# Hidden status-bar space — 1.23.6-qol2

The user confirmed the grey fill was gone but the unused row remained. That row was native top padding, explicitly taking the display cutout's full height. It was not required for keyboard handling. Native top padding is now zero in immersive mode, and Android 11+ explicitly uses edge-to-edge decor. The existing web header has separate left/right content and an empty center column for the user's Pixel camera. Landscape side-cutout protection is retained. Transient system bars can overlay content until they hide again.

The inset container continues handling bottom IME padding exactly as in 1.23.4–1.23.5. No keyboard sizing, note dimensions or toolbar positioning logic changed. Build/syntax checks, header-at-viewport-top with clock right of the camera, and the existing keyboard viewport regressions pass. Physical Android confirmation remains pending.

# Native background correction — 1.23.5-qol2

The user confirmed the 1.23.4 note position and toolbar spacing but reported a grey strip at the top. The FrameLayout introduced to own keyboard insets had a transparent background. Its top cutout-safe padding exposed the Android window's default grey surface. The new container/window/decor background uses the app's background color, synchronized through a validated six-digit hex bridge method on appearance changes. The WebView background and status-bar color match; native startup has a dark fallback. Status-bar contrast enforcement is disabled so it cannot add its own grey scrim.

No inset calculations, note sizing, toolbar placement or safe padding were changed. The color change retains camera-safe space and the layout the user confirmed. Validation includes signed Android compilation, bundled-asset parity, browser checks for theme-to-native color updates, and the same 550/400/300px keyboard regression checks. Physical Android confirmation is pending.

# Keyboard correction — 1.23.4-qol2

The reported screenshot showed a gap despite synthetic coordinate checks. Previous code mixed full-window physical measurements, cutout subtraction and WebView CSS dimensions; the same source of truth was not used for sizing and docking.

Android 11+ now uses a FrameLayout around WebView with ADJUST_NOTHING. The container alone applies system-bar/cutout and IME padding, making the WebView end at the real keyboard edge. Those insets are consumed to prevent a second application by descendants. WindowInsetsAnimation progress updates that container during keyboard movement. JavaScript receives visibility, rather than guessed CSS geometry, and uses its actual viewport size. Older systems retain adjustResize and viewport detection.

Notes target 78% of the writing space above the toolbar, capped at their resting height, rather than filling nearly all of it. The centered editor keeps its resting vertical position if possible and otherwise moves only enough to fit. Very short keyboard viewports necessarily use smaller margins and scrollable content. The separate toolbar remains at the actual viewport bottom. Cutout-safe margins remain native.

Regression: scripts/qa-ime-layout.mjs checks 550/400/300px resized viewports, toolbar edge equality with zero gap, no editor/toolbar overlap, comfortable top space at 550px, checklist editing and centered restoration. Run against a local dist server with PLAYWRIGHT_MODULE/CHROMIUM_PATH overrides as needed. Signed Android compilation and APK parity pass. Physical keyboard testing is still pending; browser resize checks cannot certify an OEM keyboard implementation.

# Previous design notes

# Keyboard layout — 1.23.3-qol2

Editing dialogs stay horizontally centered while the software keyboard is open, preserving native cutout padding, side margins and rounded corners. A dialog keeps its original vertical position when it fits; otherwise it moves up just enough to stay inside the usable area with a 12px margin. Notes leave room below the editor for a separate full-width toolbar positioned at the keyboard boundary. Closing the keyboard restores normal centered dialogs. Hardware-keyboard use is not treated as an on-screen keyboard; the note editor's Formatting button can expose its toolbar manually.

Other editors retain scrollable content and have their height constrained to the visible area. Focused fields are brought into that area; page-bottom padding permits scrolling further. Oversized textareas are temporarily constrained and restore their height when the keyboard closes.

Android 11+ reports keyboard visibility and available height through window insets. IME padding has been removed from WebView to avoid applying it twice alongside resizing. The web layer combines native geometry with VisualViewport bounds; browsers and older Android versions use a focused-field/viewport-resize fallback. Browser fallback uses a size threshold to avoid treating browser chrome changes as a keyboard. Floating keyboards that do not resize or report obscured space may require manual scrolling.

Notes keep their normal color swatches/custom color input but opt out of the generic color-library decoration, removing its redundant original-color control. Other appearance/color controls are unaffected.

Verification: 368 existing automated tests, JavaScript syntax checks, signed Android compilation, and APK asset parity. Headless browser checks simulate native keyboard geometry on a 390×844 viewport: centered positioning with margins for notes and mission creator, toolbar outside the form and editor bounds, exact keyboard boundary placement, checklist editing, no note color-library decoration, scrollable creator panels and centered layout restoration. These are simulations; physical Android/GrapheneOS keyboard testing is still pending.
