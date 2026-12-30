# Cooldown Bar Timing extension

A Geyser extension that moves Geyser's attack cooldown bar closer to Java's timing for Bedrock players. It has the same cooldown bar as [Java-Like Animations](https://github.com/yaayaas9/Java-Like-Animations), without the animations, so there is no pack to install. Based on [GeyserIntegratedPack](https://github.com/GeyserMC/GeyserIntegratedPack) by GeyserMC.

**The extension is not tested in a game yet.**

## Install

1. Needs Geyser 2.13.0 or newer with its integrated pack turned on, which it is unless you changed it.
2. Put the jar into the `extensions` folder inside Geyser's own folder, for example `config/Geyser-Fabric/extensions`.
3. Restart the server.

If you already use the pack, you can remove it from the `packs` folder.

## Build

Needs Java 25. Put a Geyser-Fabric jar into `libs`, then run `./gradlew build`. The extension ends up in `build/libs`.

## License

[GPL 3.0](LICENSE) for this extension, its pack and its changes. GeyserIntegratedPack is under the MIT license, whose notice is kept in [LICENSE-GEYSER](LICENSE-GEYSER).

"Minecraft" is a trademark of Mojang Synergies AB. This is not an official Minecraft or GeyserMC product.
