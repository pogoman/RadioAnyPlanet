# Radio Any Planet

Space travel was invented, and now so are telephones.

Press **H** on the campaign map to open a comms console, pick a planet or station from the map, and browse its comm directory exactly as if you were docked - station commanders, administrators, contacts, officers for hire. Pick up missions and progress quests without flying there.

## Rules

- **Range** - your fleet must be in a star system with a working comm relay, or in hyperspace within 3 light-years of one. Once you are on the network you can hail any planet whose own system also has a working relay, plus everything in the system you are in.
- **No handovers** - nothing can be physically handed over on a remote link. While a channel is open your cargo is out of reach, so deliveries and turn-ins still need docking. Credits, crew and marines are unaffected. Cargo that someone gives *you* is delivered as normal.
- Hidden markets (undiscovered pirate and Pather bases) cannot be hailed.

## Settings

In-game via LunaLib (optional), or `data/config/settings.json` without it: hotkey, relay requirement, hyperspace range, network-wide vs local-only reach, and the handover block.

## Compatibility

Utility mod - stores nothing in the save, so it can be added or removed at any time. Works with modded markets and conversations, since it reuses the game's own comm directory and rules.

## Building

`compile.ps1` (needs a JDK 17; set `JAVA_HOME`).
