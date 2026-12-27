# 8 Worlds · 7: Светлые Поля (свет)
execute in eightworlds:light run tp @s 0 200 0
execute in eightworlds:light run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:light run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:light run tellraw @s [{"text": "7. Светлые Поля", "color": "white", "bold": true}, {"text": " · свет · белоснежный мир в вечном полдне, враждебных мобов нет", "color": "gray"}]
execute in eightworlds:light run title @s subtitle {"text": "свет", "color": "gray"}
execute in eightworlds:light run title @s title {"text": "Светлые Поля", "color": "white", "bold": true}
