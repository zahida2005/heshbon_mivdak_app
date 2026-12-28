package com.heshbon.mivdak.model

import kotlinx.serialization.Serializable

@Serializable
enum class Kingdom(
    val titleHebrew: String,
    val subtitleHebrew: String,
    val badgeEmoji: String
) {
    CITY_OF_NUMBERS(
        titleHebrew = "עיר המספרים",
        subtitleHebrew = "מודול חשבון – 12 תחנות מסע",
        badgeEmoji = "🏰"
    ),
    VALLEY_OF_SHAPES(
        titleHebrew = "עמק הצורות",
        subtitleHebrew = "מודול הנדסה – 5 תחנות מסע",
        badgeEmoji = "📐"
    )
}

@Serializable
enum class Difficulty(val labelHebrew: String, val starsReward: Int, val coinsReward: Int) {
    EASY("קל", 1, 10),
    MEDIUM("בינוני", 2, 15),
    CHALLENGING("מאתגר", 3, 25)
}

enum class MasteryStatus(val labelHebrew: String) {
    MASTERED("שולט בחומר"),
    PRACTICE_MORE("לתרגל עוד"),
    NEEDS_REINFORCEMENT("דורש חיזוק"),
    NOT_STARTED("טרם תורגל")
}

@Serializable
enum class InteractionType {
    MULTIPLE_CHOICE,
    DIGIT_HIGHLIGHT_VALUE,
    INEQUALITY_BUILDER,
    DECIMAL_BLOCKS_BUILDER,
    VERTICAL_MATH_GRID,
    ORDER_OF_OPERATIONS_STEPPER,
    TWO_STEP_WORD_PROBLEM,
    NUMBER_LINE,
    FRACTION_VISUAL,
    POLYGON_DIAGONALS,
    GEOMETRY_SHAPE_VISUAL
}

data class StationTopic(
    val id: String,
    val stationNumber: Int,
    val kingdom: Kingdom,
    val titleHebrew: String,
    val shortDescription: String,
    val iconEmoji: String,
    val defaultInteraction: InteractionType,
    val aiPromptGuidelines: String
)

object TopicCatalog {
    const val ARITH_1_DIGIT_VALUE = "arith_01_digit_value"
    const val ARITH_2_WORD_TO_DIGITS = "arith_02_word_to_digits"
    const val ARITH_3_INEQUALITIES = "arith_03_inequalities"
    const val ARITH_4_DECIMAL_STRUCTURE = "arith_04_decimal_structure"
    const val ARITH_5_VERTICAL_OPS = "arith_05_vertical_ops"
    const val ARITH_6_ORDER_OF_OPS = "arith_06_order_of_ops"
    const val ARITH_7_EQUATIONS = "arith_07_equations"
    const val ARITH_8_SOLVED_EXPR_WORD = "arith_08_solved_expr_word"
    const val ARITH_9_WORD_PROBLEMS = "arith_09_word_problems"
    const val ARITH_10_MISSING_DIGITS = "arith_10_missing_digits"
    const val ARITH_11_NUMBER_LINE = "arith_11_number_line"
    const val ARITH_12_FRACTIONS = "arith_12_fractions"

    const val GEOM_1_DIAGONALS = "geom_01_diagonals"
    const val GEOM_2_TRIANGLES = "geom_02_triangles"
    const val GEOM_3_QUADRILATERALS = "geom_03_quadrilaterals"
    const val GEOM_4_AREA_PERIMETER = "geom_04_area_perimeter"
    const val GEOM_5_UNITS = "geom_05_units"

