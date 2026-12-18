## 1.1.0-unofficial.4

- Include Minecraft 1.20.1 pack metadata so Forge does not stop at a broken-resources warning screen.
- No render or gameplay behavior changes from .3.

# 1.1.0-unofficial.3

- Bundle MixinExtras Forge 0.5.0 as a required Forge Jar-in-Jar library. Create 6.0.8
  ships 0.4.1, below the version required by the existing Smart Bounds mixin configuration.
- Keep LiukRast's MIT notice and the original MixinExtras license intact.
- Check the reobfuscated release metadata during Gradle verification.
- Use the main JAR, not the slim development artifact. Client visuals remain unverified.
- AI assistance was used to update and verify the packaging.

# 1.1.0-unofficial.2

- Package LiukRast's full MIT copyright and permission notice inside the reobfuscated Forge JAR.
- Verify the notice against the project LICENSE during the Gradle check task.
- No changes to game code, render bounds, or configuration. In-game rendering remains unverified.
- AI assistance was used to update and verify the packaging.

# 1.1.0-unofficial.1

- Ported the upstream Smart Bounds client mod from NeoForge 1.21.1 to Forge 1.20.1.
- Adapted the mod entry point, client configuration, mixin setup, and Forge metadata.
- Retained the upstream render-bound and caching changes for supported Create block entities.
- Targets Create 6.0.8 for Minecraft 1.20.1.
- Compiled and reobfuscated; an in-game client session has not yet been used to verify rendering behavior.
- AI assistance was used in preparing this port.
