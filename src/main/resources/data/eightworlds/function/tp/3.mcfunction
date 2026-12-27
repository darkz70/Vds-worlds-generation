# 8 Worlds · 3: Разломы Пространства (пространство)
execute in eightworlds:space run tp @s 0 200 0
execute in eightworlds:space run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:space run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:space run tellraw @s [{"text": "3. Разломы Пространства", "color": "aqua", "bold": true}, {"text": " · пространство · мир-лоскут: биомы стоят квадратами, реальность порвана", "color": "gray"}]
execute in eightworlds:space run title @s subtitle {"text": "пространство", "color": "gray"}
execute in eightworlds:space run title @s title {"text": "Разломы Пространства", "color": "aqua", "bold": true}
