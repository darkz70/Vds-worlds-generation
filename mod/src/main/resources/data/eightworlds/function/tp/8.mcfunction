# 8 Worlds · мир 8: Край
execute in eightworlds:endless run tp @s 0 200 0
execute in eightworlds:endless run spreadplayers 0 0 8 250 under 200 true @s
execute in eightworlds:endless run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:endless run tellraw @s [{"text": "8. Край", "color": "dark_purple", "bold": true}, {"text": " · генерация Энда: эндермены, хорус, города", "color": "gray"}]
execute in eightworlds:endless run title @s title {"text": "Край", "color": "dark_purple"}
