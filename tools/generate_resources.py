#!/usr/bin/env python3
"""Generates every JSON resource for Simple Foods Rebalanced from the tables
below, and copies the surviving 1.11 textures into the modern layout.

Run:  python tools/generate_resources.py
The Java side (SpoilageData) mirrors the same food tables; keep them in sync.
Generated files are committed, so the build never depends on this script.
"""
import json
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
RES = ROOT / "src" / "main" / "resources"
LEGACY_TEX = ROOT / "legacy" / "src" / "resources" / "assets" / "simplefoods" / "textures"

MISSING = []


def write(path: Path, data) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(data, f, indent=2)
        f.write("\n")


def copy_texture(src: Path, dst: Path) -> None:
    if not src.exists():
        MISSING.append(str(src))
        return
    dst.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(src, dst)


def item_model(texture: str) -> dict:
    return {"parent": "minecraft:item/generated", "textures": {"layer0": texture}}


def spoilable_model(fresh_tex: str, stale_model: str, moldy_model: str) -> dict:
    model = item_model(fresh_tex)
    model["overrides"] = [
        {"predicate": {"simplefoods:spoilage": 0.25}, "model": stale_model},
        {"predicate": {"simplefoods:spoilage": 0.75}, "model": moldy_model},
    ]
    return model


# ---------------------------------------------------------------------------
# Tables (mirror of SpoilageData.java)
# custom spoilable: item id -> old texture base name
CUSTOM_SPOILABLE = {
    "andr_meat": "andrmeat", "cooked_andr_meat": "andrmeatcooked",
    "calamari": "calamari", "cooked_calamari": "calamaricooked",
    "horse_beef": "horsebeef", "cooked_horse_beef": "horsebeefcooked",
    "long_pork": "longpork", "cooked_long_pork": "longporkcooked",
    "steamed_carrot": "carrotcooked", "poached_egg": "eggcooked",
    "grilled_brown_mushroom": "mushroombrowngrilled",
    "grilled_red_mushroom": "mushroomredgrilled",
    "cooked_rice": "ricecooked",
    "sushi": "sushi", "sushi_tropical_fish": "sushiclownfish",
    "sushi_pufferfish": "sushipufferfish", "sushi_salmon": "sushisalmon",
    "beef_stew": "beefstew", "chicken_dumplings": "chickendumplings",
    "pumpkin_puree": "pumpkinpuree",
}

# salted (preserved): item id -> texture in the salted/ folder
CUSTOM_SALTED = {
    "salted_beef": "beefsalted", "salted_pork": "porksalted",
    "salted_mutton": "muttonsalted", "salted_chicken": "chickensalted",
    "salted_cod": "fishsalted", "salted_salmon": "salmonsalted",
    "salted_horse_beef": "horsebeefsalted", "salted_andr_meat": "andrmeat",
    "salted_long_pork": "longporksalted",
}

# vanilla spoilables that have surviving stale/moldy art: item id -> texture base
VANILLA_TEXTURED = {
    "apple": "apple", "beef": "beef", "cooked_beef": "beefcooked",
    "bread": "bread", "chicken": "chicken", "cooked_chicken": "chickencooked",
    "tropical_fish": "clownfish", "cookie": "cookie", "cod": "fish",
    "cooked_cod": "fishcooked", "melon_slice": "melonslice",
    "mutton": "mutton", "cooked_mutton": "muttoncooked",
    "porkchop": "pork", "cooked_porkchop": "porkcooked",
    "baked_potato": "potatocooked", "pumpkin_pie": "pumpkinpie",
    "rabbit": "rabbit", "cooked_rabbit": "rabbitcooked",
    "salmon": "salmon", "cooked_salmon": "salmoncooked",
    "beetroot": "beetroot", "carrot": "carrot", "potato": "potato",
    "beetroot_soup": "beetrootsoup", "mushroom_stew": "mushroomstew",
    "rabbit_stew": "rabbitstew", "chorus_fruit": "chorusfruit",
    "pufferfish": "pufferfish",
}

