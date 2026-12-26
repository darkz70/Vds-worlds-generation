#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Генератор данных мода «8 Worlds» (Minecraft 1.21.1, Fabric).

Пишет в mod/src/main/resources:
  data/eightworlds/dimension/*.json          — 8 измерений
  data/eightworlds/dimension_type/*.json     — их настройки
  data/eightworlds/function/tp/*.mcfunction  — телепорт в мир N
  data/eightworlds/function/home.mcfunction  — возврат в обычный мир
  data/eightworlds/recipe/*.json             — крафты ключей
  data/minecraft/tags/function/load.json     — подсказка при загрузке
  assets/eightworlds/lang/*.json             — переводы
  assets/eightworlds/blockstates|models/...  — блок-портал и модели ключей

Запуск:  python3 tools/generate_data.py
"""

import json
import os
import shutil
import sys

MOD_ID = "eightworlds"
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(ROOT, "mod", "src", "main", "resources")

# --------------------------------------------------------------------------
# Биомы для multi_noise: расставляем по сетке (температура × влажность ×
# континентальность), остальные параметры фиксированы — так покрытие
# пространства полное и биомы ложатся осмысленно.
# --------------------------------------------------------------------------
TEMPS = [-1.0, -0.45, -0.15, 0.2, 0.55, 1.0]
HUMS = [-1.0, -0.35, 0.1, 0.45, 0.9]
CONTS = [-1.2, -0.7, -0.35, -0.19, 0.03, 0.3, 0.6, 1.0]


def multi_noise(fn):
    biomes = []
    for t in TEMPS:
        for h in HUMS:
            for c in CONTS:
                biomes.append({
                    "biome": "minecraft:" + fn(t, h, c),
                    "parameters": {
                        "temperature": t,
                        "humidity": h,
                        "continentalness": c,
                        "erosion": 0.0,
                        "weirdness": 0.0,
                        "depth": 0.0,
                        "offset": 0.0,
                    },
                })
    return {"type": "minecraft:multi_noise", "biomes": biomes}


def lush(t, h, c):
    if c < -0.35:
        if t > 0.2:
            return "warm_ocean"
        if t > -0.45:
            return "lukewarm_ocean"
        return "ocean"
    if c < -0.11:
        return "beach"
    if c < 0.3:
        if t > 0.55:
            return "jungle" if h > 0 else "sparse_jungle"
        if t > 0.2:
            return "bamboo_jungle" if h > 0.45 else "cherry_grove"
        if h > 0.45:
            return "dark_forest"
        if h > 0.1:
            return "flower_forest"
        if h > -0.35:
            return "forest"
        return "birch_forest"
    if t > 0.2:
        return "sunflower_plains" if h > 0 else "savanna_plateau"
    if h > 0.45:
        return "cherry_grove"
    return "meadow"


def caverns(t, h, c):
    if h < -0.45:
        return "deep_dark"
    if h > 0.1:
        return "lush_caves"
    return "dripstone_caves"


def oceans(t, h, c):
    if c < 0.15:
        if t > 0.2:
            return "warm_ocean"
        if t > -0.2:
            return "lukewarm_ocean"
        if t > -0.45:
            return "deep_lukewarm_ocean"
        return "ocean"
    if c < 0.3:
        return "beach"
    if c > 0.9 and h < -0.5:
        return "mushroom_fields"
    if t > 0.2:
        return "jungle" if h > 0 else "sparse_jungle"
    if h > 0.3:
        return "mangrove_swamp"
    return "forest"


def frozen(t, h, c):
    if c < -0.45:
        return "deep_frozen_ocean"
    if c < -0.19:
        return "frozen_ocean"
    if c < 0.03:
        return "snowy_beach"
    if c < 0.3:
        if h > 0.3:
            return "ice_spikes"
        if h > -0.2:
            return "snowy_taiga"
        return "snowy_plains"
    if c > 0.75:
        return "jagged_peaks" if h < 0 else "frozen_peaks"
    if c > 0.5:
        return "snowy_slopes"
    return "grove"


def skyislands(t, h, c):
    if c < -0.19:
        return "the_void"
    if c < 0.03:
        return "stony_shore"
    if c < 0.4:
        return "windswept_hills" if h > 0 else "windswept_gravelly_hills"
    if c < 0.75:
        return "stony_peaks"
    return "jagged_peaks" if h < 0 else "frozen_peaks"


# --------------------------------------------------------------------------
def dim_type(**kw):
    d = {
        "ultrawarm": False,
        "natural": True,
        "coordinate_scale": 1.0,
        "has_skylight": True,
        "has_ceiling": False,
        "ambient_light": 0.0,
        "monster_spawn_light_level": 0,
        "monster_spawn_block_light_limit": 0,
        "piglin_safe": False,
        "bed_works": True,
        "respawn_anchor_works": False,
        "has_raids": True,
        "logical_height": 384,
        "min_y": -64,
        "height": 384,
        "infiniburn": "#minecraft:infiniburn_overworld",
        "effects": "minecraft:overworld",
    }
    d.update(kw)
    return d


WORLDS = [
    {
        "id": "lush",
        "ru": "Пышный лес",
        "en": "Lush Forest",
        "color": "green",
        "hint": "джунгли, сакура и цветочные поля — база сезона",
        "key_material": "minecraft:oak_sapling",
        "dim": {
            "type": f"{MOD_ID}:lush",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:large_biomes",
                "biome_source": multi_noise(lush),
            },
        },
        "dim_type": dim_type(),
        "under": 250,
    },
    {
        "id": "caverns",
        "ru": "Глубинные пещеры",
        "en": "Deep Caverns",
        "color": "light_purple",
        "hint": "гигантские залы, светящийся мох и скалк",
        "key_material": "minecraft:amethyst_shard",
        "dim": {
            "type": f"{MOD_ID}:caverns",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:caves",
                "biome_source": multi_noise(caverns),
            },
        },
        "dim_type": dim_type(
            effects="minecraft:the_nether",
            ambient_light=0.1,
            fixed_time=18000,
            has_ceiling=True,
        ),
        "under": 150,
    },
    {
        "id": "oceans",
        "ru": "Бескрайний океан",
        "en": "Endless Ocean",
        "color": "aqua",
        "hint": "тёплая вода, рифы и острова-джунгли",
        "key_material": "minecraft:prismarine_shard",
        "dim": {
            "type": f"{MOD_ID}:oceans",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:overworld",
                "biome_source": multi_noise(oceans),
            },
        },
        "dim_type": dim_type(),
        "under": 250,
    },
    {
        "id": "ashen",
        "ru": "Пепельные пустоши",
        "en": "Ashen Wastes",
        "color": "red",
        "hint": "адская генерация: лава, кровля, багровые леса",
        "key_material": "minecraft:blaze_powder",
        "dim": {
            "type": f"{MOD_ID}:ashen",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:nether",
                "biome_source": {
                    "type": "minecraft:multi_noise",
                    "preset": "minecraft:nether",
                },
            },
        },
        "dim_type": dim_type(
            ultrawarm=True,
            natural=False,
            has_ceiling=True,
            has_skylight=False,
            effects="minecraft:the_nether",
            ambient_light=0.1,
            fixed_time=18000,
            monster_spawn_light_level=7,
            monster_spawn_block_light_limit=15,
            piglin_safe=True,
            bed_works=False,
            respawn_anchor_works=True,
            has_raids=False,
            logical_height=128,
            min_y=0,
            height=256,
            infiniburn="#minecraft:infiniburn_nether",
        ),
        "under": 120,
    },
    {
        "id": "frozen",
        "ru": "Ледяные пики",
        "en": "Frozen Peaks",
        "color": "blue",
        "hint": "amplified-рельеф: обрывы, ледники, айс-шипы",
        "key_material": "minecraft:blue_ice",
        "dim": {
            "type": f"{MOD_ID}:frozen",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:amplified",
                "biome_source": multi_noise(frozen),
            },
        },
        "dim_type": dim_type(),
        "under": 250,
    },
    {
        "id": "flatlands",
        "ru": "Ровные земли",
        "en": "Flatlands",
        "color": "gold",
        "hint": "плоский мир на y=64 и вечный закат — строй декорации",
        "key_material": "minecraft:sand",
        "dim": {
            "type": f"{MOD_ID}:flatlands",
            "generator": {
                "type": "minecraft:flat",
                "settings": {
                    "layers": [
                        {"block": "minecraft:bedrock", "height": 1},
                        {"block": "minecraft:stone", "height": 56},
                        {"block": "minecraft:dirt", "height": 5},
                        {"block": "minecraft:grass_block", "height": 2},
                    ],
                    "biome": "minecraft:plains",
                    "lakes": True,
                    "features": True,
                    "structure_overrides": [],
                },
            },
        },
        "dim_type": dim_type(fixed_time=12000, min_y=0, height=256, logical_height=256),
        "under": 200,
    },
    {
        "id": "skyislands",
        "ru": "Небесные острова",
        "en": "Sky Islands",
        "color": "white",
        "hint": "парящие острова в пустоте, звёздное небо",
        "key_material": "minecraft:feather",
        "dim": {
            "type": f"{MOD_ID}:skyislands",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:floating_islands",
                "biome_source": multi_noise(skyislands),
            },
        },
        "dim_type": dim_type(
            effects="minecraft:the_end",
            natural=False,
            has_skylight=False,
            ambient_light=0.08,
            fixed_time=18000,
            infiniburn="#minecraft:infiniburn_end",
            logical_height=256,
            min_y=0,
            height=256,
        ),
        "under": 200,
    },
    {
        "id": "endless",
        "ru": "Край",
        "en": "The End",
        "color": "dark_purple",
        "hint": "генерация Энда: эндермены, хорус, города",
        "key_material": "minecraft:ender_pearl",
        "dim": {
            "type": f"{MOD_ID}:endless",
            "generator": {
                "type": "minecraft:noise",
                "settings": "minecraft:end",
                "biome_source": {"type": "minecraft:the_end"},
            },
        },
        "dim_type": dim_type(
            effects="minecraft:the_end",
            natural=False,
            has_skylight=False,
            ambient_light=0.0,
            fixed_time=18000,
            infiniburn="#minecraft:infiniburn_end",
            min_y=0,
            height=256,
            logical_height=256,
        ),
        "under": 200,
    },
]

# --------------------------------------------------------------------------
# Проверки (только на то, что реально может «уронить» загрузку мира)
# --------------------------------------------------------------------------
# (min_y, height) из ванильных worldgen/noise_settings/*.json 1.21.1
NOISE_RANGE = {
    "overworld": (-64, 384),
    "amplified": (-64, 384),
    "large_biomes": (-64, 384),
    "caves": (-64, 192),
    "floating_islands": (0, 256),
    "nether": (0, 128),
    "end": (0, 128),
}


def check():
    errs = []
    for w in WORLDS:
        dt = w["dim_type"]
        gen = w["dim"]["generator"]
        if gen["type"] == "minecraft:noise":
            s = gen["settings"].split(":")[1]
            if s not in NOISE_RANGE:
                errs.append(f'{w["id"]}: неизвестные noise settings {s}')
                continue
            lo, h = NOISE_RANGE[s]
            if dt["min_y"] > lo or dt["min_y"] + dt["height"] < lo + h:
                errs.append(f'{w["id"]}: габариты не вмещают шум {s}')
        if dt["min_y"] % 16 or dt["height"] % 16:
            errs.append(f'{w["id"]}: min_y/height не кратны 16')
        if dt["logical_height"] > dt["height"]:
            errs.append(f'{w["id"]}: logical_height > height')
        if dt["effects"] not in ("minecraft:overworld", "minecraft:the_nether",
                                 "minecraft:the_end"):
            errs.append(f'{w["id"]}: неверный effects')
    return errs


# --------------------------------------------------------------------------
def w(path, data):
    full = os.path.join(RES, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    with open(full, "w", encoding="utf-8") as f:
        if isinstance(data, str):
            f.write(data)
        else:
            json.dump(data, f, ensure_ascii=False, indent=2)
            f.write("\n")


def j(obj):
    return json.dumps(obj, ensure_ascii=False)


def romanish(n):
    return str(n)


def tp_function(w, n):
    dim = MOD_ID + ":" + w["id"]
    head = str(n) + ". " + w["ru"]
    tell = j([
        {"text": head, "color": w["color"], "bold": True},
        {"text": " · " + w["hint"], "color": "gray"},
    ])
    title = j({"text": w["ru"], "color": w["color"]})
    return "\n".join([
        "# 8 Worlds · мир " + str(n) + ": " + w["ru"],
        "execute in " + dim + " run tp @s 0 200 0",
        "execute in " + dim + " run spreadplayers 0 0 8 250 under "
        + str(w["under"]) + " true @s",
        "execute in " + dim + " run effect give @s minecraft:slow_falling 20 0 true",
        "execute in " + dim + " run tellraw @s " + tell,
        "execute in " + dim + " run title @s title " + title,
    ]) + "\n"


def main():
    errs = check()
    if errs:
        print("ОШИБКИ:")
        for e in errs:
            print(" -", e)
        return 1

    # чистим только сгенерированные каталоги
    for sub in ("data/eightworlds", "data/minecraft",
                "assets/eightworlds/lang", "assets/eightworlds/blockstates",
                "assets/eightworlds/models"):
        p = os.path.join(RES, sub)
        if os.path.isdir(p):
            shutil.rmtree(p)

    for i, wd in enumerate(WORLDS, start=1):
        w(f"data/{MOD_ID}/dimension/{wd['id']}.json", wd["dim"])
        w(f"data/{MOD_ID}/dimension_type/{wd['id']}.json", wd["dim_type"])
        w(f"data/{MOD_ID}/function/tp/{i}.mcfunction", tp_function(wd, i))

        # ключ: золотой слиток + материал мира
        w(f"data/{MOD_ID}/recipe/key_{wd['id']}.json", {
            "type": "minecraft:crafting_shapeless",
            "category": "misc",
            "ingredients": [
                {"item": "minecraft:gold_ingot"},
                {"item": wd["key_material"]},
            ],
            "result": {"id": f"{MOD_ID}:key_{wd['id']}", "count": 1},
        })

        # модель блока-портала и модель предмета-ключа
        w(f"assets/{MOD_ID}/models/block/portal_{wd['id']}.json", {
            "parent": "minecraft:block/cube_all",
            "render_type": "minecraft:translucent",
            "textures": {"all": f"{MOD_ID}:block/portal_{wd['id']}"},
        })
        w(f"assets/{MOD_ID}/models/item/key_{wd['id']}.json", {
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"{MOD_ID}:item/key_{wd['id']}"},
        })

    # портал «домой» (обратно в обычный мир)
    w(f"assets/{MOD_ID}/models/block/portal_home.json", {
        "parent": "minecraft:block/cube_all",
        "render_type": "minecraft:translucent",
        "textures": {"all": f"{MOD_ID}:block/portal_home"},
    })
    w(f"assets/{MOD_ID}/models/item/key_home.json", {
        "parent": "minecraft:item/generated",
        "textures": {"layer0": f"{MOD_ID}:item/key_home"},
    })
    w(f"data/{MOD_ID}/recipe/key_home.json", {
        "type": "minecraft:crafting_shapeless",
        "category": "misc",
        "ingredients": [
            {"item": "minecraft:gold_ingot"},
            {"item": "minecraft:compass"},
        ],
        "result": {"id": f"{MOD_ID}:key_home", "count": 1},
    })

    # blockstate портала: 0 — обычный мир, 1..8 — миры
    variants = {"world=0": {"model": f"{MOD_ID}:block/portal_home"}}
    for i, wd in enumerate(WORLDS, start=1):
        variants[f"world={i}"] = {"model": f"{MOD_ID}:block/portal_{wd['id']}"}
    w(f"assets/{MOD_ID}/blockstates/world_portal.json", {"variants": variants})

    # возврат в обычный мир / подсказка при загрузке
    w(f"data/{MOD_ID}/function/home.mcfunction", "\n".join([
        "# 8 Worlds · возврат в обычный мир",
        "execute in minecraft:overworld run tp @s 0 200 0",
        "execute in minecraft:overworld run spreadplayers 0 0 8 1000 under 250 true @s",
        "execute in minecraft:overworld run effect give @s minecraft:slow_falling 20 0 true",
        "tellraw @s " + j([
            {"text": "8 Worlds", "color": "gold", "bold": True},
            {"text": " · ты вернулся в обычный мир", "color": "gray"},
        ]),
    ]) + "\n")

    w(f"data/{MOD_ID}/function/init.mcfunction",
      "tellraw @a " + j([
          {"text": "[8 Worlds] ", "color": "gold", "bold": True},
          {"text": "ключи миров в креативе по названию или крафт: золотой слиток + материал мира. "
                   "ПКМ ключом по блоку — портал, Shift+ПКМ — сразу телепорт. Команда: /worlds",
           "color": "gray"},
      ]) + "\n")
    w("data/minecraft/tags/function/load.json", {"values": [f"{MOD_ID}:init"]})

    # переводы
    ru = {
        "block.eightworlds.world_portal": "Портал мира",
        "item.eightworlds.key_home": "Ключ: обычный мир",
        "item.eightworlds.key.need_wall": "Портал ставится на вертикальную стену",
        "item.eightworlds.key.no_room": "Нет места: нужно 2x3 свободных блока",
        "item.eightworlds.key.placed": "Портал в мир «%s» создан",
    }
    en = {
        "block.eightworlds.world_portal": "World Portal",
        "item.eightworlds.key_home": "Key: Overworld",
        "item.eightworlds.key.need_wall": "The portal needs a vertical wall",
        "item.eightworlds.key.no_room": "No room: 2x3 free blocks needed",
        "item.eightworlds.key.placed": "Portal to %s created",
    }
    for i, wd in enumerate(WORLDS, start=1):
        ru[f"item.{MOD_ID}.key_{wd['id']}"] = f"Ключ: {wd['ru']}"
        ru[f"block.{MOD_ID}.world_portal.{wd['id']}"] = wd["ru"]
        en[f"item.{MOD_ID}.key_{wd['id']}"] = f"Key: {wd['en']}"
        en[f"block.{MOD_ID}.world_portal.{wd['id']}"] = wd["en"]
    w(f"assets/{MOD_ID}/lang/ru_ru.json", ru)
    w(f"assets/{MOD_ID}/lang/en_us.json", en)

    print(f"Миров: {len(WORLDS)}")
    for i, wd in enumerate(WORLDS, start=1):
        print(f"  {i}. {wd['ru']}  ({MOD_ID}:{wd['id']})")
    print("Записано в", RES)
    return 0


if __name__ == "__main__":
    sys.exit(main())
