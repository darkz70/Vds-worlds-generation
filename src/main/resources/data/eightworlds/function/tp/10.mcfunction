# 8 Worlds · 10: Пепельные Пустоши (огонь)
execute in eightworlds:ashen run tp @s 0 200 0
execute in eightworlds:ashen run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:ashen run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:ashen run effect give @s minecraft:fire_resistance 60 0 true
execute in eightworlds:ashen run tellraw @s [{"text": "10. Пепельные Пустоши", "color": "gold", "bold": true}, {"text": " · огонь · свои биомы и блоки", "color": "gray"}]
execute in eightworlds:ashen run title @s subtitle {"text": "огонь", "color": "gray"}
execute in eightworlds:ashen run title @s title {"text": "Пепельные Пустоши", "color": "gold", "bold": true}
