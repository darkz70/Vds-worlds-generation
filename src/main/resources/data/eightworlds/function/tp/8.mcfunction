# 8 Worlds · 8: Небесные Острова (воздух)
execute in eightworlds:skyislands run tp @s 0 200 0
execute in eightworlds:skyislands run spreadplayers 0 0 8 250 under 200 true @s
execute in eightworlds:skyislands run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:skyislands run tellraw @s [{"text": "8. Небесные Острова", "color": "aqua", "bold": true}, {"text": " · воздух · парящие острова в пустоте под звёздным небом", "color": "gray"}]
execute in eightworlds:skyislands run title @s subtitle {"text": "воздух", "color": "gray"}
execute in eightworlds:skyislands run title @s title {"text": "Небесные Острова", "color": "aqua", "bold": true}
