# Super Fast Boat

A Fabric mod for Minecraft 26.4 that adds fast boats with an ice-bottomed hull.

## Features

- 30 boat variants: 10 vanilla wood types × 3 hull materials (ice, packed ice, blue ice). The bottom of the boat shows the ice used to craft it.
- Speed comes from vanilla ice physics instead of a fixed multiplier: the hull gives a built-in ice-road speed, and real ice under the boat stacks on top of it.
- Craft in a crafting table with a matching boat, 5 emeralds and 3 ice of one kind.
- Optional Upgrade Forge recipe when [Some Interesting](https://github.com/Ci-Charaaaa/some-interesting) is installed (needs only the 3 ice, no emeralds).
- Localised names and textures: `zh_cn`, `zh_tw`, `en_us`, `ja_jp`.
- Config file `config/super-fast-boat.json` for the maximum speed and ice-road stacking.

## Requirements

- Minecraft 26.4
- Fabric Loader 0.20.1+
- Fabric API 0.169.3+26.4
- Java 25

## Installation

1. Install Fabric Loader and Fabric API for Minecraft 26.4.
2. Download the latest jar from [Releases](https://github.com/Ci-Charaaaa/super-fast-boat/releases) (file name `super-fast-boat-26.4-<version>.jar`) and put it in your `mods/` folder.
3. Optionally install Some Interesting to unlock the Upgrade Forge recipe.

## Build

JDK 25 is required.

```bash
./gradlew build
```

The built jar is written to `build/libs/` (sources jar included; use the one without `-sources`).

The Upgrade Forge compatibility layer is compiled with `compileOnly` against the Some Interesting jar in the sibling directory `../some-interesting-26.1.1/build/libs/` (see `.github/workflows/build.yml` for how CI downloads it from the Some Interesting release).

## Release naming

Tags and releases follow the Some Interesting convention:

- Tag: `beta-<mod version>-<minecraft version>`, e.g. `beta-1.0.0-26.4`
- Release title: `v<mod version>-beta <minecraft version>`, e.g. `v1.0.0-beta 26.4`
- Asset: `super-fast-boat-<minecraft version>-<mod version>.jar`

Pushing such a tag runs `.github/workflows/release.yml`, builds the jar and publishes the GitHub Release.

## License

Apache License 2.0. See [LICENSE](LICENSE).
