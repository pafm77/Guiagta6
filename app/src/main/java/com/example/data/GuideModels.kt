package com.example.data

enum class GuideCategory(
    val labelPt: String,
    val shortLabelPt: String
) {
    MISSION("Missões", "Missões"),
    EASTER_EGG("Easter Eggs", "Segredos"),
    WEAPON("Armas Raras", "Armas"),
    CARD("Cartas Colecionáveis", "Cartas"),
    ACTIVITY("Atividades 100%", "100%");

    companion object {
        fun fromRaw(raw: String?): GuideCategory =
            entries.firstOrNull { it.name == raw } ?: MISSION
    }
}

enum class PinCategory(val labelPt: String) {
    MISSION("Missão"),
    EASTER_EGG("Easter Egg"),
    WEAPON("Arma Rara"),
    CARD("Carta"),
    CUSTOM("Personalizado");

    companion object {
        fun fromRaw(raw: String?): PinCategory =
            entries.firstOrNull { it.name == raw } ?: CUSTOM
    }
}

enum class LeonidaDistrict(
    val displayName: String,
    val labelX: Float,
    val labelY: Float
) {
    VICE_BEACH("Vice Beach", 0.77f, 0.56f),
    DOWNTOWN_VICE("Downtown Vice", 0.72f, 0.45f),
    PORT_GELLHORN("Port Gellhorn", 0.25f, 0.24f),
    GRASSRIVERS("Grassrivers", 0.48f, 0.57f),
    LAKE_LEONIDA("Lago Leonida", 0.60f, 0.29f),
    AMBROSIA("Ambrosia", 0.42f, 0.34f),
    LEONIDA_KEYS("Leonida Keys", 0.54f, 0.85f)
}

data class WeaponStats(
    val damage: Int,
    val fireRate: Int,
    val range: Int,
    val accuracy: Int
)

data class GuideItem(
    val id: String,
    val numberCode: String,
    val title: String,
    val subtitle: String,
    val category: GuideCategory,
    val district: LeonidaDistrict,
    val mapX: Float,
    val mapY: Float,
    val summary: String,
    val steps: List<String>,
    val proTip: String,
    val reward: String,
    val difficulty: Int = 2,
    val goldObjectives: List<String> = emptyList(),
    val weaponStats: WeaponStats? = null,
    val rarityLabel: String? = null,
    val triggerCondition: String? = null
)

data class ProgressEntry(
    val itemId: String,
    val category: String = GuideCategory.MISSION.name,
    val completed: Boolean = false,
    val notes: String = "",
    val updatedAtMillis: Long = 0L
)

data class CustomPin(
    val id: String,
    val title: String,
    val description: String = "",
    val category: String = PinCategory.CUSTOM.name,
    val mapX: Double = 0.5,
    val mapY: Double = 0.5,
    val found: Boolean = false,
    val createdAtMillis: Long = 0L
)
