# Super Fast Boat

A Fabric mod for Minecraft 26.4 that adds fast boats with an ice-bottomed hull.

## Planned features

- Three hull variants: ice, packed ice, blue ice. The bottom of the boat shows the ice used to craft it.
- Speed comes from vanilla ice physics instead of a fixed multiplier: the hull gives a built-in ice-road speed, and real ice under the boat stacks on top of it.
- Craft in a crafting table with any boat, 5 emeralds and 3 ice of one kind.
- Optional Upgrade Forge recipe when Some Interesting is installed.
- Localised names and textures: `zh_cn`, `zh_tw`, `en_us`, `ja_jp`.
- Config file for the maximum speed and ice-road stacking.

## Status

Repository initialised on branch `26.4`. Gameplay code has not been written yet.

## Build

JDK 25 is required.

```bash
./gradlew compileJava
```

On Windows:

```bat
gradlew.bat compileJava
```

## License

Apache License 2.0. See [LICENSE](LICENSE).
