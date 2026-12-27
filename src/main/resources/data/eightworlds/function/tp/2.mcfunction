# 8 Worlds · 2: Пласты Материи (материя)
execute in eightworlds:matter run tp @s 0 200 0
execute in eightworlds:matter run spreadplayers 0 0 8 250 under 200 true @s
execute in eightworlds:matter run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:matter run tellraw @s [{"text": "2. Пласты Материи", "color": "gold", "bold": true}, {"text": " · материя · разрез породы: слои меди, железа, золота и терракоты", "color": "gray"}]
execute in eightworlds:matter run title @s subtitle {"text": "материя", "color": "gray"}
execute in eightworlds:matter run title @s title {"text": "Пласты Материи", "color": "gold", "bold": true}
