# 8 Worlds · 9: Каменные Пустоши (камень)
execute in eightworlds:stone run tp @s 0 200 0
execute in eightworlds:stone run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:stone run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:stone run tellraw @s [{"text": "9. Каменные Пустоши", "color": "gray", "bold": true}, {"text": " · камень · голый камень, гравий и пики — ни одного дерева", "color": "gray"}]
execute in eightworlds:stone run title @s subtitle {"text": "камень", "color": "gray"}
execute in eightworlds:stone run title @s title {"text": "Каменные Пустоши", "color": "gray", "bold": true}
