# Super Fast Boat · 超级快船

[简体中文](#简体中文) | [English](#english)

---

## 简体中文

一个面向 Minecraft 26.4 的 Fabric 模组：加入船底带有冰层的快速船。

### 特性

- **30 种快船**：10 种原版木材 × 3 种船底材质（冰、浮冰、蓝冰）。船底贴图会显示合成时用的冰。
- **速度来自原版冰面物理**，而不是固定倍率：船体自带一个冰面滑行速度，真实冰面从下方经过时还会在它之上叠加。
- **工作台合成**：对应树种的船 + 4 颗绿宝石 + 3 个同种冰。

  | 绿宝石 |  | 绿宝石 |
  |---|---|---|
  | 绿宝石 | 船 | 绿宝石 |
  | 冰 | 冰 | 冰 |

- **可选升锻台配方**：安装 [Some Interesting](https://github.com/Ci-Charaaaa/some-interesting) 后，升锻台可以直接把对应木船 + 3 个同种冰升级为快船（不需要绿宝石）。
- **多语言**：`zh_cn`、`zh_tw`、`en_us`、`ja_jp`。
- **配置文件** `config/super-fast-boat.json`：可调最高速度与冰面叠加系数。

### 依赖

- Minecraft 26.4
- Fabric Loader 0.20.1+
- Fabric API 0.169.3+26.4
- Java 25

### 安装

1. 为 Minecraft 26.4 安装 Fabric Loader 与 Fabric API。
2. 到 [Releases](https://github.com/Ci-Charaaaa/super-fast-boat/releases) 下载最新的 jar（文件名 `super-fast-boat-26.4-<版本号>.jar`），放进 `mods/` 文件夹。
3. 可选：安装 Some Interesting 以解锁升锻台配方。

### 构建

需要 JDK 25。

```bash
./gradlew build
```

产物在 `build/libs/`（同时会生成 sources jar，使用不带 `-sources` 的那个）。

兼容层（升锻台配方）使用 `compileOnly` 依赖同级目录 `../some-interesting-26.1.1/build/libs/` 下的 Some Interesting jar；CI 的下载方式见 `.github/workflows/build.yml`。

### Release 命名规则

tag 与 Release 命名与 Some Interesting 保持一致：

- Tag：`beta-<模组版本>-<Minecraft 版本>`，例如 `beta-1.0.0-26.4`
- Release 标题：`v<模组版本>-beta <Minecraft 版本>`，例如 `v1.0.0-beta 26.4`
- 资产：`super-fast-boat-<Minecraft 版本>-<模组版本>.jar`

推送此类 tag 会触发 `.github/workflows/release.yml`，自动构建并发布 GitHub Release。

### 许可

MITNC-1.0（MIT + NO CLAUDE，基于 MIT 的宽松许可，但明确排除 Anthropic, PBC 及其关联方），详见 [LICENSE](LICENSE)。

---

## English

A Fabric mod for Minecraft 26.4 that adds fast boats with an ice-bottomed hull.

### Features

- **30 boat variants**: 10 vanilla wood types × 3 hull materials (ice, packed ice, blue ice). The bottom of the boat shows the ice used to craft it.
- **Speed comes from vanilla ice physics** instead of a fixed multiplier: the hull gives a built-in ice-road speed, and real ice under the boat stacks on top of it.
- **Craft in a crafting table**: a matching boat, 4 emeralds and 3 ice of one kind.

  | Emerald |  | Emerald |
  |---|---|---|
  | Emerald | Boat | Emerald |
  | Ice | Ice | Ice |

- **Optional Upgrade Forge recipe**: with [Some Interesting](https://github.com/Ci-Charaaaa/some-interesting) installed, the Upgrade Forge upgrades a matching boat + 3 ice of one kind into the fast boat (no emeralds needed).
- **Localisation**: `zh_cn`, `zh_tw`, `en_us`, `ja_jp`.
- **Config file** `config/super-fast-boat.json`: maximum speed and ice-road stacking.

### Requirements

- Minecraft 26.4
- Fabric Loader 0.20.1+
- Fabric API 0.169.3+26.4
- Java 25

### Installation

1. Install Fabric Loader and Fabric API for Minecraft 26.4.
2. Download the latest jar from [Releases](https://github.com/Ci-Charaaaa/super-fast-boat/releases) (file name `super-fast-boat-26.4-<version>.jar`) and put it in your `mods/` folder.
3. Optional: install Some Interesting to unlock the Upgrade Forge recipe.

### Build

JDK 25 is required.

```bash
./gradlew build
```

The built jar is written to `build/libs/` (sources jar included; use the one without `-sources`).

The Upgrade Forge compatibility layer is compiled with `compileOnly` against the Some Interesting jar in the sibling directory `../some-interesting-26.1.1/build/libs/` (see `.github/workflows/build.yml` for how CI downloads it from the Some Interesting release).

### Release naming

Tags and releases follow the Some Interesting convention:

- Tag: `beta-<mod version>-<minecraft version>`, e.g. `beta-1.0.0-26.4`
- Release title: `v<mod version>-beta <minecraft version>`, e.g. `v1.0.0-beta 26.4`
- Asset: `super-fast-boat-<minecraft version>-<mod version>.jar`

Pushing such a tag runs `.github/workflows/release.yml`, builds the jar and publishes the GitHub Release.

### License

MITNC-1.0 (MIT + NO CLAUDE), an MIT-style source-available license that excludes Anthropic, PBC and its affiliates. See [LICENSE](LICENSE).
