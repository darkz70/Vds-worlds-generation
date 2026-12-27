# 8 Worlds · 10: Пепельные Пустоши (огонь)
execute in eightworlds:ashen run tp @s 0 200 0
execute in eightworlds:ashen run spreadplayers 0 0 8 250 under 120 true @s
execute in eightworlds:ashen run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:ashen run tellraw @s [{"text": "10. Пепельные Пустоши", "color": "red", "bold": true}, {"text": " · огонь · незер-пустоши, багровые леса и базальт без искажённых биомов", "color": "gray"}]
execute in eightworlds:ashen run title @s subtitle {"text": "огонь", "color": "gray"}
execute in eightworlds:ashen run title @s title {"text": "Пепельные Пустоши", "color": "red", "bold": true}
