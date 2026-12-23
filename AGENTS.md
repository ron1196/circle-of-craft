# Circle of Craft — Agent Instructions (Forge 1.20.1)

This is the single source of truth for all AI agents working on this repository (`CLAUDE.md` and `GEMINI.md` defer exclusively to this file).

## Quick Reference

- **Mod ID:** `circleofcraft`
- **Package:** `io.github.ron1196.circleofcraft`
- **Minecraft:** 1.20.1 | **Forge:** 47.4.18 | **Java:** 17
- **Mappings:** Official (Mojang)
- **Supported Branches:** `mc/1.20.1` (Forge) and `mc/1.21.1` (NeoForge)

## Workflow Rules

### In-game demos

For every feature, capture in-game screenshots or a short video showing the feature working in Minecraft. Include the demo in the pull request or final handoff. Use video when motion, timing, or sound is needed to show the feature.

### Pull requests across Minecraft versions

When preparing a change to hand off as a pull request, port it to both supported Minecraft branches, `mc/1.20.1` and `mc/1.21.1`. The `mc/26.1` branch is out of scope until the user asks to resume ports for it.

Open a separate pull request against each version branch and preserve any original contributor credit on each port. Link the version-specific pull requests together and report them together. If a version is blocked, identify the branch and the concrete blocker in the handoff. Follow a narrower version scope when the user explicitly requests one.

### Pull request #110 integration

Track every change from #110 until it is integrated or the user approves dropping it. Ask the user before dropping any item. Keep blocked items on the tracker with their source and the decision they need.

