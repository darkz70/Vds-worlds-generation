# 8 Worlds · 4: Пышный Лес (жизнь)
execute in eightworlds:lush run tp @s 0 200 0
execute in eightworlds:lush run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:lush run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:lush run tellraw @s [{"text": "4. Пышный Лес", "color": "green", "bold": true}, {"text": " · жизнь · джунгли, мангры, бамбук и сакура — от воды до гор", "color": "gray"}]
execute in eightworlds:lush run title @s subtitle {"text": "жизнь", "color": "gray"}
execute in eightworlds:lush run title @s title {"text": "Пышный Лес", "color": "green", "bold": true}
