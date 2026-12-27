# 8 Worlds · 12: Грозовые Каньоны (энергия)
execute in eightworlds:energy run tp @s 0 200 0
execute in eightworlds:energy run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:energy run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:energy run tellraw @s [{"text": "12. Грозовые Каньоны", "color": "gold", "bold": true}, {"text": " · энергия · исполинские рыжие каньоны под вечным закатом", "color": "gray"}]
execute in eightworlds:energy run title @s subtitle {"text": "энергия", "color": "gray"}
execute in eightworlds:energy run title @s title {"text": "Грозовые Каньоны", "color": "gold", "bold": true}