    val allTopics: List<StationTopic> = listOf(
        // === עיר המספרים (חשבון - 12 תחנות) ===
        StationTopic(
            id = ARITH_1_DIGIT_VALUE,
            stationNumber = 1,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "ערך ספרה במספר",
            shortDescription = "זיהוי הערך של ספרה מודגשת במספרים עד עשרות אלפים",
            iconEmoji = "🔢",
            defaultInteraction = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            aiPromptGuidelines = "שאלות על ערך ספרה במספר רב-ספרתי (4 עד 5 ספרות, למשל 4,582 או 18,340). equation_ltr יהיה המספר עם פסיק אלפים, ובשאלה ציין איזו ספרה מודגשת ומה ערכה."
        ),
        StationTopic(
            id = ARITH_2_WORD_TO_DIGITS,
            stationNumber = 2,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "כתיבת מספר בספרות",
            shortDescription = "המרת מספרים הכתובים במילים למספרים בספרות",
            iconEmoji = "✍️",
            defaultInteraction = InteractionType.MULTIPLE_CHOICE,
            aiPromptGuidelines = "המרת מספר הכתוב במילים בעברית תקנית למספר בספרות (למשל 'שלושת אלפים ושבעים וארבע' -> '3,074'), כולל אפסים שומרי מקום."
        ),
        StationTopic(
            id = ARITH_3_INEQUALITIES,
            stationNumber = 3,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "השלמת אי-שוויונים",
            shortDescription = "השוואת מספרים וביטויים (<, >, =) והשלמת ספרה חסרה",
            iconEmoji = "⚖️",
            defaultInteraction = InteractionType.INEQUALITY_BUILDER,
            aiPromptGuidelines = "אי-שוויונים בין מספרים או ביטויים לבחירת <, >, = (האפשרויות יהיו '<', '>', '=') או השלמת ספרה חסרה כמו '3,_45 > 3,645'."
        ),
        StationTopic(
            id = ARITH_4_DECIMAL_STRUCTURE,
            stationNumber = 4,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "מבנה עשרוני – בניית מספר",
            shortDescription = "הרכבת מספר מקבוצות של אלפים, מאות, עשרות ויחידות",
            iconEmoji = "🧱",
            defaultInteraction = InteractionType.DECIMAL_BLOCKS_BUILDER,
            aiPromptGuidelines = "הרכבת מספר מקבוצות של אלפים, מאות, עשרות ויחידות (למשל 4 אלפים, 3 מאות, 12 עשרות ו-5 יחידות)."
        ),
        StationTopic(
            id = ARITH_5_VERTICAL_OPS,
            stationNumber = 5,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "פעולות חשבון במאונך",
            shortDescription = "חיבור, חיסור וכפל במאונך עם המרה ופריטה בטורים",
            iconEmoji = "🧮",
            defaultInteraction = InteractionType.VERTICAL_MATH_GRID,
            aiPromptGuidelines = "תרגילי חיבור, חיסור וכפל במספרים רב-ספרתיים המתאימים לפתרון במאונך בכיתה ד', עם המרה/פריטה. equation_ltr בפורמט כמו '348 + 275' או '604 - 238' או '126 × 4'."
        ),
        StationTopic(
            id = ARITH_6_ORDER_OF_OPS,
            stationNumber = 6,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "סדר פעולות חשבון",
            shortDescription = "כפל וחילוק קודמים לחיבור וחיסור, וסוגריים תחילה",
            iconEmoji = "🚦",
            defaultInteraction = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            aiPromptGuidelines = "תרגילי סדר פעולות חשבון לכיתה ד' (חיבור, חיסור, כפל, חילוק וסוגריים, למשל '20 - 3 × 4' או '(15 + 5) ÷ 4')."
        ),
        StationTopic(
            id = ARITH_7_EQUATIONS,
            stationNumber = 7,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "השלמת משוואות",
            shortDescription = "מציאת המספר החסר במשוואות עם ביטויים משני הצדדים",
            iconEmoji = "🧩",
            defaultInteraction = InteractionType.MULTIPLE_CHOICE,
            aiPromptGuidelines = "משוואות עם נעלם משני הצדדים של סימן השוויון, למשל '___ + 15 = 40 - 10' או '6 × ___ = 18 + 18'."
        ),
        StationTopic(
            id = ARITH_8_SOLVED_EXPR_WORD,
            stationNumber = 8,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "בעיה מתרגיל פתור",
            shortDescription = "פתרון בעיה מילולית או תרגיל קרוב בעזרת תרגיל פתור נתון",
            iconEmoji = "💡",
            defaultInteraction = InteractionType.MULTIPLE_CHOICE,
            aiPromptGuidelines = "הצג ב-equation_ltr תרגיל פתור (למשל '12 × 5 = 60' או '24 × 15 = 360') ובשאלה בקש לפתור בעיה מילולית הנגזרת ממנו או להתאים לו בעיה מילולית נכונה."
        ),
        StationTopic(
            id = ARITH_9_WORD_PROBLEMS,
            stationNumber = 9,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "בעיות מילוליות",
            shortDescription = "סיפורים מהיומיום בשני שלבים: בחירת התרגיל וחישוב התשובה",
            iconEmoji = "📖",
            defaultInteraction = InteractionType.TWO_STEP_WORD_PROBLEM,
            aiPromptGuidelines = "בעיות מילוליות יומיומיות מהנות ומגוונות לילדי כיתה ד' (טיול, ספרייה, חוג כדורסל, אפייה, משחקי קופסה). כלול תרגיל מתאים ותשובה מספרית."
        ),
        StationTopic(
            id = ARITH_10_MISSING_DIGITS,
            stationNumber = 10,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "השלמת ספרות בתרגיל",
            shortDescription = "גילוי ספרות ומספרים חסרים בתרגילי חשבון ובמאונך",
            iconEmoji = "🔍",
            defaultInteraction = InteractionType.MULTIPLE_CHOICE,
            aiPromptGuidelines = "תרגילים שבהם חסרה ספרה בתוך מספר (למשל '4_3 + 125 = 598' או '72_ - 314 = 415') ועל התלמיד לגלות מהי הספרה החסרה."
        ),
        StationTopic(
            id = ARITH_11_NUMBER_LINE,
            stationNumber = 11,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "ישר המספרים",
            shortDescription = "מיקום מדויק של מספרים וזיהוי קפיצות על ציר המספרים",
            iconEmoji = "📏",
            defaultInteraction = InteractionType.NUMBER_LINE,
            aiPromptGuidelines = "שאלות על ישר המספרים לכיתה ד' (קפיצות שוות של 10, 25, 50, 100 או 250, מציאת מספר המסומן בחץ או אמצע קטע)."
        ),
        StationTopic(
            id = ARITH_12_FRACTIONS,
            stationNumber = 12,
            kingdom = Kingdom.CITY_OF_NUMBERS,
            titleHebrew = "השבר הפשוט",
            shortDescription = "מונה ומכנה, התאמה לשרטוט, השוואת שברים ושברים השווים לחצי",
            iconEmoji = "🍕",
            defaultInteraction = InteractionType.FRACTION_VISUAL,
            aiPromptGuidelines = "שאלות על השבר הפשוט לכיתה ד': מונה ומכנה כחלק משלם, השוואת שברים (עם מכנה זהה או מונה זהה), וזיהוי שברים השווים ל-1/2 (כמו 3/6, 4/8, 5/10)."
        ),

        // === עמק הצורות (הנדסה - 5 תחנות) ===
        StationTopic(
            id = GEOM_1_DIAGONALS,
            stationNumber = 1,
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            titleHebrew = "אלכסונים במצולעים",
            shortDescription = "מתיחת אלכסונים בין קודקודים שאינם סמוכים וספירתם",
            iconEmoji = "🔷",
            defaultInteraction = InteractionType.POLYGON_DIAGONALS,
            aiPromptGuidelines = "שאלות על אלכסונים במצולעים (משולש, מרובע, מחומש, משושה): הגדרה (קטע המחבר שני קודקודים שאינם סמוכים), כמה אלכסונים יוצאים מקודקוד אחד וכמה סך הכל."
        ),
        StationTopic(
            id = GEOM_2_TRIANGLES,
            stationNumber = 2,
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            titleHebrew = "סוגי משולשים",
            shortDescription = "מיון משולשים לפי זוויות (ישר, חד, קהה) ולפי צלעות",
            iconEmoji = "🔺",
            defaultInteraction = InteractionType.GEOMETRY_SHAPE_VISUAL,
            aiPromptGuidelines = "מיון משולשים לפי זוויות (ישר-זווית, חד-זווית, קהה-זווית) ולפי צלעות (שווה-צלעות, שווה-שוקיים, שונה-צלעות) ושילוב ביניהם."
        ),
        StationTopic(
            id = GEOM_3_QUADRILATERALS,
            stationNumber = 3,
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            titleHebrew = "משפחת המרובעים",
            shortDescription = "משחק 'מי אני?' ואמת/שקר על ריבוע, מלבן, מעוין, מקבילית, טרפז ודלתון",
            iconEmoji = "💠",
            defaultInteraction = InteractionType.GEOMETRY_SHAPE_VISUAL,
            aiPromptGuidelines = "חידות 'מי אני?' או אמת/שקר על תכונות המרובעים: ריבוע, מלבן, מעוין, מקבילית, טרפז ודלתון (צלעות נגדיות מקבילות/שוות, זוויות ישרות)."
        ),
        StationTopic(
            id = GEOM_4_AREA_PERIMETER,
            stationNumber = 4,
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            titleHebrew = "שטח והיקף מלבן",
            shortDescription = "הבחנה ויזואלית בין גדר מסביב (היקף) לריצוף באריחים (שטח)",
            iconEmoji = "🟩",
            defaultInteraction = InteractionType.GEOMETRY_SHAPE_VISUAL,
            aiPromptGuidelines = "חישוב שטח והיקף של מלבן וריבוע (כולל מציאת צלע חסרה מתוך היקף או שטח נתון), והבחנה בין היקף (סכום הצלעות) לשטח (אורך כפול רוחב)."
        ),
        StationTopic(
            id = GEOM_5_UNITS,
            stationNumber = 5,
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            titleHebrew = "יחידות מידה לאורך",
            shortDescription = "התאמת עצמים והמרות בין מ\"מ, ס\"מ, מטר וק\"מ",
            iconEmoji = "📐",
            defaultInteraction = InteractionType.MULTIPLE_CHOICE,
            aiPromptGuidelines = "התאמת יחידות מידה (מ\"מ, ס\"מ, מטר, ק\"מ) לעצמים או מרחקים במציאות והמרות בסיסיות (1 ס\"מ = 10 מ\"מ, 1 מ' = 100 ס\"מ, 1 ק\"מ = 1,000 מ')."
        )
    )

    val arithmeticTopics: List<StationTopic> =
        allTopics.filter { it.kingdom == Kingdom.CITY_OF_NUMBERS }

    val geometryTopics: List<StationTopic> =
        allTopics.filter { it.kingdom == Kingdom.VALLEY_OF_SHAPES }

    fun getById(topicId: String): StationTopic =
        allTopics.firstOrNull { it.id == topicId } ?: allTopics.first()
}
