# Survival Optimization (Huziyang 的生存优化)

## English

### What it does

A collection of small survival quality-of-life tweaks. Every feature has its own switch in the config screen.

- **Mob drops at the killer**: loot and experience from blazes, ghasts and phantoms drop at the feet of the player who killed them.
- **Stacking**: bowl food, potions (normal, splash and lingering) and eggs stack up to configurable limits.
- **Chain recipes**: iron and copper chain recipes yield a configurable amount, chainmail armour can be crafted from iron chains, and the old enchanted golden apple recipe is back.
- **Farmland protection**: players and villagers no longer turn farmland into dirt.
- **Player pushing**: optionally stops players from pushing other players.
- **Compostable heads**: heads can be put in a composter and always add a full layer.
- **Breeding cooldown**: configure the cooldown (3 minutes by default, 0-10 minutes) and override it per mob.

### Config

The config lives in `config/survivaloptimization-client.toml`. Open it from the mod list config button, or from the KeenLib config screen where every entry of this mod is listed together.

- Per-mob breeding overrides use entries such as `"minecraft:cow=120"` (seconds, 0 to 600); mobs without an entry use the base cooldown, and 0 removes the cooldown.
- Turning compostable heads on or off takes effect after rejoining the world.
- The config is a client config: single player and LAN worlds use your settings, while a dedicated server uses the default values.

### Compatibility

Runs on both Fabric and NeoForge, on the client and on the server. Installing it on both sides keeps the behaviour consistent between single player and multiplayer.

### Requirements

- KeenLib (required).
- Forge Config API Port (required on Fabric).

### Installation

1. Install KeenLib.
2. On Fabric, install Forge Config API Port.
3. Drop the jar for your loader into `mods/`.
4. Start the game.

### Links

- Source: [https://github.com/Huziyang520/SurvivalOptimization](https://github.com/Huziyang520/SurvivalOptimization)
- Issues: [https://github.com/Huziyang520/SurvivalOptimization/issues](https://github.com/Huziyang520/SurvivalOptimization/issues)
- Backup feedback: [https://issue.mengcai.online/](https://issue.mengcai.online/)

### License

Source code is released under CC0-1.0. All assets in this repository are self-made and covered by the same license.

---

## 中文

### 功能说明

一组小型生存体验优化，每项功能都能在配置界面中单独开关。

- **掉落物落在击杀者脚边**：烈焰人、恶魂、幻翼的掉落物与经验落在击杀它们的玩家脚下。
- **堆叠**：碗装食物、药水（普通、喷溅、滞留）与鸡蛋可堆叠到可配置的上限。
- **链配方**：铁链与铜链配方的产物数量可配置，锁链套装可用铁链合成，旧版附魔金苹果配方回归。
- **耕地保护**：玩家与村民不会把耕地踩回泥土。
- **玩家推动**：可选择禁止玩家推动其他玩家。
- **头颅堆肥**：头颅可以放进堆肥桶，且每次必定增加一层。
- **繁殖冷却**：可配置生物繁殖冷却（默认 3 分钟，范围 0-10 分钟），并支持按生物单独设置。

### 配置

配置位于 `config/survivaloptimization-client.toml`。可以从模组列表的配置按钮进入，也可以在 KeenLib 的配置界面里统一查看本模组的全部条目。

- 按生物单独的繁殖冷却写为 `"minecraft:cow=120"` 这样的条目（单位秒，0 到 600）；没有单独设置的生物使用基准值，设为 0 表示取消冷却。
- 头颅堆肥开关在重新进入世界后生效。
- 本配置为客户端配置：单人与局域网世界使用你的设置，专用服务端使用默认值。

### 兼容性

Fabric 与 NeoForge 双端可用，客户端与服务端均可安装。两端都安装可以让单人与多人环境下的表现保持一致。

### 前置

- KeenLib（必需）。
- Forge Config API Port（Fabric 端必需）。

### 安装

1. 安装 KeenLib。
2. Fabric 端安装 Forge Config API Port。
3. 把对应加载器的 jar 放进 `mods/`。
4. 启动游戏。

### 链接

- 源码：[https://github.com/Huziyang520/SurvivalOptimization](https://github.com/Huziyang520/SurvivalOptimization)
- 问题反馈：[https://github.com/Huziyang520/SurvivalOptimization/issues](https://github.com/Huziyang520/SurvivalOptimization/issues)
- 备用反馈地址：[https://issue.mengcai.online/](https://issue.mengcai.online/)

### 许可证

源码以 CC0-1.0 发布，仓库内全部素材均为自制，同样适用该许可。