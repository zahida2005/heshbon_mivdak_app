package com.heshbon.mivdak.model

enum class ShopCategory(val titleHebrew: String) {
    ACCESSORY("אביזרים לדמות"),
    BACKGROUND("רקעים מגניבים"),
    HINT("רמזים")
}

data class AvatarChoice(val id: String, val emoji: String, val nameHebrew: String)

data class ShopItem(
    val id: String,
    val category: ShopCategory,
    val nameHebrew: String,
    val emoji: String,
    val price: Int,
    val descriptionHebrew: String,
    /** Gradient colors (ARGB longs) for backgrounds only. */
    val gradient: List<Long> = emptyList()
)

object ShopCatalog {
    const val DEFAULT_BACKGROUND_ID = "bg_default"
    const val HINT_FREEZE = "hint_freeze"
    const val HINT_ELIMINATE = "hint_eliminate"

    val avatars = listOf(
        AvatarChoice("fox", "🦊", "שועלי"),
        AvatarChoice("lion", "🦁", "אריה"),
        AvatarChoice("panda", "🐼", "פנדה"),
        AvatarChoice("robot", "🤖", "רובוט"),
        AvatarChoice("unicorn", "🦄", "חד־קרן"),
        AvatarChoice("dragon", "🐲", "דרקון"),
        AvatarChoice("cat", "🐱", "חתולה"),
        AvatarChoice("astronaut", "🧑‍🚀", "אסטרונאוט")
    )

    val items = listOf(
        ShopItem("acc_crown", ShopCategory.ACCESSORY, "כתר מלכותי", "👑", 60, "כתר זהב לאלוף!"),
        ShopItem("acc_glasses", ShopCategory.ACCESSORY, "משקפי שמש", "😎", 40, "מגניב ברמות"),
        ShopItem("acc_cap", ShopCategory.ACCESSORY, "כובע בוגר", "🎓", 50, "לחכמים בלבד"),
        ShopItem("acc_wizard", ShopCategory.ACCESSORY, "כובע קוסם", "🧙", 70, "קסם של מתמטיקה"),
        ShopItem("acc_cape", ShopCategory.ACCESSORY, "גלימת גיבור", "🦸", 90, "כוחות על במספרים"),
        ShopItem(
            "bg_space", ShopCategory.BACKGROUND, "חלל", "🚀", 80, "מסע בין הכוכבים",
            listOf(0xFF1E1B4B, 0xFF4C1D95, 0xFF7C3AED)
        ),
        ShopItem(
            "bg_forest", ShopCategory.BACKGROUND, "יער קסום", "🌲", 80, "ירוק ורגוע",
            listOf(0xFF065F46, 0xFF059669, 0xFF34D399)
        ),
        ShopItem(
            "bg_sunset", ShopCategory.BACKGROUND, "שקיעה", "🌅", 80, "כתום וחם",
            listOf(0xFFB91C1C, 0xFFEA580C, 0xFFF59E0B)
        ),
        ShopItem(
            "bg_ocean", ShopCategory.BACKGROUND, "אוקיינוס", "🌊", 80, "עמוק וכחול",
            listOf(0xFF0C4A6E, 0xFF0284C7, 0xFF22D3EE)
        ),
        ShopItem(
            HINT_FREEZE, ShopCategory.HINT, "שעון עצר קפוא", "❄️", 25,
            "מקפיא את הטיימר בשאלה אחת ושומר על בונוס המהירות"
        ),
        ShopItem(
            HINT_ELIMINATE, ShopCategory.HINT, "מחיקת תשובה שגויה", "🧹", 20,
            "מסיר תשובה שגויה אחת משאלת בחירה"
        )
    )

    private val defaultBackground = ShopItem(
        DEFAULT_BACKGROUND_ID, ShopCategory.BACKGROUND, "כחול מלכותי", "💙", 0, "הרקע המקורי",
        listOf(0xFF1E3A8A, 0xFF2563EB, 0xFF3B82F6)
    )

    val allBackgrounds: List<ShopItem> =
        listOf(defaultBackground) + items.filter { it.category == ShopCategory.BACKGROUND }

    fun findItem(id: String): ShopItem? =
        items.firstOrNull { it.id == id } ?: allBackgrounds.firstOrNull { it.id == id }

    fun avatarEmoji(id: String): String = avatars.firstOrNull { it.id == id }?.emoji ?: "🙂"

    fun accessoryEmoji(id: String): String? = items.firstOrNull { it.id == id }?.emoji

    fun backgroundGradient(id: String): List<Long> =
        (allBackgrounds.firstOrNull { it.id == id } ?: defaultBackground).gradient
}
