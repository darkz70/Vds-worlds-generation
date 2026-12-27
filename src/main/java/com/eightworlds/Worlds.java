package com.eightworlds;

/**
 * 13 аспектов сериала: порядок здесь = номеру функции {@code eightworlds:tp/N}.
 * <p>
 * 0 — обычный мир, 1..13 — миры (см. {@code ModBlocks.WORLD}).
 */
public final class Worlds {
	public static final String[] IDS = {
			"time", "matter", "space", "lush", "death", "dark", "light",
			"skyislands", "stone", "ashen", "oceans", "energy", "illusion"
	};

	public static final String[] RU = {
			"Пески Времени", "Пласты Материи", "Разломы Пространства", "Пышный Лес",
			"Мёртвые Топи", "Чёрные Глубины", "Светлые Поля", "Небесные Острова",
			"Каменные Пустоши", "Пепельные Пустоши", "Бескрайний Океан",
			"Грозовые Каньоны", "Иллюзия"
	};

	public static final String[] EN = {
			"Sands of Time", "Strata of Matter", "Rifts of Space", "Lush Forest",
			"Dead Marshes", "Black Depths", "Bright Fields", "Sky Islands",
			"Stone Barrens", "Ashen Wastes", "Endless Ocean",
			"Storm Canyons", "Illusion"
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
