# ⚡ Aether Pulse

A high-performance **Minecraft 1.20.4 Fabric mod** built with **Java 17+**, introducing the **Aetherial Core** — a powerful item featuring custom particle rendering, dynamic knockback physics, and teleport mechanics.

## ✨ Features

### 🔮 The Aetherial Core

A single, max-stack-1, fireproof item with two distinct abilities, plus a passive aura effect:

| Action | Ability | Effect |
|---|---|---|
| **Right-click** | 💥 Shockwave | Pushes back all living entities within a 6-block radius, launching them away from you with upward force |
| **Shift + Right-click** | 🌀 Teleport Dash | Instantly teleports you 10 blocks in the direction you're looking |
| **Passive (held)** | ✨ Aura | Emits ambient portal particles while the item is in your hand |

**Shockwave** — knocks back nearby entities with a normalized push vector and a vertical boost, plays an explosion sound, and has a 5-second cooldown.

**Teleport Dash** — moves you along your look vector, plays an Enderman teleport sound, and has a 3-second cooldown.

**Visual effects** — both abilities trigger a burst of electric spark particles in a circle around the player on activation.

## 📋 Requirements

| Requirement | Version |
|---|---|
| Minecraft | 1.20.4 |
| Java | 17+ |
| Mod Loader | [Fabric Loader](https://fabricmc.net/) |
| Fabric API | Required |

## 📥 Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 1.20.4.
2. Download and install [Fabric API](https://modrinth.com/mod/fabric-api).
3. Download the latest `aether-pulse-mod` `.jar` from the [Releases](../../releases) page.
4. Drop the `.jar` file into your `.minecraft/mods` folder.
5. Launch Minecraft using the Fabric profile.

## 🎮 Usage

The **Aetherial Core** is added to the **Tools** tab of the creative inventory. Once you have it:

- **Right-click** to unleash a shockwave and push back nearby enemies.
- **Shift + Right-click** to teleport dash 10 blocks forward.
- Simply hold it to see the passive portal aura.

## 🛠️ Building from Source

This project uses Gradle (via the included wrapper), so no local Gradle install is required.

```bash
git clone https://github.com/SarperTheCreator/aether-pulse-mod.git
cd aether-pulse-mod
./gradlew build      # Linux / macOS
gradlew.bat build    # Windows
```

The compiled mod `.jar` will be located in `build/libs/`.

### Running in a dev environment

```bash
./gradlew runClient
```

## 🗂️ Project Structure

```
aether-pulse-mod/
├── src/
│   └── main/java/com/aetherpulse/
│       ├── AetherPulseMod.java     # Mod initializer, item registration
│       └── AetherCoreItem.java     # Aetherial Core item logic & abilities
├── gradle/wrapper/                 # Gradle wrapper files
├── build.gradle                    # Build configuration
├── settings.gradle                 # Gradle project settings
├── gradle.properties               # Build/version properties
└── LICENSE                         # CC0-1.0 License
```

## 🧩 Technical Notes

- Mod ID: `aetherpulse`
- Registered item ID: `aetherpulse:aether_core`
- Built with the Fabric `ModInitializer` entry point and registered into `ItemGroups.TOOLS`
- Client-side particle effects are gated with `world.isClient` checks to keep server logic separate from rendering

## 🗺️ Roadmap

- [ ] Additional Aetherial-themed items
- [ ] Configurable cooldowns, radius, and dash distance
- [ ] Datapack / config file support
- [ ] Compatibility testing with other popular Fabric mods

## 🤝 Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request.

## 📄 License

This project is licensed under [CC0-1.0](LICENSE) — public domain dedication.
