# 8 Worlds · 6: Чёрные Глубины (тьма)
execute in eightworlds:dark run tp @s 0 200 0
execute in eightworlds:dark run spreadplayers 0 0 8 250 under 150 true @s
execute in eightworlds:dark run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:dark run tellraw @s [{"text": "6. Чёрные Глубины", "color": "dark_gray", "bold": true}, {"text": " · тьма · сплошные пещеры, скалк и deep dark без единого луча солнца", "color": "gray"}]
execute in eightworlds:dark run title @s subtitle {"text": "тьма", "color": "gray"}
execute in eightworlds:dark run title @s title {"text": "Чёрные Глубины", "color": "dark_gray", "bold": true}