## Build & Run

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
./gradlew build          # Build the mod JAR
./gradlew compileJava    # Compile only (fast check)
./gradlew runClient      # Launch Minecraft with the mod
./gradlew runServer      # Launch dedicated server
./gradlew runData        # Run data generators
./gradlew compileJava --offline  # Compile with cached deps (no network)
```

## Offline Local Demo (When Mojang Maven Is Blocked)

If `piston-meta.mojang.com` / `libraries.minecraft.net` return `403 Forbidden` (e.g. behind a corporate proxy such as Cato) and `~/.gradle/caches/forge_gradle` lacks cached `net.minecraft:client:1.20.1`, `./gradlew runClient` cannot configure. You can still build a disposable SRG-remapped JAR and launch a live Minecraft 1.20.1 client from the local PrismLauncher installation **without modifying the personal PrismLauncher instance**:

1. **Compile updated Java classes with Java 17** against local mapped dependencies:
   - Main checkout compiled classes: `/Users/ronmizrachi/private-dev/TheLionKing/build/classes/java/main`
   - Mapped Forge 1.20.1 JAR: `/Users/ronmizrachi/private-dev/TheLionKing/.gradle/repositories/ng_dummy_ng/net/neoforged/forge/1.20.1-47.1.106/forge-1.20.1-47.1.106.jar`
   - Mod dependencies from PrismLauncher: `geckolib-forge-1.20.1-4.8.3.jar` and `Jade-1.20.1-Forge-11.13.2.jar`
   - Runtime libraries from `~/Library/Application Support/PrismLauncher/libraries/` (`brigadier`, `datafixerupper`, `logging`, `guava`, `gson`, `joml`, `fastutil`, `slf4j`, `authlib`, `netty`, `net/minecraftforge`, `modlauncher`, `log4j`).
2. **Remap compiled `.class` files from Mojang Official → SRG** using PrismLauncher's `ForgeAutoRenamingTool`:
   ```bash
   java -jar "$PRISM/libraries/net/minecraftforge/ForgeAutoRenamingTool/0.1.22/ForgeAutoRenamingTool-0.1.22-all.jar" \
     --input patch_mcp.jar \
     --output patch_srg.jar \
     --map /Users/ronmizrachi/private-dev/TheLionKing/build/createMcpToSrg/output.tsrg \
     --lib "$MAPPED_FORGE_JAR" --lib base_mcp.jar --lib "$GECKOLIB_JAR" --lib "$JADE_JAR"
   ```
   Verify with `javap -p` that Minecraft overrides were remapped to SRG (e.g. `aiStep` → `m_8107_`, `hurt` → `m_6469_`, `die` → `m_6667_`).
3. **Assemble a disposable demo JAR** in a temporary directory (`<scratch>/gameDir/mods/circleofcraft-demo-mc1.20.1.jar`):
   - Start from an already SRG-remapped base JAR (e.g. `circleofcraft-0.0.4-mc1.20.1.jar` from PrismLauncher — **not** an un-reobfuscated `build/libs/*-dev.jar`).
   - Overlay the SRG-remapped `.class` files and all updated `src/main/resources/assets/...` files.
   - Copy `geckolib-forge-1.20.1-4.8.3.jar` and `Jade-1.20.1-Forge-11.13.2.jar` into `<scratch>/gameDir/mods/`.
4. **Prepare a disposable `gameDir`** (copy an existing save to `<scratch>/gameDir/saves/DemoWorld`, delete `session.lock`, and write `options.txt` with `showSubtitles:true`, `pauseOnLostFocus:false`, `overrideWidth:1280`, `overrideHeight:720`).
5. **Launch Forge 47.4.10 directly** via `cpw.mods.bootstraplauncher.BootstrapLauncher`:
   - Build classpath + extracted `natives-macos-arm64` `.dylib`s from PrismLauncher's `meta/org.lwjgl3/3.3.1.json`, `meta/net.minecraftforge/47.4.10.json`, and `meta/net.minecraft/1.20.1.json`.
   - Pass `-XstartOnFirstThread`, `-Djava.library.path=<nativesDir>`, `-DlibraryDirectory=$PRISM/libraries`, the module path (`bootstraplauncher`, `securejarhandler`, `asm-*` 9.8, `JarJarFileSystems`), and game args including `--gameDir <scratch>/gameDir --assetsDir "$PRISM/assets" --assetIndex 5 --quickPlaySingleplayer DemoWorld --launchTarget forgeclient --fml.forgeVersion 47.4.10 --fml.mcVersion 1.20.1 --fml.forgeGroup net.minecraftforge --fml.mcpVersion 20230612.114412`.
   - For automated captures, use a temporary client/server event subscriber (bundled **only** into the disposable demo JAR, never committed) calling `Screenshot.takeScreenshot(mc.getMainRenderTarget())` on the player's active `player.serverLevel()` (not hardcoded `overworld()`, since saves may spawn in Pride Lands / Outlands).
6. **Offline Spotless formatting:** If `./gradlew spotlessApply` fails because ForgeGradle cannot configure, create a tiny standalone Gradle project in scratch with only `id 'com.diffplug.spotless' version '6.25.0'` and `palantirJavaFormat('2.39.0')` + `importOrder()` + `removeUnusedImports()`, copy modified `.java` files into it, run `spotlessApply --offline`, and copy them back.

## Formatting

Java is auto-formatted by Spotless (Palantir `2.39.0`). Run `./gradlew spotlessApply` after Java edits.

## Code Conventions

### Data Files Per Block
Each block needs: blockstate JSON, block model JSON, item model JSON, loot table JSON, lang entry. Recipes go in `data/circleofcraft/recipes/`.

### Nullability Annotations
**Always add `@NotNull` to every parameter and return type of an `@Override` method** unless the value can genuinely be null (use `@Nullable` then). Use `org.jetbrains.annotations.NotNull` / `org.jetbrains.annotations.Nullable` exclusively.

### Method Signature Formatting
When a method signature is too long for one line, put each parameter on its own line with 8-space indent, closing `) {` on its own line.

### WorldData Access
**Always call `WorldData.get(anyServerLevel)`** — the method internally routes to the overworld's data storage. Never bypass this by accessing `level.getDataStorage()` directly. Quest state and world flags must be shared across all dimensions.

### Quest State
**Never store boolean flags for quest state that can be derived from the quest stage.** Use `QuestlineManager.getStage()` as the single source of truth. Use `EnumSet` for stage range checks — never compare `ordinal()`.

**Quest action helpers** (`quest/actions/`): Each questline has one helper class with an idempotent `ensureWorldState(level, stage)` method — a switch that maps stage → world state (entity spawn/despawn, block mutation). Each sub-method checks before acting (idempotent). This is the **single source of truth** for stage → world state.

Called from three places (zero duplication):
1. **`customTransition`** — calls `ensureWorldState()` + adds presentation (particles, sounds, chat). Immediate.
2. **`/coc quest set` command** — calls `ensureWorldState()` directly. Instant.
3. **Entity tick fallback** — calls `ensureWorldState()` every ~100 ticks. Handles chunk reload edge cases only.

Use `/quest-skip-check` to verify all stages follow this pattern.

### Adding Quest Stages
When inserting new stages into `OutlandsQuestline.Stage`, check if `TREE_OCCUPATION_STAGES` in `OutlandsQuestActions.java` needs updating. Missing a stage causes Rafiki to spawn prematurely or Zira's tree corruption to toggle incorrectly.

### NPC Chat
Use `ChatHelper.sendNpcMessage(player, name, message)` for all NPC dialogue — never inline `§e<Name> §f` formatting. For broadcasts use `ChatHelper.broadcastNpcMessage(level, name, message)`. Direction utilities are in `DirectionHelper`.

### Testing Commands
Use `/coc quest` for quest testing:
- `/coc quest info <questId>` — show current stageKey
- `/coc quest advance <questId>` — skip to next stageKey (bypasses triggers/items)
- `/coc quest set <questId> <stageKey>` — jump to specific stageKey
- `/coc quest reset <questId>` — reset to first stageKey

Quest IDs: `rafiki`, `outlands`. Stage names match the enum values (e.g., `FIND_RAFIKI`, `COLLECT_BONES`).

### Workaround Policy
**Never use temporary workarounds without tracking them.** Every "for now" substitution must be filed as a GitHub issue.

## Key Files

| File                          | Purpose                                  |
|-------------------------------|------------------------------------------|
| `event/CommonEvents.java`    | Entity attributes + spawn placement rules |
| `event/ModForgeEvents.java` | Forge bus events (combat, NPC interaction, breeding, ticks) |
| `data/WorldData.java`        | World-level saved data (overworld storage), quest-derived state |
| `data/ModCriteriaTriggers.java` | Custom advancement triggers       |

## References

Long-form context lives in `docs/*.md` and is listed below as **summary + "read before X" trigger** — only the linked file is loaded when the trigger fires.

**Bar:** architecturally significant subsystems, frameworks, or cross-cutting flows. Not feature TODOs, per-block scaffolding, or single-content checklists — those live in `docs/` but don't surface here.

- **Automated testing** (JUnit for pure-Java, Mojang Game Tests for in-world behaviour, runners, markers, the `@PrefixGameTestTemplate(false)` / structure NBT / `assertTrue` vs `fail` gotchas): [`docs/AUTOMATED_TESTING.md`](docs/AUTOMATED_TESTING.md). Read before writing or moving a test, or changing CI test jobs.
- **Releases, branches, and tags** (branch-per-MC-version model `mc/<mcver>`, loose SemVer per branch, tag scheme `v<modver>-mc<mcver>`, JAR filename, GitHub/CurseForge/Modrinth publishing flow, cross-branch cherry-picks): [`docs/RELEASES.md`](docs/RELEASES.md). Read before cutting a release, starting a new MC version port, or changing the release workflow.
- **Workaround / TODO backlog**: [GitHub Issues](https://github.com/ron1196/circle-of-craft/issues). Read before adding a "for now" substitution — every workaround must be filed here.
