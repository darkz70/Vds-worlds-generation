# 8 Worlds · 5: Мёртвые Топи (смерть)
execute in eightworlds:death run tp @s 0 200 0
execute in eightworlds:death run spreadplayers 0 0 8 250 under 250 true @s
execute in eightworlds:death run effect give @s minecraft:slow_falling 20 0 true
execute in eightworlds:death run tellraw @s [{"text": "5. Мёртвые Топи", "color": "dark_red", "bold": true}, {"text": " · смерть · болота, тёмные ельники и пустоши под багровым туманом", "color": "gray"}]
execute in eightworlds:death run title @s subtitle {"text": "смерть", "color": "gray"}
execute in eightworlds:death run title @s title {"text": "Мёртвые Топи", "color": "dark_red", "bold": true}
