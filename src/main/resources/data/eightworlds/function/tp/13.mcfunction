# 8 Worlds · 13: Иллюзия (иллюзия)
execute in eightworlds:illusion run tp @s 0 200 0
execute in eightworlds:illusion run spreadplayers 0 0 8 250 under 210 true @s
execute in eightworlds:illusion run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:illusion run tellraw @s [{"text": "13. Иллюзия", "color": "gold", "bold": true}, {"text": " · иллюзия · свои биомы и блоки", "color": "gray"}]
execute in eightworlds:illusion run title @s subtitle {"text": "иллюзия", "color": "gray"}
execute in eightworlds:illusion run title @s title {"text": "Иллюзия", "color": "gold", "bold": true}
