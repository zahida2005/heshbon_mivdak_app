package com.heshbon.mivdak.model

enum class ShopCategory(val titleHebrew: String) {
    ACCESSORY("אביזרים וחפצים"),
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
        AvatarChoice("astronaut", "🧑‍🚀", "אסטרונאוט"),
        AvatarChoice("owl", "🦉", "ינשוף חכם"),
        AvatarChoice("dolphin", "🐬", "דולפין"),
        AvatarChoice("tiger", "🐯", "נמר"),
        AvatarChoice("koala", "🐨", "קואלה")
    )

    val items = listOf(
        // === אביזרים וחפצים לדמות (14 פריטים מדורגים) ===
        ShopItem("acc_glasses", ShopCategory.ACCESSORY, "משקפי שמש", "😎", 25, "מגניב ברמות בכל תחנה"),
        ShopItem("acc_medal", ShopCategory.ACCESSORY, "מדליית זהב", "🏅", 35, "מדליה לפותרים מתמידים"),
        ShopItem("acc_cap", ShopCategory.ACCESSORY, "כובע בוגר", "🎓", 45, "לחכמים בחשבון והנדסה"),
        ShopItem("acc_headphones", ShopCategory.ACCESSORY, "אוזניות גיימר", "🎧", 50, "ריכוז שיא בכל תרגיל"),
        ShopItem("acc_wand", ShopCategory.ACCESSORY, "שרביט קסמים", "🪄", 60, "קסם של חישובים מהירים"),
        ShopItem("acc_crown", ShopCategory.ACCESSORY, "כתר מלכותי", "👑", 70, "כתר זהב לאלוף כיתה ד'!"),
        ShopItem("acc_wizard", ShopCategory.ACCESSORY, "כובע קוסם", "🧙", 80, "מאסטר המספרים והצורות"),
        ShopItem("acc_shield", ShopCategory.ACCESSORY, "מגן האבירים", "🛡️", 90, "שומר על רצף ההצלחות"),
        ShopItem("acc_cape", ShopCategory.ACCESSORY, "גלימת גיבור־על", "🦸", 105, "כוחות־על בפתרון בעיות"),
        ShopItem("acc_compass", ShopCategory.ACCESSORY, "מצפן היבשות", "🧭", 115, "מכוון לכל תחנה במפה"),
        ShopItem("acc_rocket_pack", ShopCategory.ACCESSORY, "תרמיל סילון", "🚀", 130, "טסים בין התחנות במהירות!"),
        ShopItem("acc_crystal", ShopCategory.ACCESSORY, "יהלום האלופים", "💎", 150, "חפץ נדיר ונוצץ במיוחד"),
        ShopItem("acc_dragon_pet", ShopCategory.ACCESSORY, "דרקון מחמד", "🐉", 170, "שותף אגדי למסע"),
        ShopItem("acc_trophy", ShopCategory.ACCESSORY, "גביע האליפות", "🏆", 200, "הפרס הגדול של אלוף כיתה ד'!"),

        // === רקעים מגניבים (10 רקעים לרכישה) ===
        ShopItem(
            "bg_forest", ShopCategory.BACKGROUND, "יער קסום", "🌲", 45, "ירוק, רגוע ומרענן",
            listOf(0xFF065F46, 0xFF059669, 0xFF34D399)
        ),
        ShopItem(
            "bg_ocean", ShopCategory.BACKGROUND, "מעמקי אוקיינוס", "🌊", 55, "כחול טורקיז צלול",
            listOf(0xFF0C4A6E, 0xFF0284C7, 0xFF22D3EE)
        ),
        ShopItem(
            "bg_sunset", ShopCategory.BACKGROUND, "שקיעה לוהטת", "🌅", 65, "כתום, אדום וזהב חמים",
            listOf(0xFFB91C1C, 0xFFEA580C, 0xFFF59E0B)
        ),
        ShopItem(
            "bg_candy", ShopCategory.BACKGROUND, "ממלכת הממתקים", "🍭", 70, "ורוד וסגול מתוק במיוחד",
            listOf(0xFF9D174D, 0xFFDB2777, 0xFFF472B6)
        ),
        ShopItem(
            "bg_space", ShopCategory.BACKGROUND, "גלקסיית החלל", "🌌", 80, "מסע סגול בין הכוכבים",
            listOf(0xFF1E1B4B, 0xFF4C1D95, 0xFF7C3AED)
        ),
        ShopItem(
            "bg_aurora", ShopCategory.BACKGROUND, "זוהר צפוני", "✨", 90, "שילוב קסום של טורקיז וסגול",
            listOf(0xFF0F766E, 0xFF0284C7, 0xFF6366F1)
        ),
        ShopItem(
            "bg_volcano", ShopCategory.BACKGROUND, "הר געש של אש", "🌋", 105, "אנרגיה לוהטת לקומבו אש!",
            listOf(0xFF450A0A, 0xFFB91C1C, 0xFFF97316)
        ),
        ShopItem(
            "bg_cyber", ShopCategory.BACKGROUND, "סייבר ניאון", "⚡", 120, "עתידני וזוהר בחושך",
            listOf(0xFF0F172A, 0xFF1D4ED8, 0xFF06B6D4)
        ),
        ShopItem(
            "bg_jungle_gold", ShopCategory.BACKGROUND, "מקדש הזהב", "🏛️", 140, "זהב עתיק של אלופי החשבון",
            listOf(0xFF713F12, 0xFFB45309, 0xFFEAB308)
        ),
        ShopItem(
            "bg_rainbow_royal", ShopCategory.BACKGROUND, "ארמון היהלום", "👑", 165, "הרקע היוקרתי ביותר במסע!",
            listOf(0xFF312E81, 0xFF7E22CE, 0xFFEC4899)
        ),

        // === רמזים מתכלים ===
        ShopItem(
            HINT_FREEZE, ShopCategory.HINT, "שעון עצר קפוא", "❄️", 15,
            "מקפיא את הטיימר בשאלה אחת ושומר על בונוס המהירות (+1 🪙)"
        ),
        ShopItem(
            HINT_ELIMINATE, ShopCategory.HINT, "מחיקת תשובה שגויה", "🧹", 12,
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
