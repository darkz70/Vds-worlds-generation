# 8 Worlds · мир 2: Глубинные пещеры
execute in eightworlds:caverns run tp @s 0 200 0
execute in eightworlds:caverns run spreadplayers 0 0 8 250 under 150 true @s
execute in eightworlds:caverns run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:caverns run tellraw @s [{"text": "2. Глубинные пещеры", "color": "light_purple", "bold": true}, {"text": " · гигантские залы, светящийся мох и скалк", "color": "gray"}]
execute in eightworlds:caverns run title @s title {"text": "Глубинные пещеры", "color": "light_purple"}