ITEM_NAMES = {
    "andr_meat": "Raw Andr Meat", "cooked_andr_meat": "Cooked Andr Meat",
    "calamari": "Raw Calamari", "cooked_calamari": "Cooked Calamari",
    "horse_beef": "Raw Horse Beef", "cooked_horse_beef": "Cooked Horse Beef",
    "long_pork": "Raw Long Pork", "cooked_long_pork": "Cooked Long Pork",
    "steamed_carrot": "Steamed Carrot", "poached_egg": "Poached Egg",
    "grilled_brown_mushroom": "Grilled Brown Mushroom",
    "grilled_red_mushroom": "Grilled Red Mushroom",
    "cooked_rice": "Cooked Rice",
    "sushi": "Sushi (Cod)", "sushi_tropical_fish": "Sushi (Tropical Fish)",
    "sushi_pufferfish": "Sushi (Pufferfish)", "sushi_salmon": "Sushi (Salmon)",
    "beef_stew": "Beef Stew", "chicken_dumplings": "Chicken and Dumplings",
    "pumpkin_puree": "Pumpkin Puree",
    "salted_beef": "Salted Steak", "salted_pork": "Salted Porkchop",
    "salted_mutton": "Salted Mutton", "salted_chicken": "Salted Chicken",
    "salted_cod": "Salted Cod", "salted_salmon": "Salted Salmon",
    "salted_horse_beef": "Salted Horse Beef",
    "salted_andr_meat": "Salted Andr Meat", "salted_long_pork": "Salted Long Pork",
    "flour": "Flour", "salt": "Salt", "salt_ore": "Salt Ore",
}

# ---------------------------------------------------------------------------
# Models + textures


def gen_custom_models() -> None:
    models = RES / "assets" / "simplefoods" / "models" / "item"
    tex_out = RES / "assets" / "simplefoods" / "textures" / "item" / "food"
    for state in ("fresh", "stale", "moldy"):
        for base in set(CUSTOM_SPOILABLE.values()) | set(VANILLA_TEXTURED.values()):
            copy_texture(LEGACY_TEX / "items" / "food" / state / f"{base}.png",
                         tex_out / state / f"{base}.png")
    for base in set(CUSTOM_SALTED.values()):
        copy_texture(LEGACY_TEX / "items" / "food" / "salted" / f"{base}.png",
                     tex_out / "salted" / f"{base}.png")
    copy_texture(LEGACY_TEX / "items" / "food" / "flour.png", tex_out / "flour.png")
    copy_texture(LEGACY_TEX / "items" / "food" / "salt.png", tex_out / "salt.png")
    copy_texture(LEGACY_TEX / "blocks" / "saltore.png",
                 RES / "assets" / "simplefoods" / "textures" / "block" / "salt_ore.png")

    for item_id, base in CUSTOM_SPOILABLE.items():
        write(models / f"{item_id}_stale.json",
              item_model(f"simplefoods:item/food/stale/{base}"))
        write(models / f"{item_id}_moldy.json",
              item_model(f"simplefoods:item/food/moldy/{base}"))
        write(models / f"{item_id}.json",
              spoilable_model(f"simplefoods:item/food/fresh/{base}",
                              f"simplefoods:item/{item_id}_stale",
                              f"simplefoods:item/{item_id}_moldy"))
    for item_id, base in CUSTOM_SALTED.items():
        write(models / f"{item_id}.json",
              item_model(f"simplefoods:item/food/salted/{base}"))
    write(models / "flour.json", item_model("simplefoods:item/food/flour"))
    write(models / "salt.json", item_model("simplefoods:item/food/salt"))


def gen_vanilla_models() -> None:
    """Override vanilla item models so tagged vanilla food visibly ages.
    Fresh keeps the vanilla texture; stale/moldy swap to the old art."""
    mc_models = RES / "assets" / "minecraft" / "models" / "item"
    sf_models = RES / "assets" / "simplefoods" / "models" / "item"
    for item_id, base in VANILLA_TEXTURED.items():
        write(sf_models / f"{item_id}_stale.json",
              item_model(f"simplefoods:item/food/stale/{base}"))
        write(sf_models / f"{item_id}_moldy.json",
              item_model(f"simplefoods:item/food/moldy/{base}"))
        write(mc_models / f"{item_id}.json", {
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"minecraft:item/{item_id}"},
            "overrides": [
                {"predicate": {"simplefoods:spoilage": 0.25},
                 "model": f"simplefoods:item/{item_id}_stale"},
                {"predicate": {"simplefoods:spoilage": 0.75},
                 "model": f"simplefoods:item/{item_id}_moldy"},
            ],
        })


def gen_block() -> None:
    write(RES / "assets" / "simplefoods" / "blockstates" / "salt_ore.json",
          {"variants": {"": {"model": "simplefoods:block/salt_ore"}}})
    write(RES / "assets" / "simplefoods" / "models" / "block" / "salt_ore.json",
          {"parent": "minecraft:block/cube_all",
           "textures": {"all": "simplefoods:block/salt_ore"}})
    write(RES / "assets" / "simplefoods" / "models" / "item" / "salt_ore.json",
          {"parent": "simplefoods:block/salt_ore"})
    write(RES / "data" / "simplefoods" / "loot_table" / "blocks" / "salt_ore.json", {
        "type": "minecraft:block",
        "pools": [{
            "rolls": 1.0, "bonus_rolls": 0.0,
            "entries": [{
                "type": "minecraft:alternatives",
                "children": [
                    {"type": "minecraft:item", "name": "simplefoods:salt_ore",
                     "conditions": [{
                         "condition": "minecraft:match_tool",
                         "predicate": {"predicates": {"minecraft:enchantments": [
                             {"enchantment": "minecraft:silk_touch",
                              "levels": {"min": 1}}]}}}]},
                    {"type": "minecraft:item", "name": "simplefoods:salt",
                     "functions": [
                         {"function": "minecraft:set_count",
                          "count": {"type": "minecraft:uniform", "min": 2.0, "max": 5.0}},
                         {"function": "minecraft:apply_bonus",
                          "enchantment": "minecraft:fortune", "formula": "minecraft:ore_drops"},
                         {"function": "minecraft:explosion_decay"}]},
                ],
            }],
        }],
    })


