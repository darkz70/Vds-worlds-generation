# 8 Worlds · возврат в обычный мир
execute in minecraft:overworld run tp @s 0 200 0
execute in minecraft:overworld run spreadplayers 0 0 8 1000 under 250 true @s
execute in minecraft:overworld run effect give @s minecraft:slow_falling 20 0 true
tellraw @s [{"text": "8 Worlds", "color": "gold", "bold": true}, {"text": " · ты вернулся в обычный мир", "color": "gray"}]
