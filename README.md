# Simple Foods Rebalanced

A simple Minecraft mod to add a little bit of difficulty, by hitting players where they least expect it: *food*.

This is a port of the original (Minecraft 1.11-era) mod to **Minecraft 1.21.1 on NeoForge**. The original design ticked every food item every tick, which was a major source of lag. The port instead stamps each food with the game time it was created and works out its condition on demand, so idle food costs nothing.

## What Does It Do?

Food spoils over time. Each spoilable food — vanilla foods included, tagged in place rather than replaced — gets stamped with its creation time when it drops, is crafted, or is otherwise picked up. From that stamp it ages through three conditions:

- **Fresh** — full quality.
- **Stale** — past half its shelf life. Eating it is a gamble.
- **Moldy** — past its shelf life. Eating it applies Hunger and Nausea, and can poison you.

Once a spoilable food starts aging it no longer stacks (configurable), just like the original: every piece ages on its own. Most raw meats last about one in-game day; bread, apples and similar staples last about a week. See `SpoilageData` for the full table.

Eating effects (configurable):

- Fresh, properly cooked food grants a small Regeneration bonus.
- Raw meat is risky even when fresh.
- Stale food can sicken you; moldy food always does.

### Preservation

Salt is the way out. **Salt ore** generates underground and drops salt directly when mined. Surround a cooked meat or fish with salt to make its **salted** variant. Salted foods never spoil.

### Refrigeration (optional compat)

If [Cooking for Blockheads](https://mods.twelveiterations.com/mc/cookingforblockheads) is installed, food stored in its fridge does not age at all — its remaining shelf life is exactly where it was when you take it back out. This is a soft compat: the mod is never required, and nothing changes when it's absent. It can be turned off with `fridgePausesSpoilage`. The mod also restores the original's extra foods — andr meat (from endermen), calamari (from squid), horse beef, long pork, sushi, stews, and more — as mob drops and recipes rather than replacements for vanilla drops.

## Configuration

`config/simplefoods-common.toml`:

| Option | Default | Effect |
|---|---|---|
| `foodSpoils` | `true` | Master switch for spoilage. |
| `spoilTimeMultiplier` | `1.0` | Multiplies every shelf life (0.05–20). |
| `limitFoodStackToOne` | `true` | Aging food doesn't stack. |
| `spoilEffects` | `true` | Eating effects for stale/moldy/raw/fresh-cooked food. |
| `fridgePausesSpoilage` | `true` | Cooking for Blockheads fridge pauses aging (soft compat). |

## Building

Requires JDK 21.

```
gradlew.bat build
```

The jar lands in `build/libs/`. Useful dev runs: `gradlew runClient`, `gradlew runServer`, and `gradlew runGameTestServer` (8 gametests covering stamping, aging, preserved food, mob drops, eating effects, and refrigeration — the last exercises a real Cooking for Blockheads fridge when its jar is in `run/mods`).

## Layout

- `src/main/java/com/rohzek/simplefoods/` — the ported mod.
- `tools/generate_resources.py` — generates the item models, recipes, and language entries from central tables so they can't drift apart.
- `legacy/` — the decompiled 1.11 sources, kept for reference only; not part of the build.
