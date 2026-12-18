# Redirected

![banner](banner.png)

Memory optimization mod that prevents duplication of Enum values.

Every call of an enum's `values()` makes a new copy of the array. The game does that in many places that run all the
time (block updates, pathfinding, rendering, chunk loading). Redirected points those calls at one shared copy per
enum, and replaces a few name lookups that walked `values()` with a map.

## Requirements

| | |
|---|---|
| Minecraft | 26.4.1, 26.1.2, 1.21.1 (Fabric, NeoForge), 1.20.1 (Fabric, Forge) |
| Required | nothing |

Works on the client and on a dedicated server; neither side needs the other to have it.

Minecraft 26 calls `values()` in far fewer places than 1.x did, so the mod has fewer hooks there (about 50, against
80 to 100 on 1.20.1 and 1.21.1).

## Building

`./gradlew dist` builds every target into `dist/`. `python dev/playtest/playtest.py matrix --tier audit` loads every
class the mod changes in the real game, on every target.

## License

[LGPL 3.0](LICENSE.md)
