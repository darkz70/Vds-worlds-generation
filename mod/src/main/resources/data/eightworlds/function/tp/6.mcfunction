# 8 Worlds · мир 6: Ровные земли
execute in eightworlds:flatlands run tp @s 0 200 0
execute in eightworlds:flatlands run spreadplayers 0 0 8 250 under 200 true @s
execute in eightworlds:flatlands run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:flatlands run tellraw @s [{"text": "6. Ровные земли", "color": "gold", "bold": true}, {"text": " · плоский мир на y=64 и вечный закат — строй декорации", "color": "gray"}]
execute in eightworlds:flatlands run title @s title {"text": "Ровные земли", "color": "gold"}
