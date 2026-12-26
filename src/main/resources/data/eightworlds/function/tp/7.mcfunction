# 8 Worlds · мир 7: Небесные острова
execute in eightworlds:skyislands run tp @s 0 200 0
execute in eightworlds:skyislands run spreadplayers 0 0 8 250 under 200 true @s
execute in eightworlds:skyislands run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:skyislands run tellraw @s [{"text": "7. Небесные острова", "color": "white", "bold": true}, {"text": " · парящие острова в пустоте, звёздное небо", "color": "gray"}]
execute in eightworlds:skyislands run title @s title {"text": "Небесные острова", "color": "white"}
