package com.heshbon.mivdak.data.seed

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog

object GeometrySeedBank {

    fun buildQuestions(): List<MathQuestion> = listOf(
        // ==========================================
        // הנדסה תחנה 1: אלכסונים במצולעים
        // ==========================================
        MathQuestion(
            id = "seed_g01_1",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "מתחו את כל האלכסונים האפשריים במרובע (לחצו על זוגות קודקודים שאינם סמוכים). כמה אלכסונים יש במרובע בסך הכל?",
            equationLtr = "",
            options = listOf("2", "4", "1", "0"),
            correctAnswer = "2",
            explanationHebrew = "אלכסון מחבר שני קודקודים שאינם סמוכים. במרובע יש 4 קודקודים וניתן למתוח בו בדיוק 2 אלכסונים שחוצים זה את זה.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 4, polygonNameHebrew = "מרובע", diagonalMode = "DRAW_ALL")
        ),
        MathQuestion(
            id = "seed_g01_2",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "מתחו את כל האלכסונים במחומש! כמה אלכסונים יש במחומש בסך הכל (צורת כוכב בפנים)?",
            equationLtr = "",
            options = listOf("5", "2", "4", "10"),
            correctAnswer = "5",
            explanationHebrew = "במחומש מכל קודקוד יוצאים 2 אלכסונים, וכאשר מותחים את כל האלכסונים במחומש מתקבל כוכב בן 5 אלכסונים!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 5, polygonNameHebrew = "מחומש", diagonalMode = "DRAW_ALL")
        ),
        MathQuestion(
            id = "seed_g01_3",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "נסו לחבר קודקודים במשולש שלפניכם. כמה אלכסונים יש במשולש?",
            equationLtr = "",
            options = listOf("0", "3", "1", "2"),
            correctAnswer = "0",
            explanationHebrew = "במשולש כל שני קודקודים הם סמוכים זה לזה ומחוברים בצלע! לכן במשולש אין אף אלכסון (0 אלכסונים).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 3, polygonNameHebrew = "משולש", diagonalMode = "DRAW_ALL")
        ),
        MathQuestion(
            id = "seed_g01_4",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במשושה (6 קודקודים), מתחו את כל האלכסונים. כמה אלכסונים יש במשושה בסך הכל?",
            equationLtr = "",
            options = listOf("9", "6", "3", "12"),
            correctAnswer = "9",
            explanationHebrew = "במשושה מכל אחד מ-6 הקודקודים יוצאים 3 אלכסונים. מכיוון שכל אלכסון נספר משני קצותיו: (6 × 3) ÷ 2 = 9 אלכסונים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 6, polygonNameHebrew = "משושה", diagonalMode = "DRAW_ALL")
        ),
        MathQuestion(
            id = "seed_g01_5",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במרובע שלפניכם, בחרו קודקוד אחד ומתחו ממנו אלכסון. כמה אלכסונים יוצאים מקודקוד אחד בלבד במרובע?",
            equationLtr = "",
            options = listOf("1", "2", "3", "0"),
            correctAnswer = "1",
            explanationHebrew = "במרובע יש 4 קודקודים: הקודקוד עצמו ו-2 שכניו הצמודים אינם יוצרים אלכסון, ולכן נותר קודקוד נגדי אחד בלבד (4 - 3 = 1).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 4, polygonNameHebrew = "מרובע", diagonalMode = "FROM_ONE_VERTEX")
        ),
        MathQuestion(
            id = "seed_g01_6",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במחומש (5 קודקודים), כמה אלכסונים יוצאים מקודקוד אחד בלבד?",
            equationLtr = "",
            options = listOf("2", "5", "3", "4"),
            correctAnswer = "2",
            explanationHebrew = "מקודקוד אחד במחומש אי-אפשר למתוח אלכסון לעצמו או ל-2 הקודקודים הסמוכים לו, ולכן יוצאים ממנו 5 - 3 = 2 אלכסונים.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 5, polygonNameHebrew = "מחומש", diagonalMode = "FROM_ONE_VERTEX")
        ),
        MathQuestion(
            id = "seed_g01_7",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במשושה (6 קודקודים), כמה אלכסונים יוצאים מקודקוד אחד בלבד?",
            equationLtr = "",
            options = listOf("3", "6", "9", "2"),
            correctAnswer = "3",
            explanationHebrew = "במצולע בן 6 קודקודים, מקודקוד אחד יוצאים 6 - 3 = 3 אלכסונים.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 6, polygonNameHebrew = "משושה", diagonalMode = "FROM_ONE_VERTEX")
        ),
        MathQuestion(
            id = "seed_g01_8",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במשובע (7 קודקודים), כמה אלכסונים יוצאים מקודקוד אחד בלבד?",
            equationLtr = "",
            options = listOf("4", "7", "5", "3"),
            correctAnswer = "4",
            explanationHebrew = "במשובע יש 7 קודקודים. נוריד את הקודקוד עצמו ואת שני שכניו: 7 - 3 = 4 אלכסונים מקודקוד אחד.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 7, polygonNameHebrew = "משובע", diagonalMode = "FROM_ONE_VERTEX")
        ),
        MathQuestion(
            id = "seed_g01_9",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "מתחו ובדקו במשובע (7 קודקודים): כמה אלכסונים יש במשובע בסך הכל?",
            equationLtr = "",
            options = listOf("14", "7", "12", "21"),
            correctAnswer = "14",
            explanationHebrew = "מכל אחד מ-7 הקודקודים יוצאים 4 אלכסונים, וכל אלכסון נספר פעמיים: (7 × 4) ÷ 2 = 14 אלכסונים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 7, polygonNameHebrew = "משובע", diagonalMode = "DRAW_ALL")
        ),
        MathQuestion(
            id = "seed_g01_10",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "במתומן (8 קודקודים), כמה אלכסונים יוצאים מקודקוד אחד בלבד?",
            equationLtr = "",
            options = listOf("5", "8", "6", "4"),
            correctAnswer = "5",
            explanationHebrew = "במתומן 8 קודקודים, ולכן מקודקוד אחד יוצאים 8 - 3 = 5 אלכסונים.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 8, polygonNameHebrew = "מתומן", diagonalMode = "FROM_ONE_VERTEX")
        ),
        MathQuestion(
            id = "seed_g01_11",
            topicId = TopicCatalog.GEOM_1_DIAGONALS,
            questionText = "אתגר אלופים: כמה אלכסונים יש במתומן (8 קודקודים) בסך הכל?",
            equationLtr = "",
            options = listOf("20", "16", "8", "24"),
            correctAnswer = "20",
            explanationHebrew = "במתומן מכל אחד מ-8 הקודקודים יוצאים 5 אלכסונים. נחלק ב-2 ונקבל: (8 × 5) ÷ 2 = 20 אלכסונים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.POLYGON_DIAGONALS,
            payload = InteractivePayload(polygonSides = 8, polygonNameHebrew = "מתומן", diagonalMode = "DRAW_ALL")
        ),

        // ==========================================
        // הנדסה תחנה 2: סוגי משולשים
        // ==========================================
        MathQuestion(
            id = "seed_g02_1",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "התבוננו בסימונים שעל המשולש (זווית ישרה ∟ ושתי צלעות שוות מסומנות בקו). איזה משולש זה?",
            equationLtr = "",
            options = listOf(
                "ישר-זווית ושווה-שוקיים",
                "ישר-זווית ושווה-צלעות",
                "חד-זווית ושווה-שוקיים",
                "קהה-זווית ושונה-צלעות"
            ),
            correctAnswer = "ישר-זווית ושווה-שוקיים",
            explanationHebrew = "הריבוע הקטן בקודקוד מסמן זווית ישרה (90°), ושני קווי השוויון על הניצבים מסמנים שתי צלעות שוות -> משולש ישר-זווית ושווה-שוקיים!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_RIGHT_ISO")
        ),
        MathQuestion(
            id = "seed_g02_2",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "כל שלוש הצלעות במשולש שלפניכם מסומנות כשוות באורכן. מהו סוג המשולש לפי צלעות ולפי זוויות?",
            equationLtr = "",
            options = listOf(
                "שווה-צלעות וחד-זווית",
                "שווה-צלעות וישר-זווית",
                "שונה-צלעות וחד-זווית",
                "שווה-צלעות וקהה-זווית"
            ),
            correctAnswer = "שווה-צלעות וחד-זווית",
            explanationHebrew = "משולש שכל 3 צלעותיו שוות הוא משולש שווה-צלעות, וכל זוויותיו שוות ל-60° (חדות), ולכן הוא תמיד גם חד-זווית!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_ACUTE_EQUILATERAL")
        ),
        MathQuestion(
            id = "seed_g02_3",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "במשולש שלפניכם זווית אחת רחבה מ-90° וכל צלע באורך שונה. כיצד נמיין אותו?",
            equationLtr = "",
            options = listOf(
                "קהה-זווית ושונה-צלעות",
                "חד-זווית ושונה-צלעות",
                "ישר-זווית ושונה-צלעות",
                "קהה-זווית ושווה-צלעות"
            ),
            correctAnswer = "קהה-זווית ושונה-צלעות",
            explanationHebrew = "זווית הגדולה מ-90° נקראת זווית קהה, ומכיוון שאין צלעות שוות המשולש הוא קהה-זווית ושונה-צלעות.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_OBTUSE_SCALENE")
        ),
        MathQuestion(
            id = "seed_g02_4",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "חשיבה הנדסית: האם יכול להיות בעולם משולש שהוא גם שווה-צלעות וגם ישר-זווית?",
            equationLtr = "",
            options = listOf(
                "לא, כי במשולש שווה-צלעות כל הזוויות חדות (60°)",
                "כן, אם כל הצלעות באורך 90 ס\"מ",
                "כן, כל ריבוע הוא משולש כזה",
                "רק במשולש גדול מאוד"
            ),
            correctAnswer = "לא, כי במשולש שווה-צלעות כל הזוויות חדות (60°)",
            explanationHebrew = "במשולש שווה-צלעות שלוש הזוויות שוות תמיד זו לזו (60° כל אחת), ולכן אי-אפשר שתהיה בו זווית ישרה של 90°!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_ACUTE_EQUILATERAL")
        ),
        MathQuestion(
            id = "seed_g02_5",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "במשולש שלפניכם מסומנת זווית ישרה (90°), וכל שלוש הצלעות באורכים שונים. איזה משולש זה?",
            equationLtr = "",
            options = listOf(
                "ישר-זווית ושונה-צלעות",
                "ישר-זווית ושווה-שוקיים",
                "חד-זווית ושונה-צלעות",
                "קהה-זווית ושונה-צלעות"
            ),
            correctAnswer = "ישר-זווית ושונה-צלעות",
            explanationHebrew = "יש בו זווית ישרה אחת (90°) ואף זוג צלעות אינו שווה -> משולש ישר-זווית ושונה-צלעות.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_RIGHT_SCALENE")
        ),
        MathQuestion(
            id = "seed_g02_6",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "למשולש שלפניכם שתי שוקיים שוות וכל שלוש הזוויות שלו קטנות מ-90°. כיצד נקרא לו?",
            equationLtr = "",
            options = listOf(
                "חד-זווית ושווה-שוקיים",
                "ישר-זווית ושווה-שוקיים",
                "קהה-זווית ושווה-שוקיים",
                "חד-זווית ושונה-צלעות"
            ),
            correctAnswer = "חד-זווית ושווה-שוקיים",
            explanationHebrew = "כל שלוש הזוויות חדות (קטנות מ-90°) ושתי השוקיים שוות באורכן -> חד-זווית ושווה-שוקיים!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_ACUTE_ISO")
        ),
        MathQuestion(
            id = "seed_g02_7",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "כמה זוויות קהות (גדולות מ-90°) יכולות להיות במשולש אחד לכל היותר?",
            equationLtr = "",
            options = listOf(
                "זווית קהה אחת בלבד",
                "שתי זוויות קהות",
                "שלוש זוויות קהות",
                "אף פעם לא יכולה להיות זווית קהה"
            ),
            correctAnswer = "זווית קהה אחת בלבד",
            explanationHebrew = "סכום הזוויות במשולש הוא 180°, ולכן אם יש זווית אחת הגדולה מ-90°, שתי הזוויות האחרות חייבות להיות חדות!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_OBTUSE_SCALENE")
        ),
        MathQuestion(
            id = "seed_g02_8",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "כמה זוויות ישרות (90°) יכולות להיות במשולש אחד לכל היותר?",
            equationLtr = "",
            options = listOf(
                "זווית ישרה אחת בלבד",
                "שתי זוויות ישרות",
                "שלוש זוויות ישרות",
                "אפס זוויות ישרות"
            ),
            correctAnswer = "זווית ישרה אחת בלבד",
            explanationHebrew = "שתי זוויות ישרות כבר שוות ל-180° ולא ייסגרו למשולש, לכן במשולש יכולה להיות לכל היותר זווית ישרה אחת!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_RIGHT_SCALENE")
        ),
        MathQuestion(
            id = "seed_g02_9",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "אילו אורכי צלעות מתאימים למשולש שווה-שוקיים (שאינו שווה-צלעות)?",
            equationLtr = "",
            options = listOf(
                "7 ס\"מ, 7 ס\"מ, 4 ס\"מ",
                "5 ס\"מ, 6 ס\"מ, 7 ס\"מ",
                "8 ס\"מ, 8 ס\"מ, 8 ס\"מ",
                "3 ס\"מ, 4 ס\"מ, 5 ס\"מ"
            ),
            correctAnswer = "7 ס\"מ, 7 ס\"מ, 4 ס\"מ",
            explanationHebrew = "במשולש שווה-שוקיים שתי צלעות שוות באורכן (7 ס\"מ ו-7 ס\"מ), והבסיס באורך שלישי (4 ס\"מ).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_ACUTE_ISO")
        ),
        MathQuestion(
            id = "seed_g02_10",
            topicId = TopicCatalog.GEOM_2_TRIANGLES,
            questionText = "היקפו של משולש שווה-צלעות הוא 24 ס\"מ. מהו אורך כל אחת מצלעותיו?",
            equationLtr = "24 ÷ 3 = ?",
            options = listOf("8 ס\"מ", "6 ס\"מ", "12 ס\"מ", "9 ס\"מ"),
            correctAnswer = "8 ס\"מ",
            explanationHebrew = "במשולש שווה-צלעות כל 3 הצלעות שוות באורכן, ולכן נחלק את ההיקף ב-3: 24 ÷ 3 = 8 ס\"מ!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "TRI_ACUTE_EQUILATERAL")
        ),

        // ==========================================
        // הנדסה תחנה 3: משפחת המרובעים – תכונות
        // ==========================================
        MathQuestion(
            id = "seed_g03_1",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"כל 4 הצלעות שלי שוות זו לזו, הצלעות הנגדיות שלי מקבילות, אבל הזוויות שלי אינן ישרות!\"",
            equationLtr = "",
            options = listOf("מעוין", "מלבן", "טרפז", "דלתון"),
            correctAnswer = "מעוין",
            explanationHebrew = "למעוין 4 צלעות שוות ו-2 זוגות של צלעות נגדיות מקבילות (כאשר הזוויות ישרות הוא הופך גם לריבוע).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_RHOMBUS")
        ),
        MathQuestion(
            id = "seed_g03_2",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"יש לי רק זוג אחד בלבד של צלעות מקבילות!\"",
            equationLtr = "",
            options = listOf("טרפז", "מקבילית", "מלבן", "ריבוע"),
            correctAnswer = "טרפז",
            explanationHebrew = "טרפז הוא מרובע שיש לו זוג אחד בלבד של צלעות מקבילות (בניגוד למקבילית, מלבן, מעוין וריבוע שלהם 2 זוגות מקבילים).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_TRAPEZOID")
        ),
        MathQuestion(
            id = "seed_g03_3",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"כל 4 הזוויות שלי ישרות (90°), וגם כל 4 הצלעות שלי שוות באורכן!\"",
            equationLtr = "",
            options = listOf("ריבוע", "מעוין שאינו ריבוע", "מקבילית", "דלתון"),
            correctAnswer = "ריבוע",
            explanationHebrew = "הריבוע משלב את כל התכונות יחד: גם 4 זוויות ישרות (כמו מלבן) וגם 4 צלעות שוות (כמו מעוין)!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_SQUARE")
        ),
        MathQuestion(
            id = "seed_g03_4",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "אמת או שקר: \"כל ריבוע הוא גם מלבן וגם מעוין.\"",
            equationLtr = "",
            options = listOf(
                "אמת! יש לו 4 זוויות ישרות ו-4 צלעות שוות",
                "שקר, ריבוע הוא צורה נפרדת לגמרי"
            ),
            correctAnswer = "אמת! יש לו 4 זוויות ישרות ו-4 צלעות שוות",
            explanationHebrew = "מלבן מוגדר כמרובע שכל זוויותיו ישרות, ומעוין מוגדר כמרובע שכל צלעותיו שוות. לריבוע יש את שתי התכונות ולכן הוא גם מלבן וגם מעוין!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_SQUARE")
        ),
        MathQuestion(
            id = "seed_g03_5",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"אני מרובע המורכב משני משולשים שווי-שוקיים בעלי בסיס משותף (שני זוגות של צלעות סמוכות שוות).\"",
            equationLtr = "",
            options = listOf("דלתון", "טרפז", "מקבילית", "מלבן"),
            correctAnswer = "דלתון",
            explanationHebrew = "בדלתון יש שני זוגות של צלעות סמוכות השוות זו לזו!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_KITE")
        ),
        MathQuestion(
            id = "seed_g03_6",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"כל 4 הזוויות שלי ישרות (90°), הצלעות הנגדיות שלי שוות ומקבילות, אך הצלעות הסמוכות אינן שוות!\"",
            equationLtr = "",
            options = listOf("מלבן", "מעוין", "טרפז", "דלתון"),
            correctAnswer = "מלבן",
            explanationHebrew = "במלבן כל 4 הזוויות ישרות והצלעות הנגדיות שוות ומקבילות זו לזו.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_RECTANGLE")
        ),
        MathQuestion(
            id = "seed_g03_7",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "מי אני? \"יש לי שני זוגות של צלעות נגדיות מקבילות ושוות, אך הזוויות שלי אינן ישרות ולא כל 4 הצלעות שוות.\"",
            equationLtr = "",
            options = listOf("מקבילית", "טרפז", "מלבן", "ריבוע"),
            correctAnswer = "מקבילית",
            explanationHebrew = "במקבילית כל זוג צלעות נגדיות הן מקבילות ושוות באורכן!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_PARALLELOGRAM")
        ),
        MathQuestion(
            id = "seed_g03_8",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "אמת או שקר: \"כל מלבן הוא גם מקבילית.\"",
            equationLtr = "",
            options = listOf(
                "אמת! יש לו שני זוגות של צלעות נגדיות מקבילות",
                "שקר, למלבן אין צלעות מקבילות"
            ),
            correctAnswer = "אמת! יש לו שני זוגות של צלעות נגדיות מקבילות",
            explanationHebrew = "מקבילית היא כל מרובע שיש לו 2 זוגות של צלעות נגדיות מקבילות. למלבן יש תכונה זו (ובנוסף זוויות ישרות), לכן כל מלבן הוא מקבילית!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_RECTANGLE")
        ),
        MathQuestion(
            id = "seed_g03_9",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "אמת או שקר: \"כל מעוין הוא בהכרח גם ריבוע.\"",
            equationLtr = "",
            options = listOf(
                "שקר, במעוין הזוויות לא חייבות להיות ישרות",
                "אמת, כי לכל מעוין יש 4 זוויות ישרות"
            ),
            correctAnswer = "שקר, במעוין הזוויות לא חייבות להיות ישרות",
            explanationHebrew = "ריבוע דורש גם 4 צלעות שוות וגם 4 זוויות ישרות. מעוין שזוויותיו אינן ישרות אינו ריבוע!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_RHOMBUS")
        ),
        MathQuestion(
            id = "seed_g03_10",
            topicId = TopicCatalog.GEOM_3_QUADRILATERALS,
            questionText = "לכמה מהמרובעים הבאים יש שני זוגות של צלעות נגדיות מקבילות: ריבוע, מלבן, מעוין, מקבילית?",
            equationLtr = "",
            options = listOf(
                "לכל 4 המרובעים ברשימה",
                "רק למקבילית בלבד",
                "רק לריבוע ולמלבן",
                "רק למעוין ולמקבילית"
            ),
            correctAnswer = "לכל 4 המרובעים ברשימה",
            explanationHebrew = "ריבוע, מלבן ומעוין הם כולם מקרים מיוחדים במשפחת המקביליות – לכולם 2 זוגות של צלעות נגדיות מקבילות!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "QUAD_PARALLELOGRAM")
        ),

        // ==========================================
        // הנדסה תחנה 4: שטח והיקף מלבן
        // ==========================================
        MathQuestion(
            id = "seed_g04_1",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "רוצים להקים גדר מסביב לגינה מלבנית שאורכה 6 מ' ורוחבה 4 מ' (המסגרת המודגשת). מהו היקף הגינה?",
            equationLtr = "6 + 4 + 6 + 4 = ?",
            options = listOf("20 מ'", "24 מ'", "10 מ'", "16 מ'"),
            correctAnswer = "20 מ'",
            explanationHebrew = "היקף הוא אורך המסגרת (הגדר) מסביב לכל 4 הצלעות של המלבן: 6 + 4 + 6 + 4 = 20 מ' (או 2×6 + 2×4 = 20).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = 6, rectHeight = 4, unitLabel = "מ'")
        ),
        MathQuestion(
            id = "seed_g04_2",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "כעת מרצפים את אותה הגינה (אורך 6 מ' ורוחב 4 מ') באריחים ריבועיים. מהו שטח המלבן?",
            equationLtr = "6 × 4 = ?",
            options = listOf("24 מ\"ר", "20 מ\"ר", "10 מ\"ר", "12 מ\"ר"),
            correctAnswer = "24 מ\"ר",
            explanationHebrew = "שטח הוא כמות הריבועים המרצפים את פנים המלבן: 4 שורות של 6 אריחים -> אורך × רוחב = 6 × 4 = 24 מ\"ר!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = 6, rectHeight = 4, unitLabel = "מ'")
        ),
        MathQuestion(
            id = "seed_g04_3",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "חדר מלבני אורכו 8 מ' ורוחבו 5 מ'. מהו שטח החדר?",
            equationLtr = "8 × 5 = ?",
            options = listOf("40 מ\"ר", "26 מ\"ר", "13 מ\"ר", "45 מ\"ר"),
            correctAnswer = "40 מ\"ר",
            explanationHebrew = "שטח מלבן שווה לאורך כפול רוחב: 8 × 5 = 40 מ\"ר.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = 8, rectHeight = 5, unitLabel = "מ'")
        ),
        MathQuestion(
            id = "seed_g04_4",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "היקפו של מלבן הוא 26 ס\"מ. אורך צלע אחת הוא 8 ס\"מ. מהו אורך הצלע הסמוכה לה?",
            equationLtr = "8 + ? + 8 + ? = 26",
            options = listOf("5 ס\"מ", "18 ס\"מ", "9 ס\"מ", "10 ס\"מ"),
            correctAnswer = "5 ס\"מ",
            explanationHebrew = "שתי הצלעות של 8 ס\"מ שוות יחד 8 + 8 = 16 ס\"מ. נחסר מההיקף: 26 - 16 = 10 ס\"מ לשתי הצלעות הנותרות, ולכן כל אחת היא 10 ÷ 2 = 5 ס\"מ!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = 8, rectHeight = 5, unitLabel = "ס\"מ")
        ),
        MathQuestion(
            id = "seed_g04_5",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "מלבן שאורכו 7 ס\"מ ורוחבו 3 ס\"מ מוקף במסגרת צבעונית. מהו אורך המסגרת (היקף המלבן)?",
            equationLtr = "7 + 3 + 7 + 3 = ?",
            options = listOf("20 ס\"מ", "21 ס\"מ", "10 ס\"מ", "17 ס\"מ"),
            correctAnswer = "20 ס\"מ",
            explanationHebrew = "היקף המלבן הוא סכום ארבע הצלעות: 7 + 3 + 7 + 3 = 20 ס\"מ.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = 7, rectHeight = 3, unitLabel = "ס\"מ")
        ),
        MathQuestion(
            id = "seed_g04_6",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "לוח מלבני שאורכו 9 ס\"מ ורוחבו 4 ס\"מ מחולק למשבצות של 1 סמ\"ר. מהו שטח הלוח?",
            equationLtr = "9 × 4 = ?",
            options = listOf("36 סמ\"ר", "26 סמ\"ר", "13 סמ\"ר", "32 סמ\"ר"),
            correctAnswer = "36 סמ\"ר",
            explanationHebrew = "שטח המלבן הוא אורך כפול רוחב: 9 × 4 = 36 סמ\"ר.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = 9, rectHeight = 4, unitLabel = "ס\"מ")
        ),
        MathQuestion(
            id = "seed_g04_7",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "שטיח בצורת ריבוע שאורך כל צלע שלו 5 מ'. מהו שטח השטיח?",
            equationLtr = "5 × 5 = ?",
            options = listOf("25 מ\"ר", "20 מ\"ר", "10 מ\"ר", "15 מ\"ר"),
            correctAnswer = "25 מ\"ר",
            explanationHebrew = "בריבוע האורך והרוחב שווים ל-5 מ', לכן השטח הוא 5 × 5 = 25 מ\"ר.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = 5, rectHeight = 5, unitLabel = "מ'")
        ),
        MathQuestion(
            id = "seed_g04_8",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "מהו ההיקף של ריבוע שאורך כל אחת מצלעותיו הוא 5 מ'?",
            equationLtr = "5 × 4 = ?",
            options = listOf("20 מ'", "25 מ'", "10 מ'", "15 מ'"),
            correctAnswer = "20 מ'",
            explanationHebrew = "לריבוע 4 צלעות שוות של 5 מ', לכן ההיקף הוא 5 + 5 + 5 + 5 = 20 מ'.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = 5, rectHeight = 5, unitLabel = "מ'")
        ),
        MathQuestion(
            id = "seed_g04_9",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "שטח מלבן הוא 42 סמ\"ר. אורכו של המלבן הוא 7 ס\"מ. מהו רוחב המלבן?",
            equationLtr = "7 × ? = 42",
            options = listOf("6 ס\"מ", "7 ס\"מ", "14 ס\"מ", "35 ס\"מ"),
            correctAnswer = "6 ס\"מ",
            explanationHebrew = "מכיוון ששטח הוא אורך × רוחב, נחלק את השטח באורך: 42 ÷ 7 = 6 ס\"מ!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = 7, rectHeight = 6, unitLabel = "ס\"מ")
        ),
        MathQuestion(
            id = "seed_g04_10",
            topicId = TopicCatalog.GEOM_4_AREA_PERIMETER,
            questionText = "מגרש משחקים מלבני אורכו 9 מ' ורוחבו 5 מ'. כמה מטרים ירוץ תלמיד שיקיף את המגרש פעם אחת?",
            equationLtr = "9 + 5 + 9 + 5 = ?",
            options = listOf("28 מ'", "45 מ'", "14 מ'", "23 מ'"),
            correctAnswer = "28 מ'",
            explanationHebrew = "הקפה שלמה מסביב למגרש היא ההיקף שלו: 9 + 5 + 9 + 5 = 28 מ'.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
            payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = 9, rectHeight = 5, unitLabel = "מ'")
        ),

        // ==========================================
        // הנדסה תחנה 5: יחידות מידה (מ"מ, ס"מ, מטר, ק"מ)
        // ==========================================
        MathQuestion(
            id = "seed_g05_1",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "באיזו יחידת מידה הכי הגיוני למדוד את המרחק בין תל אביב לחיפה?",
            equationLtr = "",
            options = listOf("קילומטר (ק\"מ)", "מטר (מ')", "סנטימטר (ס\"מ)", "מילימטר (מ\"מ)"),
            correctAnswer = "קילומטר (ק\"מ)",
            explanationHebrew = "מרחקים ארוכים בין ערים מודדים בקילומטרים (ק\"מ). קילומטר אחד שווה ל-1,000 מטרים!",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_g05_2",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "השלימו את ההמרה משמאל לימין: 3 מטרים שווים לכמה סנטימטרים?",
            equationLtr = "3 m = ___ cm",
            options = listOf("300", "30", "3,000", "3"),
            correctAnswer = "300",
            explanationHebrew = "בכל מטר אחד יש 100 סנטימטרים (1 מ' = 100 ס\"מ). לכן ב-3 מטרים יש 3 × 100 = 300 ס\"מ!",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_g05_3",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "באיזו יחידת מידה מתאים למדוד את עוביו של מטבע של 10 שקלים או ראש של עיפרון?",
            equationLtr = "",
            options = listOf("מילימטר (מ\"מ)", "מטר (מ')", "קילומטר (ק\"מ)", "קילוגרם"),
            correctAnswer = "מילימטר (מ\"מ)",
            explanationHebrew = "עצמים דקים וקטנים מאוד (פחות מסנטימטר) מודדים במילימטרים (מ\"מ). בסנטימטר אחד יש 10 מ\"מ.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_g05_4",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "כמה סנטימטרים יש ב-2 מטרים ו-45 סנטימטרים יחד?",
            equationLtr = "2 m + 45 cm = ___ cm",
            options = listOf("245", "2,045", "65", "2450"),
            correctAnswer = "245",
            explanationHebrew = "2 מטרים הם 200 ס\"מ. נוסיף 45 ס\"מ ונקבל 200 + 45 = 245 ס\"מ.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_g05_5",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "מסלול ריצה באורך 4 קילומטרים (ק\"מ) שווה לכמה מטרים?",
            equationLtr = "4 km = ___ m",
            options = listOf("4,000", "400", "40", "40,000"),
            correctAnswer = "4,000",
            explanationHebrew = "קילומטר אחד = 1,000 מטרים. לכן 4 ק\"מ = 4 × 1,000 = 4,000 מטרים!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_g05_6",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "מחק באורך 7 סנטימטרים (ס\"מ) – מהו אורכו במילימטרים (מ\"מ)?",
            equationLtr = "7 cm = ___ mm",
            options = listOf("70", "700", "7", "17"),
            correctAnswer = "70",
            explanationHebrew = "בסנטימטר אחד יש 10 מילימטרים (1 cm = 10 mm), ולכן ב-7 ס\"מ יש 7 × 10 = 70 מ\"מ.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_g05_7",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "באיזו יחידת מידה הכי הגיוני למדוד את אורכה של כיתת לימוד בבית הספר?",
            equationLtr = "",
            options = listOf("מטר (מ')", "קילומטר (ק\"מ)", "מילימטר (מ\"מ)", "טון"),
            correctAnswer = "מטר (מ')",
            explanationHebrew = "אורך של חדר או כיתה (למשל כ-8 מטרים) מודדים במטרים (מ').",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_g05_8",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "רוכב אופניים רכב מרחק של 5,000 מטרים. כמה קילומטרים רכב?",
            equationLtr = "5,000 m = ___ km",
            options = listOf("5", "50", "500", "15"),
            correctAnswer = "5",
            explanationHebrew = "כל 1,000 מטרים הם קילומטר אחד, ולכן 5,000 ÷ 1,000 = 5 ק\"מ.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_g05_9",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "מסרט מתנה באורך מטר אחד (1 מ') גזרו 35 ס\"מ. כמה סנטימטרים נשארו בסרט?",
            equationLtr = "1 m - 35 cm = ___ cm",
            options = listOf("65", "75", "650", "34"),
            correctAnswer = "65",
            explanationHebrew = "מטר אחד שווה 100 ס\"מ. נחסר 100 - 35 = 65 ס\"מ!",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_g05_10",
            topicId = TopicCatalog.GEOM_5_UNITS,
            questionText = "כמה מילימטרים יש ב-6 סנטימטרים ו-8 מילימטרים יחד?",
            equationLtr = "6 cm + 8 mm = ___ mm",
            options = listOf("68", "608", "14", "680"),
            correctAnswer = "68",
            explanationHebrew = "6 ס\"מ הם 60 מ\"מ, ועוד 8 מ\"מ נותנים 60 + 8 = 68 מ\"מ.",
            difficulty = Difficulty.CHALLENGING
        )
    )
}