# ---------------------------------------------------------------------------
# Recipes

RECIPES = []  # (name, json, unlock item)


def shaped_salted(result: str, meat: str) -> None:
    RECIPES.append((result, {
        "type": "minecraft:crafting_shaped", "category": "food",
        "pattern": ["SSS", "SMS", "SSS"],
        "key": {"S": {"item": "simplefoods:salt"}, "M": {"item": meat}},
        "result": {"id": f"simplefoods:{result}", "count": 1},
    }, "simplefoods:salt"))


def shapeless(name: str, result: str, ingredients: list, unlock: str,
              result_ns: str = "simplefoods") -> None:
    RECIPES.append((name, {
        "type": "minecraft:crafting_shapeless", "category": "food",
        "ingredients": [{"item": i} for i in ingredients],
        "result": {"id": f"{result_ns}:{result}", "count": 1},
    }, unlock))


def smelting(name: str, ingredient: str, result: str, xp: float = 0.35) -> None:
    for kind, ticks in (("smelting", 200), ("smoking", 100), ("campfire_cooking", 600)):
        RECIPES.append((f"{name}_{kind}" if kind != "smelting" else name, {
            "type": f"minecraft:{kind}", "category": "food",
            "ingredient": {"item": ingredient},
            "result": {"id": f"simplefoods:{result}"},
            "experience": xp, "cookingtime": ticks,
        }, ingredient))


def gen_recipes() -> None:
    smelting("cooked_andr_meat", "simplefoods:andr_meat", "cooked_andr_meat")
    smelting("cooked_calamari", "simplefoods:calamari", "cooked_calamari")
    smelting("cooked_horse_beef", "simplefoods:horse_beef", "cooked_horse_beef")
    smelting("cooked_long_pork", "simplefoods:long_pork", "cooked_long_pork")
    smelting("steamed_carrot", "minecraft:carrot", "steamed_carrot")
    smelting("poached_egg", "minecraft:egg", "poached_egg", 0.15)
    smelting("grilled_brown_mushroom", "minecraft:brown_mushroom", "grilled_brown_mushroom", 0.15)
    smelting("grilled_red_mushroom", "minecraft:red_mushroom", "grilled_red_mushroom", 0.15)

    shaped_salted("salted_beef", "minecraft:cooked_beef")
    shaped_salted("salted_pork", "minecraft:cooked_porkchop")
    shaped_salted("salted_mutton", "minecraft:cooked_mutton")
    shaped_salted("salted_chicken", "minecraft:cooked_chicken")
    shaped_salted("salted_cod", "minecraft:cooked_cod")
    shaped_salted("salted_salmon", "minecraft:cooked_salmon")
    shaped_salted("salted_horse_beef", "simplefoods:cooked_horse_beef")
    shaped_salted("salted_andr_meat", "simplefoods:cooked_andr_meat")
    shaped_salted("salted_long_pork", "simplefoods:cooked_long_pork")

    shapeless("flour", "flour", ["minecraft:wheat"] * 3, "minecraft:wheat")
    shapeless("bread_from_flour", "bread", ["simplefoods:flour"], "simplefoods:flour", "minecraft")
    shapeless("cooked_rice", "cooked_rice", ["minecraft:wheat"] * 2, "minecraft:wheat")
    shapeless("sushi", "sushi", ["simplefoods:cooked_rice", "minecraft:cod"], "simplefoods:cooked_rice")
    shapeless("sushi_tropical_fish", "sushi_tropical_fish",
              ["simplefoods:cooked_rice", "minecraft:tropical_fish"], "simplefoods:cooked_rice")
    shapeless("sushi_pufferfish", "sushi_pufferfish",
              ["simplefoods:cooked_rice", "minecraft:pufferfish"], "simplefoods:cooked_rice")
    shapeless("sushi_salmon", "sushi_salmon",
              ["simplefoods:cooked_rice", "minecraft:salmon"], "simplefoods:cooked_rice")
    shapeless("beef_stew", "beef_stew",
              ["minecraft:bowl", "minecraft:cooked_beef", "minecraft:carrot"], "minecraft:cooked_beef")
    shapeless("chicken_dumplings", "chicken_dumplings",
              ["minecraft:bowl", "minecraft:cooked_chicken", "simplefoods:flour"], "minecraft:cooked_chicken")
    shapeless("pumpkin_puree", "pumpkin_puree",
              ["minecraft:pumpkin", "minecraft:bowl"], "minecraft:pumpkin")

    recipe_dir = RES / "data" / "simplefoods" / "recipe"
    adv_dir = RES / "data" / "simplefoods" / "advancement" / "recipes"
    for name, data, unlock in RECIPES:
        write(recipe_dir / f"{name}.json", data)
        write(adv_dir / f"{name}.json", {
            "parent": "minecraft:recipes/root",
            "rewards": {"recipes": [f"simplefoods:{name}"]},
            "criteria": {"has_item": {
                "trigger": "minecraft:inventory_changed",
                "conditions": {"items": [{"items": unlock}]}}},
            "requirements": [["has_item"]],
            "sends_telemetry_event": False,
        })


