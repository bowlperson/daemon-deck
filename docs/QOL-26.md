# QOL V2 — phone 1.26.0 / watch 0.4.0

Field Patch retains its cost (12 BODY), three swaps, no mana, half-strength Strike-only damage, four-match rules and double-Wildcard ending. Its own healing now grants 20 HP per destroyed circuit, including Machine Gun clears during the sequence, capped only by missing HP. It does not read or change healingUsed. Ordinary Stim/win healing still uses combat recovery; mission healing remains separate. Stim Fatigue labels explain that Field Patch can still heal.

Overclock retains its damage/crit/turn behavior. Every enemy mana channel becomes floor(previous / 4), removing at least 75% with integer rounding and no lasting mana-gain penalty. AI lookahead mirrors both changes.

Enemy Info → Escape encounter asks confirmation. It marks the encounter lost, cancels pending special choices, clears patch/cloak and resets win/Boss streaks using normal failure history. HP, XP, credits and loot do not increase. It is unavailable during replays and waits for ongoing combat presentation/actions to finish. Lost screen identifies Escape separately from a deadline loss. Finding another opponent uses normal reset odds.

Estimated minutes defaults to null/blank for new missions, is optional when editing and accepts positive decimal values. Existing numeric estimates are retained. Detail shows Not set for blanks; watch detail omits a blank estimate. Calendar's separate event duration/time-slot settings remain independent.

User-made reward cards use a compact adaptive grid with no card border. Icon, description, stock/redemption counts, price, redeem, edit and inventory/use remain. Dungeon shop styling is unchanged.

Watch scope (left) and sort (middle) cycle independently. Defaults Today/Due Date. Scope cycles Today/All/Overdue/Repeatable; sort cycles Due Date/Urgency/Most Recent. Notes remains on the right. Phone snapshot v2 carries urgency, creation time and short-repeat classification; old projections are regenerated. Date filtering uses the phone's current effective deadlines and local day. Urgency is descending with earliest due first inside each group; undated missions come last within a group. Sort-specific caches and sequence checks prevent cross-filter stale responses. Existing signed Gadgetbridge bridge accepts the same list operation with the additional sort parameter.

380 tests pass, including healing beyond recovery exhaustion, Machine Gun healing, HP cap, 75% mana drain, confirmed escape/reset/no rewards, blank estimate backup validation, native Java watch scope/order checks and independent watch button cycling. Browser checks cover optional estimate saving, compact borderless shop controls and Escape from Enemy Info. Android and watch bytecode builds, package target/source checks and APK asset parity pass. Physical phone/watch testing is pending.
