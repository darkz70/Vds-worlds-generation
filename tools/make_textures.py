#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Рисует текстуры мода «8 Worlds»: ключи (9 шт.), порталы (9 шт.).
Нужен Pillow:  pip install pillow  (или python3 -m venv .venv && .venv/bin/pip install pillow)

Запуск: python venv/bin/python tools/make_textures.py
"""

import math
import os

from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ASSETS = os.path.join(ROOT, "mod", "src", "main", "resources", "assets", "eightworlds")

# палитра: (тень, основа, блик, камень-вставка)
PALETTE = {
    "lush":       ((38, 74, 34), (86, 168, 68), (150, 224, 120), (200, 255, 170)),
    "caverns":    ((58, 38, 80), (140, 96, 200), (196, 156, 255), (235, 210, 255)),
    "oceans":     ((20, 62, 84), (54, 150, 200), (110, 210, 245), (200, 245, 255)),
    "ashen":      ((72, 26, 20), (176, 60, 40), (240, 120, 70), (255, 200, 120)),
    "frozen":     ((36, 62, 96), (92, 150, 214), (170, 216, 255), (240, 252, 255)),
    "flatlands":  ((88, 64, 22), (206, 164, 62), (245, 214, 120), (255, 246, 190)),
    "skyislands": ((70, 74, 84), (170, 178, 194), (226, 232, 244), (255, 255, 255)),
    "endless":    ((40, 26, 60), (110, 74, 160), (176, 130, 230), (232, 208, 255)),
    "home":       ((56, 56, 62), (130, 134, 144), (188, 194, 206), (240, 244, 250)),
}

GEM = {
    "lush": (60, 220, 90), "caverns": (186, 120, 255), "oceans": (60, 200, 240),
    "ashen": (255, 90, 50), "frozen": (150, 226, 255), "flatlands": (255, 214, 70),
    "skyislands": (255, 255, 255), "endless": (170, 110, 240), "home": (230, 236, 246),
}


def key_texture(pid):
    dark, base, light, gemc = PALETTE[pid]
    gem = GEM[pid]
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()

    body = set()
    cx, cy = 8.0, 5.0
    for y in range(16):
        for x in range(16):
            d = math.hypot(x + 0.5 - cx, y + 0.5 - cy)
            if 1.9 <= d <= 3.3:
                body.add((x, y))
            if 7 <= x <= 8 and 8 <= y <= 14:
                body.add((x, y))
            if x in (9, 10) and y in (9, 11):
                body.add((x, y))

    # камень-вставка внутри кольца
    for p in ((7, 4), (8, 4), (7, 5), (8, 5)):
        px[p[0], p[1]] = gem + (255,)

    for (x, y) in sorted(body):
        edge = any((x + dx, y + dy) not in body and not (7 <= x + dx <= 8 and 4 <= y + dy <= 5)
                   for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)))
        if edge:
            px[x, y] = dark + (255,)
        else:
            px[x, y] = base + (255,)

    # блики
    for p in ((6, 3), (7, 3), (7, 8), (7, 9)):
        if img.getpixel(p)[3] > 0:
            px[p[0], p[1]] = light + (255,)
    px[8, 15] = dark + (255,)
    px[8, 14] = light + (255,)
    return img


def portal_texture(pid):
    dark, base, light, gemc = PALETTE[pid]
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 255))
    px = img.load()
    for y in range(16):
        for x in range(16):
            dx, dy = x + 0.5 - 8.0, y + 0.5 - 8.0
            a = math.atan2(dy, dx)
            r = math.hypot(dx, dy)
            v = math.sin(3.0 * a + 2.0 * r) + 0.35 * math.sin(8.0 * a - 1.3 * r)
            if v > 0.75:
                c = gemc
            elif v > 0.1:
                c = light
            elif v > -0.55:
                c = base
            else:
                c = dark
            # тёмная рамка по краю куба
            if x in (0, 15) or y in (0, 15):
                c = tuple(int(ch * 0.45) for ch in dark)
            px[x, y] = c + (255,)
    return img


def save(img, rel):
    full = os.path.join(ASSETS, rel)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    img.save(full, optimize=True)
    print(" ", rel)


def main():
    for pid in PALETTE:
        save(key_texture(pid), f"textures/item/key_{pid}.png")
    for pid in PALETTE:
        save(portal_texture(pid), f"textures/block/portal_{pid}.png")

    icon = os.path.join(ASSETS, "icon.png")
    os.makedirs(ASSETS, exist_ok=True)
    src = os.path.join(ROOT, "datapack", "pack.png")
    if os.path.exists(src):
        Image.open(src).convert("RGBA").resize((128, 128), Image.LANCZOS).save(icon)
        print("  icon.png")


if __name__ == "__main__":
    main()