# ---------------------------------------------------------------------------
# Loot modifiers, worldgen, lang


def gen_data() -> None:
    write(RES / "data" / "simplefoods" / "loot_modifiers" / "stamp_spoilage.json",
          {"type": "simplefoods:stamp_spoilage", "conditions": []})
    write(RES / "data" / "simplefoods" / "loot_modifiers" / "bonus_drops.json",
          {"type": "simplefoods:bonus_drops", "conditions": []})
    write(RES / "data" / "neoforge" / "loot_modifiers" / "global_loot_modifiers.json",
          {"replace": False,
           "entries": ["simplefoods:stamp_spoilage", "simplefoods:bonus_drops"]})

    write(RES / "data" / "simplefoods" / "worldgen" / "configured_feature" / "salt_ore.json", {
        "type": "minecraft:ore",
        "config": {"size": 6, "discard_chance_on_air_exposure": 0.0, "targets": [
            {"target": {"predicate_type": "minecraft:tag_match",
                        "tag": "minecraft:stone_ore_replaceables"},
             "state": {"Name": "simplefoods:salt_ore"}},
            {"target": {"predicate_type": "minecraft:tag_match",
                        "tag": "minecraft:deepslate_ore_replaceables"},
             "state": {"Name": "simplefoods:salt_ore"}},
        ]},
    })
    write(RES / "data" / "simplefoods" / "worldgen" / "placed_feature" / "salt_ore.json", {
        "feature": "simplefoods:salt_ore",
        "placement": [
            {"type": "minecraft:count", "count": 16},
            {"type": "minecraft:in_square"},
            {"type": "minecraft:height_range",
             "height": {"type": "minecraft:trapezoid",
                        "min_inclusive": {"absolute": -24},
                        "max_inclusive": {"absolute": 80}}},
            {"type": "minecraft:biome"},
        ],
    })
    write(RES / "data" / "simplefoods" / "neoforge" / "biome_modifier" / "add_salt_ore.json", {
        "type": "neoforge:add_features",
        "biomes": "#minecraft:is_overworld",
        "features": "simplefoods:salt_ore",
        "step": "underground_ores",
    })


def gen_lang() -> None:
    lang = {"itemGroup.simplefoods": "Simple Foods Rebalanced",
            "block.simplefoods.salt_ore": "Salt Ore",
            "tooltip.simplefoods.fresh": "Fresh",
            "tooltip.simplefoods.stale": "Stale",
            "tooltip.simplefoods.moldy": "Moldy",
            "tooltip.simplefoods.remaining": "(spoils in %s)",
            "tooltip.simplefoods.preserved": "Preserved - does not spoil",
            "tooltip.simplefoods.detail.safe": "Safe to eat.",
            "tooltip.simplefoods.detail.raw": "Raw food is risky to eat.",
            "tooltip.simplefoods.detail.stale": "Past its best. Eating it may sicken you.",
            "tooltip.simplefoods.detail.moldy": "Moldy. Eating this will sicken you."}
    for item_id, name in ITEM_NAMES.items():
        if item_id == "salt_ore":
            continue
        lang[f"item.simplefoods.{item_id}"] = name
    write(RES / "assets" / "simplefoods" / "lang" / "en_us.json", lang)


def main() -> int:
    gen_custom_models()
    gen_vanilla_models()
    gen_block()
    gen_recipes()
    gen_data()
    gen_lang()
    if MISSING:
        print("MISSING TEXTURES:")
        for m in MISSING:
            print("  " + m)
        return 1
    print("OK: resources generated under", RES)
    return 0


if __name__ == "__main__":
    sys.exit(main())
