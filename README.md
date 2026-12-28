<div align="center">

# 🖥️ FullOverlay

### Edit, move or hide **every** overlay in Minecraft.

Screen effects · Fog · First-person items · Vanilla HUD · Custom HUD modules

<br>

![Minecraft](https://img.shields.io/badge/Minecraft-26.2-62b47a?style=for-the-badge&logo=minecraft&logoColor=white)
![Fabric](https://img.shields.io/badge/Loader-Fabric-dbd0b4?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-e76f00?style=for-the-badge&logo=openjdk&logoColor=white)
![Side](https://img.shields.io/badge/Side-Client-5865f2?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Early%20development-f5a623?style=for-the-badge)

</div>

---

## ✨ What is FullOverlay?

FullOverlay is a **client-side Fabric mod** that puts every on-screen overlay under your control. Hide the fire, lower your shield, strip the lava fog, rearrange the HUD, add FPS / CPS / ping counters, all from one settings screen, with no resource pack edits and no paid client.

> [!NOTE]
> **Work in progress:** This repository currently contains **source code only**: there is no compiled `.jar` release yet. The fire overlay, shield position, some screen effects, part of the fog options and the in-game settings screen are implemented; everything marked 🛠️ is planned, and 🟡 means partly done.

---

## 📋 Features

| | Module | What you can do | Status |
|---|---|---|---|
| 🔥 | **Fire overlay** | Hide it or lower it | ✅ Available |
| 🛡️ | **Shield** | Separate position at rest and while blocking, for each hand, with a live preview (you do not need to hold a shield) | ✅ Available |
| 🌫️ | **Fog** | Push the render-distance fog further away. Lava, water, powder snow, blindness, darkness and Nether fog are still planned | 🟡 Partial |
| 💥 | **Screen effects** | Underwater tint and in-block overlay can be hidden. Powder snow, pumpkin, portal, world border, vignette, damage flash, camera shake, nausea and totem animation are still planned | 🟡 Partial |
| ✋ | **First person** | Empty hand and held item position | 🛠️ Planned |
| ❤️ | **Vanilla HUD** | Toggle or move hotbar, hearts, hunger, armor, XP, crosshair, action bar, titles, chat, boss bar, scoreboard, player list, toasts, potion effects | 🛠️ Planned |
| 📊 | **FPS / CPS / Ping** | Draggable counters | 🛠️ Planned |
| 🪖 | **Armor HUD** | Durability as `remaining/total`, horizontal or vertical, placed wherever you want. Includes elytra | 🛠️ Planned |
| ➕ | **Crosshair** | Size, color, thickness, plus an elytra indicator under it | 🛠️ Planned |
| ⌨️ | **Hotbar keys** | Shows the key bound to each slot. Mouse buttons appear as `M1`, `M2`, `M3`, `M4`, `M5`... | 🛠️ Planned |
| 🎛️ | **Editor** | In-game settings screen with sliders, toggles and a live preview ✅. The drag-and-drop HUD editor is still planned | 🟡 Partial |

---

## 📦 Requirements

| Requirement | Version |
|---|---|
| Minecraft | **26.2** |
| [Fabric Loader](https://fabricmc.net/use/installer/) | 0.20.1 or newer |
| [Fabric API](https://modrinth.com/mod/fabric-api) | Required |
| Java | 25 |

FullOverlay is **client-only**: it does not need to be installed on the server.

---

## 🚀 Installation

> Pre-built `.jar` files are not available yet. To test the current state, follow the [Building from source](#-building-from-source) instructions below.

1. Install **Fabric Loader** for Minecraft 26.2.
2. Drop the compiled `fulloverlay-<version>.jar` and **Fabric API** into your `mods` folder.
3. Launch the game. The config file is created automatically.

---

## ⚙️ Configuration

Press **Right Shift** in game to open the settings screen. It has three tabs (**Fire**, **Shield**, **Effects**), and the game behind it shows your changes live. Changes are saved when you close the screen. You can rebind the key in **Options → Controls → Key Binds → FullOverlay**.

Settings are stored in `.minecraft/config/fulloverlay.json`:

```json
{
  "fireHidden": false,
  "fireOffsetY": 0.3,
  "shieldRestMain": 0.0,
  "shieldRestOff": 0.0,
  "shieldBlockMain": 0.0,
  "shieldBlockOff": 0.0,
  "waterOverlayHidden": false,
  "blockOverlayHidden": false,
  "fogScale": 1.0
}
```

| Option | Description |
|---|---|
| `fireHidden` | `true` hides the on-screen fire completely |
| `fireOffsetY` | How far the fire is lowered. `0` is vanilla; higher pushes it further down |
| `shieldRestMain`, `shieldRestOff` | How far the shield is lowered at rest, in the main hand and the off hand. `0` is vanilla, `1` moves it far down |
| `shieldBlockMain`, `shieldBlockOff` | The same, while blocking |
| `waterOverlayHidden` | `true` hides the blue tint when your eyes are underwater |
| `blockOverlayHidden` | `true` hides the dark texture when your head is inside a block |
| `fogScale` | Multiplies the render-distance fog distance. `1` is vanilla, up to `4` |

> [!TIP]
> To see the fog, lower your render distance to 4-6 chunks and look at the horizon. If you edit the config file by hand, restart the game.

> [!NOTE]
> The fog option hooks into a game method that may change between Minecraft versions. If a future update renames it, the rest of the mod keeps working and only the fog slider stops having an effect.

---|---|
| `fireHidden` | `true` hides the on-screen fire completely |
| `fireOffsetY` | How far the fire is lowered, in blocks. `0` is vanilla; higher pushes it further down |

> [!TIP]
> Press `K` in game to change these settings (rebindable in Controls). If you edit the file by hand, restart the game.

---

## 🗺️ Roadmap

- [x] **Phase 1**: project setup and fire overlay
- [x] **Phase 2**: in-game settings screen with sliders
- [x] **Phase 3**: shield position (rest / blocking, per hand)
- [x] **Phase 4**: fog and the rest of the screen effects
- [ ] **Phase 5**: HUD modules (FPS, CPS, ping, armor, hotbar keys) and the drag-and-drop editor

---

## 🔨 Building from source

```bash
git clone https://github.com/adryxv/fulloverlay.git
cd fulloverlay
./gradlew build
```

The jar is written to `build/libs/` (use the one that does not end in `-sources`). To try it in a development client:

```bash
./gradlew runClient
```

---

## 🌐 Multiplayer

FullOverlay only changes what is drawn on **your** screen and sends nothing to the server. Even so, some servers have their own rules about client mods, so check them before using it.

---

## 🤝 Contributing

Bug reports and suggestions are welcome. Open an issue and include your **Minecraft version**, the **mod version** and, if the game crashes, `logs/latest.log`.

---

## 📄 License

Released under the license in the [LICENSE](LICENSE) file.

<div align="center">

Made by **adryxv**

</div>