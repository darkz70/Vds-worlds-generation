# 8 Worlds · мир 1: Пышный лес
execute in eightworlds:lush run tp @s 0 200 0
execute in eightworlds:lush run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:lush run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:lush run tellraw @s [{"text": "1. Пышный лес", "color": "green", "bold": true}, {"text": " · джунгли, сакура и цветочные поля — база сезона", "color": "gray"}]
execute in eightworlds:lush run title @s title {"text": "Пышный лес", "color": "green"}
