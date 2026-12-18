# Create: Smart Bounds (UNOFFICIAL) — Forge 1.20.1

An unofficial Forge port of [Create: Smart Bounds by LiukRast](https://github.com/LIUKRAST/SmartBounds), adapted from the upstream NeoForge project for Minecraft 1.20.1. It keeps the upstream client-side render-bounds and caching behavior for supported Create block entities.

This is an independent community port and is not affiliated with or endorsed by LiukRast or the Create team.

## Compatibility

- Minecraft 1.20.1
- Minecraft Forge 47.x
- Create 6.0.8 for Minecraft 1.20.1
- Client side only; install it in the client mod list.
- Use the main Forge JAR, not the slim development build. The main artifact includes
  [MixinExtras Forge](https://github.com/LlamaLad7/MixinExtras) 0.5.0 via Forge Jar-in-Jar.
  Its MIT license is retained in the nested library. No extra download is required.

## What it changes

The mod tightens render bounds so Create block entities outside the camera view are less likely to be rendered unnecessarily. It also avoids repeatedly rebuilding some bounds when they have not changed.

Supported block entities:

- Mechanical arms
- Belts
- Chain conveyors
- Factory panels and gauges
- Portable Storage Interfaces and deployers
- Rollers
- Frogports
- Weighted ejectors
- Curved tracks
- Schematicannons

Each feature can be disabled separately in `config/smart_bounds-client.toml`. If a supported part disappears while it should be visible, turn off its option and report the issue on the port's project page.

The original upstream README has additional explanations and comparison images: [LIUKRAST/SmartBounds](https://github.com/LIUKRAST/SmartBounds).

## Verification status

The Forge 1.20.1 source compiles and reobfuscates. It has not yet been launched in a Minecraft client, so rendering behavior is not runtime-verified.

## Build from source

Use Java 17 and run `gradlew build`. The build targets Forge 1.20.1 and depends on Create 6.0.8 plus its libraries.

## Credits and license

The port is based on LiukRast's [MIT-licensed Smart Bounds source](https://github.com/LIUKRAST/SmartBounds). The MIT license text and copyright notice are retained in `LICENSE` and `META-INF/LICENSE` in the main JAR.

AI assistance was used in preparing this unofficial Forge port.
