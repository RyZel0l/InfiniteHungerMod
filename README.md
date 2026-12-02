# Fabric 1.21.1 InfiniteHunger Template

A small, ready-to-edit Fabric mod starter using Java 21, Fabric Loader, Fabric API, and Mojang mappings.

## Included examples

- Custom item and custom coal (registered as furnace fuel)
- Sword, spear-style weapon, shovel, and bow
- Placeable custom block with a block item and drop loot table
- Custom speed potion, brewing recipe, and crafting recipe
- Shaped/shapeless recipes for all example items and block, plus an iron smelting recipe
- A custom **InfiniteHunger** creative tab and entries in the appropriate vanilla tabs
- Separate common and client entrypoints, ready for client-only setup such as renderers and keybindings

## Open and run

1. Install a JDK 21 and IntelliJ IDEA or another Gradle Java IDE.
2. Open this folder as a Gradle project and allow Gradle to sync.
3. Run the `runClient` Gradle task to launch a development client.
4. Build a mod jar with `gradlew build`; find it under `build/libs`.

## Make it yours

Change `MOD_ID` in `InfiniteHungerMod.java`, then update the matching namespace in `fabric.mod.json` and the `assets/infinitehunger` and `data/infinitehunger` folders. Rename the Java package if desired. Keep registry IDs lowercase with underscores. Replace the example textures/models with your own art. Search the source/resources for `infinitehunger` to find the namespace references.

Common initialization lives in `InfiniteHungerMod.java`; client-only initialization lives in `InfiniteHungerModClient.java` and is registered under the `client` entrypoint in `fabric.mod.json`. Put client-only setup such as renderers and keybindings in the client initializer.

The spear is a sword-style starter example; custom throwing/spear behavior needs its own item logic. The potion is a custom registered potion and its brewing recipe uses the custom item as the ingredient.

## License

CC0. Use and modify this template freely.
