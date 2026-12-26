package com.eightworlds;

/** Список миров: порядок здесь = номеру функции {@code eightworlds:tp/N}. */
public final class Worlds {
	public static final String[] IDS = {
			"lush", "caverns", "oceans", "ashen", "frozen", "flatlands", "skyislands", "endless"
	};

	public static final String[] RU = {
			"Пышный лес", "Глубинные пещеры", "Бескрайний океан", "Пепельные пустоши",
			"Ледяные пики", "Ровные земли", "Небесные острова", "Край"
	};

	public static final String[] EN = {
			"Lush Forest", "Deep Caverns", "Endless Ocean", "Ashen Wastes",
			"Frozen Peaks", "Flatlands", "Sky Islands", "The End"
	};

	public static int count() {
		return IDS.length;
	}

	/** 0 — обычный мир, 1..8 — миры мода. */
	public static String functionFor(int world) {
		return world <= 0 ? EightWorlds.MOD_ID + ":home" : EightWorlds.MOD_ID + ":tp/" + world;
	}

	public static String nameRu(int world) {
		if (world <= 0 || world > count()) {
			return "Обычный мир";
		}
		return RU[world - 1];
	}

	private Worlds() {
	}
}
