# Circle of Craft — Model & Animation Integration Status

> **Last updated:** 2026-12-24
> **Target branches:** `mc/1.20.1` (Forge) & `mc/1.21.1` (NeoForge)
> Keep this file updated whenever a new model/animation pack is exported or merged into the mod.

---

## 1. Ready to Integrate (Exported Assets Not Yet In-Game)

### Mufasa (`mufasa/`) — **Highest Readiness (Model + 26 Animations)**
- **Source:** `mufasa/generations/002_muzzle/` + `mufasa/animations/collection/Mufasa-Animation-Kit.zip`
- **Assets:** Full model + 26 clips (`idle`, `walk`, `run`, `swipe_right`, `swipe_left`, `roar`, `bite`, `hurt`, `death`, `sit`, `lie_down`, `lie`, `sleep`, `look_around`, `mane_shake`, `nuzzle`, `intimidate`, `jump`, `fall`, `land`, `swim`, `stand_to_sit`, `sit_to_stand`, `doze`, `wake`, `rise`)
- **What's left:**
  - [ ] Decide entity role & spawning (spawn-egg only at first vs. quest/spirit/NPC)
  - [ ] Register `MufasaEntity` + `EntityTypes.MUFASA` + spawn egg + loot table + lang + `ItemInfo`
  - [ ] Wire all 26 animations into model/renderer & entity state machine
  - [ ] Capture in-game demo (screenshots + video)
  - [ ] Open & merge paired PRs (`mc/1.20.1` & `mc/1.21.1`)

### Timon (`timon/`) — **Drop-In Model Upgrade**
- **Source:** `timon/generations/001/Timon-CircleOfCraft-1.21.1.zip`
- **Assets:** New Java model + texture (procedural walk/head-look only; no keyframed animations yet)
- **Current in-game:** Legacy `TimonModel.java`
- **What's left:**
  - [ ] Replace legacy `TimonModel` / texture on `mc/1.20.1` & `mc/1.21.1`
  - [ ] Verify scale, hitbox, and merchant interaction in-game
  - [ ] *(Optional / Future)* Author keyframed animations (idle, walk, talk/trade, dig/forage)
  - [ ] Capture in-game before/after demo & merge paired PRs

### Pumbaa (`pumbaa/`) — **Drop-In Model Upgrade**
- **Source:** `pumbaa/generations/002_minecraft/Pumbaa-CircleOfCraft-1.21.1.zip`
- **Assets:** New Java model + texture (procedural walk/head-look only; no keyframed animations yet)
- **Current in-game:** Legacy `PumbaaModel.java`
- **What's left:**
  - [ ] Replace legacy `PumbaaModel` / texture on `mc/1.20.1` & `mc/1.21.1`
  - [ ] Verify scale, hitbox, and flatulence/bomb visuals in-game
  - [ ] *(Optional / Future)* Author keyframed animations (idle, walk, charge/run, sneeze/bomb)
  - [ ] Capture in-game before/after demo & merge paired PRs

### Nala — Adult & Cub (`nala-adult/`, `nala-cub/`) — **New Character (Models Ready, Animations Needed)**
- **Source (Adult):** `nala-adult/generations/001_blockout/Nala-001.zip` (`nala.geo.json`, `nala.png`, empty `nala.animation.json`)
- **Source (Cub):** `nala-cub/generations/001/Young_Nala_Circle_of_Craft.zip` (`nala_cub.geo.json`, `nala_cub.png`; compatible with Simba Cub rig via `Preview_Nala_Over_Simba_Cub.zip`)
- **What's left:**
  - [ ] Decide whether Nala is a single ageable/companion NPC (like `SimbaEntity` with cub + adult forms) or separate entities, and whether spawn-egg-only initially
  - [ ] Wire cub Nala to share `simba_cub.animation.json` (or author custom cub clips)
  - [ ] Author adult Nala GeckoLib animations (or start with shared lioness/idle/walk/run/attack clips)
  - [ ] Register entity, renderer, spawn egg, lang, loot table, and `ItemInfo`
  - [ ] Capture in-game demo & merge paired PRs (`mc/1.20.1` & `mc/1.21.1`)

---

## 2. In-Game With Open Follow-Ups

| Character | Current Status | Remaining Work | Tracker |
|---|---|---|---|
| **Shenzi, Banzai, Ed** | Models, textures, entities, hitboxes (`1.0 × 1.25`), loot tables, and spawn eggs merged on `mc/1.20.1` (#184) & `mc/1.21.1` (#185) | Natural/quest spawning, custom stats/AI/dialogue, keyframed animations (currently procedural walk/look), and optional unique trophy heads | [#183](https://github.com/ron1196/circle-of-craft/issues/183) |

---

## 3. Not Yet Exported (Reference Images Only)

| Character | Folder | Status |
|---|---|---|
| **Kiara** | `kiara/` | References only — needs model generation & animations |
| **Kovu** | `kovu/` | References only — needs model generation & animations |

---

## 4. Completed & Merged (In-Game on Both `mc/1.20.1` & `mc/1.21.1`)

| Character / Asset | Folder | Model | Animations | Merged PRs |
|---|---|---|---|---|
| **Generic Hyenas (12 coats/faces)** | `generic-hyena/` | Java (`GenericHyenaModel`) | 6 clips (`idle`, `walk`, `run`, `attack`, `laugh`, `growl`) | #184, #185 |
| **Skeletal Hyenas (4 variants)** | `skeletal-hyena/` | Java (`SkeletalHyenaLayer`) | Shared 6 clips (`ivory`, `ochre`, `frost`, `cinder`) | #184, #185 |
| **Hyena Heads & Skulls (block + entity)** | `hyena-heads/` | Java (`HyenaHeadParts`, `SkeletalHyenaHeadModel`) | Redstone jaw chomp + hop/bite entity | #184, #185 |
| **Shenzi, Banzai, Ed** | `shenzi/`, `banzai/`, `ed/` | Java (`ShenziModel`, `BanzaiModel`, `EdModel`) | Procedural walk/look (keyframed tracked in #183) | #184, #185 |
| **Zira** | `zira/` | Java (`ZiraModel`) | 10-clip animation set | #181, #182 |
| **Zazu** | `zazu/` | Java (`ZazuModel`) | Animated + autonomous short flights & sound cues | #175, #176 |
| **Termite Queen** | `termite-queen/` | GeckoLib (`termite_queen.geo.json`) | Full approved animation set + head tracking + audio | #177 |
| **Simba (Adult & Cub)** | `simba-adult-pridelands/`, `simba-cub/` | GeckoLib (`simba_adult.geo.json`, `simba_cub.geo.json`) | Full animation sets | #173, #174 |
| **Rafiki** | `rafiki/` | GeckoLib (`rafiki.geo.json`) | Full animation set | #173, #174 |
| **Scar** | `scar/` | GeckoLib (`scar.geo.json`) | Full animation set | #173, #174 |
