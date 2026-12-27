# 8 Worlds · 1: Пески Времени (время)
execute in eightworlds:time run tp @s 0 200 0
execute in eightworlds:time run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:time run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:time run tellraw @s [{"text": "1. Пески Времени", "color": "yellow", "bold": true}, {"text": " · время · бесконечные пески, мезы и рассвет, который не кончается", "color": "gray"}]
execute in eightworlds:time run title @s subtitle {"text": "время", "color": "gray"}
execute in eightworlds:time run title @s title {"text": "Пески Времени", "color": "yellow", "bold": true}
