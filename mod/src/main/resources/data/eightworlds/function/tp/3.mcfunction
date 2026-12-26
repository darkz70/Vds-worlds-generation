# 8 Worlds · мир 3: Бескрайний океан
execute in eightworlds:oceans run tp @s 0 200 0
execute in eightworlds:oceans run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:oceans run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:oceans run tellraw @s [{"text": "3. Бескрайний океан", "color": "aqua", "bold": true}, {"text": " · тёплая вода, рифы и острова-джунгли", "color": "gray"}]
execute in eightworlds:oceans run title @s title {"text": "Бескрайний океан", "color": "aqua"}
