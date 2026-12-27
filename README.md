# 8 Worlds — 13 миров-аспектов (Minecraft 1.21.1 · Fabric)

Мод для съёмок сериала: тринадцать измерений по тринадцати аспектам. У каждого мира —
**свои биомы** (`worldgen/biome`), **свой генератор** (`worldgen/noise_settings`) и
**свои блоки**: порода, почва и светящийся кристалл аспекта. Ванильные биомы в генерации
не используются вообще.

- Minecraft **1.21.1**, загрузчик **Fabric**, Java 21
- 13 миров + обычный мир, ключи и порталы

## Миры

| № | Мир | Аспект | Рельеф и биомы | Свои блоки |
|---|-----|--------|----------------|------------|
| 1 | Пески Времени | время (жёлтый) | `overworld`-рельеф, вечный рассвет (time 0), сухие дюны: мёртвый кустарник, кактусы, саванна | `time_stone` / `time_soil` / `time_crystal` |
| 2 | Пласты Материи | материя (бронза) | плоский слойный мир: bedrock, 56 слоёв породы, 7 слоёв почвы | `matter_stone` / `matter_soil` / `matter_crystal` |
| 3 | Разломы Пространства | пространство (бирюза) | «шахматка» из двух биомов (scale 6) — резкие переходы ландшафта | `space_stone` / `space_soil` / `space_crystal` |
| 4 | Пышный Лес | жизнь (зелёный) | крупные биомы, джунгли/бамбук/цветочные поля/лилии, влажно | `lush_stone` / `lush_soil` / `lush_crystal` |
| 5 | Мёртвые Топи | смерть (коричневый) | сумеречный мир (time 18000), мёртвый кустарник, грибы, редкая трава | `death_stone` / `death_soil` / `death_crystal` |
| 6 | Чёрные Глубины | тьма (чёрный) | пещерная генерация с потолком, без солнца, светящийся лишайник, грибы | `dark_stone` / `dark_soil` / `dark_crystal` |
| 7 | Светлые Поля | свет (белый) | вечный день (time 6000), яркий ambient 0.4, снег, берёзы, луговые цветы, враждебных мобов нет | `light_stone` / `light_soil` / `light_crystal` |
| 8 | Небесные Острова | воздух (голубой) | парящие острова (0..255), сакура, высокая трава, пустота внизу | `skyislands_stone` / `skyislands_soil` / `skyislands_crystal` |
| 9 | Каменные Пустоши | камень (серый) | каменистый рельеф, только мёртвый кустарник, козы | `stone_stone` / `stone_soil` / `stone_crystal` |
| 10 | Пепельные Пустоши | огонь (красный) | выжженный мир на своём `noise_settings`: лавовые моря (`default_fluid = lava`), вечная ночь, блейзы | `ashen_stone` / `ashen_soil` / `ashen_crystal` |
| 11 | Бескрайний Океан | вода (синий) | уровень моря 90, вода до горизонта, ламинария, сахарный тростник | `oceans_stone` / `oceans_soil` / `oceans_crystal` |
| 12 | Грозовые Каньоны | энергия (оранжевый) | `amplified`: отвесные каньоны, саванна, time 12000 | `energy_stone` / `energy_soil` / `energy_crystal` |
| 13 | Иллюзия | иллюзия (фиолетовый) | фиолетовое небо, time 13000, сакура, цветочные поля, эндермены | `illusion_stone` / `illusion_soil` / `illusion_crystal` |

Внутри каждого мира — **два собственных биома**: `<аспект>_core` и `<аспект>_wild`.
Они различаются температурой, цветом неба и набором растительности.

## Как попасть в мир

1. **Ключ**: крафт «золотой слиток + кристалл аспекта» (бесформенный, 1 шт.).
   Кристалл аспекта ищется в его мире (светится, ставится как обычный блок).
   Ключ в обычный мир — «золотой слиток + компас».
2. ПКМ ключом по вертикальной стене — появляется портал 2×3 нужного мира.
3. ПКМ по порталу — телепорт. Shift+ПКМ ключом — телепорт без постройки портала.
4. Команды: `/worlds list`, `/worlds tp <0-13>` (0 — обычный мир), `/worlds home`.

## Структура проекта

```
src/main/java/com/eightworlds/
  EightWorlds.java     — точка входа
  Worlds.java          — список 13 миров: id, названия, аспекты
  ModBlocks.java       — портал + 39 блоков (порода/почва/кристалл × 13)
  ModItems.java        — 14 ключей
  WorldKeyItem.java    — постройка портала и телепорт
  WorldTravel.java     — общая логика переходов
  ModCommands.java     — /worlds
src/main/resources/
  data/eightworlds/dimension/*.json          — 13 измерений
  data/eightworlds/dimension_type/*.json     — 13 типов измерений
  data/eightworlds/worldgen/noise_settings/  — 12 своих генераторов (у «Материи» — flat)
  data/eightworlds/worldgen/biome/           — 26 своих биомов
  data/eightworlds/loot_table/blocks/        — дроп 39 блоков
  data/eightworlds/recipe/                   — ключи
  data/eightworlds/function/                 — init, home, tp/1..13
  data/minecraft/tags/block/                 — свои камни/почвы для руды и травы
  assets/eightworlds/                        — blockstates, модели, текстуры, языки
```

## Как менять генерацию

- **Биом**: `worldgen/biome/<аспект>_core.json` — `effects` (небо, туман, вода),
  `features` (11 слотов: руды, гейзеры, деревья, трава), `spawners` (мобы).
- **Рельеф и порода**: `worldgen/noise_settings/<аспект>.json` — `default_block`
  (порода мира), `default_fluid`, `sea_level`, `surface_rule` (чем покрыта поверхность),
  `noise_router` (форма рельефа: континенты, эрозия, пещеры).
- **Какие биомы где**: поле `biome_source` в `dimension/<аспект>.json`
  (`multi_noise` — по температуре/влажности/континентальности, `checkerboard` — «шахматка»).
- **Цвета и время**: `dimension_type/<аспект>.json` — `ambient_light`, `fixed_time`,
  `has_ceiling`, `has_skylight`, `ultrawarm`.
- **Свои блоки**: `ModBlocks.java` (прочность, свет, звук) + `assets/eightworlds/*` и
  `data/eightworlds/loot_table/blocks/*`.

Теги `data/minecraft/tags/block/dirt.json` и `base_stone_overworld.json` подключают свои
почвы и породы к ванильным правилам: трава растёт на почвах аспектов, руды генерируются
в их породах.

## Сборка

```bash
./gradlew build     # jar в build/libs/
```

Готовый jar также собирается в GitHub Actions при пуше.

## Лицензия

MIT.
