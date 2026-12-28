package com.eightworlds;

/**
 * Миры-аспекты: порядок здесь = номеру функции {@code eightworlds:tp/N}.
 * <p>
 * 0 — обычный мир, 1..13 — миры (см. {@code ModBlocks.WORLD}).
 */
public final class Worlds {
	public static final String[] IDS = {
			"time", "matter", "space", "lush", "death", "dark", "light",
			"skyislands", "stone", "ashen", "oceans", "energy", "illusion"
	};

	public static final String[] RU = {
			"Часы вечности", "Сердце материи", "Швы пространства", "Лес жизни",
			"Долина забвения", "Бездна теней", "Предел рассвета", "Архипелаг ветров",
			"Каменный предел", "Пылающие недра", "Океан глубин",
			"Грозовой разлом", "Зеркальные миры"
	};

	public static final String[] EN = {
			"Eternity's Clock", "Heart of Matter", "Seams of Space", "Forest of Life",
			"Valley of Oblivion", "Abyss of Shadows", "Dawn's Edge", "Wind Archipelago",
			"Stone Frontier", "Blazing Depths", "Ocean of Depths", "Storm Rift", "Mirror Realms"
	};

	/** Аспекты (для /worlds list). */
	public static final String[] ASPECT = {
			"время", "материя", "пространство", "жизнь", "смерть", "тьма", "свет",
			"воздух", "камень", "огонь", "вода", "энергия", "иллюзия"
	};

	public static int count() {
		return IDS.length;
	}

	public static String functionFor(int world) {
		return world <= 0 ? EightWorlds.MOD_ID + ":home" : EightWorlds.MOD_ID + ":tp/" + world;
	}

	public static String nameRu(int world) {
		if (world <= 0 || world > count()) {
			return "Обычный мир";
		}

		return RU[world - 1];
	}

	public static String aspect(int world) {
		if (world <= 0 || world > count()) {
			return "";
		}

		return ASPECT[world - 1];
	}

	private Worlds() {
	}
}
