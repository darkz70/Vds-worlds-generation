# 8 Worlds · мир 4: Пепельные пустоши
execute in eightworlds:ashen run tp @s 0 200 0
execute in eightworlds:ashen run spreadplayers 0 0 8 250 under 120 true @s
execute in eightworlds:ashen run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:ashen run tellraw @s [{"text": "4. Пепельные пустоши", "color": "red", "bold": true}, {"text": " · адская генерация: лава, кровля, багровые леса", "color": "gray"}]
execute in eightworlds:ashen run title @s title {"text": "Пепельные пустоши", "color": "red"}
