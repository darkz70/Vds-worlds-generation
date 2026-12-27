# 8 Worlds · 10: Бескрайний Океан (вода)
execute in eightworlds:oceans run tp @s 0 200 0
execute in eightworlds:oceans run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:oceans run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:oceans run tellraw @s [{"text": "10. Бескрайний Океан", "color": "blue", "bold": true}, {"text": " · вода · холодный океан, айсберги и редкие каменные острова", "color": "gray"}]
execute in eightworlds:oceans run title @s subtitle {"text": "вода", "color": "gray"}
execute in eightworlds:oceans run title @s title {"text": "Бескрайний Океан", "color": "blue", "bold": true}
