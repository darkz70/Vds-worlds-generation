# 8 Worlds · мир 5: Ледяные пики
execute in eightworlds:frozen run tp @s 0 200 0
execute in eightworlds:frozen run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:frozen run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:frozen run tellraw @s [{"text": "5. Ледяные пики", "color": "blue", "bold": true}, {"text": " · amplified-рельеф: обрывы, ледники, айс-шипы", "color": "gray"}]
execute in eightworlds:frozen run title @s title {"text": "Ледяные пики", "color": "blue"}
