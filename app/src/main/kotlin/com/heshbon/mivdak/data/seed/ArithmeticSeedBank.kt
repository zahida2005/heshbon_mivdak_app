package com.heshbon.mivdak.data.seed

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog

object ArithmeticSeedBank {

    fun buildQuestions(): List<MathQuestion> = listOf(
        // ==========================================
        // תחנה 1: ערך ספרה במספר
        // ==========================================
        MathQuestion(
            id = "seed_a01_1",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 5 במספר שלפניכם?",
            equationLtr = "4,582",
            options = listOf("500", "5", "50", "5,000"),
            correctAnswer = "500",
            explanationHebrew = "במספר 4,582 הספרה 5 נמצאת במקום המאות (4 אלפים, 5 מאות, 8 עשרות ו-2 יחידות), ולכן ערכה הוא 500.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "5", targetNumber = 4582)
        ),
        MathQuestion(
            id = "seed_a01_2",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 7 במספר שלפניכם?",
            equationLtr = "17,309",
            options = listOf("7,000", "700", "70,000", "70"),
            correctAnswer = "7,000",
            explanationHebrew = "במספר 17,309 הספרה 7 נמצאת במקום האלפים, ולכן היא מייצגת 7 אלפים = 7,000.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "7", targetNumber = 17309)
        ),
        MathQuestion(
            id = "seed_a01_3",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 2 במספר שלפניכם?",
            equationLtr = "29,461",
            options = listOf("20,000", "2,000", "200", "2"),
            correctAnswer = "20,000",
            explanationHebrew = "במספר 29,461 הספרה 2 נמצאת במקום עשרות האלפים (2 עשרות אלפים), ולכן ערכה הוא 20,000.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "2", targetNumber = 29461)
        ),
        MathQuestion(
            id = "seed_a01_4",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 4 במספר שלפניכם?",
            equationLtr = "8,045",
            options = listOf("40", "400", "4", "4,000"),
            correctAnswer = "40",
            explanationHebrew = "הספרה 4 נמצאת במקום העשרות (4 עשרות), ולכן ערכה הוא 40.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "4", targetNumber = 8045)
        ),
        MathQuestion(
            id = "seed_a01_5",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 0 במספר שלפניכם?",
            equationLtr = "13,602",
            options = listOf("0", "10", "100", "1,000"),
            correctAnswer = "0",
            explanationHebrew = "הספרה 0 שומרת על מקום העשרות ומציינת שיש 0 עשרות, ולכן ערכה תמיד 0!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "0", targetNumber = 13602)
        ),

        // ==========================================
        // תחנה 2: כתיבת מספר בספרות
        // ==========================================
        MathQuestion(
            id = "seed_a02_1",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"שלושת אלפים ושבעים וארבע\"?",
            equationLtr = "?",
            options = listOf("3,074", "3,704", "3,740", "30,074"),
            correctAnswer = "3,074",
            explanationHebrew = "יש כאן 3 אלפים (3,000), אין מאות ולכן שמים 0 במקום המאות, 7 עשרות (70) ו-4 יחידות -> 3,074.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a02_2",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"חמישה עשר אלף ומאתיים ושמונה\"?",
            equationLtr = "?",
            options = listOf("15,208", "15,280", "15,028", "5,208"),
            correctAnswer = "15,208",
            explanationHebrew = "חמישה עשר אלף = 15,000, מאתיים = 200, אין עשרות (0 במקום העשרות), ושמונה יחידות = 8 -> יחד 15,208.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a02_3",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"תשעת אלפים ושתים עשרה\"?",
            equationLtr = "?",
            options = listOf("9,012", "9,120", "9,102", "90,012"),
            correctAnswer = "9,012",
            explanationHebrew = "תשעת אלפים = 9,000, אין מאות (0 במאות), ושתים עשרה = 12 (עשרת אחת ו-2 יחידות) -> 9,012.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a02_4",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"עשרים וארבעה אלף וחמש מאות\"?",
            equationLtr = "?",
            options = listOf("24,500", "24,050", "24,005", "42,500"),
            correctAnswer = "24,500",
            explanationHebrew = "עשרים וארבעה אלף = 24,000, ועוד חמש מאות = 500 -> סך הכל 24,500.",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a02_5",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"שמונת אלפים ושש\"?",
            equationLtr = "?",
            options = listOf("8,006", "8,060", "8,600", "806"),
            correctAnswer = "8,006",
            explanationHebrew = "8 אלפים, 0 מאות, 0 עשרות ו-6 יחידות – שני אפסים שומרי מקום במאות ובעשרות: 8,006.",
            difficulty = Difficulty.EASY
        ),

        // ==========================================
        // תחנה 3: השלמת אי-שוויונים
        // ==========================================
        MathQuestion(
            id = "seed_a03_1",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "בחרו את הסימן המתאים כדי לקבל פסוק אמת:",
            equationLtr = "4,890 [ ? ] 4,980",
            options = listOf("<", ">", "="),
            correctAnswer = "<",
            explanationHebrew = "בשני המספרים יש 4 אלפים, אך במקום המאות: 8 מאות קטן מ-9 מאות, ולכן 4,890 < 4,980.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "4,890", inequalityRight = "4,980", inequalityMode = "SIGN")
        ),
        MathQuestion(
            id = "seed_a03_2",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "חשבו או השוו ובחרו את הסימן המתאים בין שני הביטויים:",
            equationLtr = "2,500 + 300 [ ? ] 3,000 - 200",
            options = listOf("=", "<", ">"),
            correctAnswer = "=",
            explanationHebrew = "בצד שמאל: 2,500 + 300 = 2,800. בצד ימין: 3,000 - 200 = 2,800. שני הצדדים שווים!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "2,500 + 300", inequalityRight = "3,000 - 200", inequalityMode = "SIGN")
        ),
        MathQuestion(
            id = "seed_a03_3",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "איזו ספרה מתאימה במקום הקו כדי שהאי-שוויון יהיה נכון?",
            equationLtr = "3,_45 > 3,645",
            options = listOf("7", "6", "5", "4"),
            correctAnswer = "7",
            explanationHebrew = "האלפים, העשרות והיחידות זהים (3,_45 מול 3,645). כדי שהמספר השמאלי יהיה גדול יותר, ספרת המאות חייבת להיות גדולה מ-6 (למשל 7).",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "3,_45", inequalityRight = "3,645", inequalityMode = "DIGIT")
        ),
        MathQuestion(
            id = "seed_a03_4",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "איזו ספרה מתאימה במקום הקו כדי שהאי-שוויון יתקיים?",
            equationLtr = "5,4_2 < 5,412",
            options = listOf("0", "1", "2", "3"),
            correctAnswer = "0",
            explanationHebrew = "כדי ש-5,4_2 יהיה קטן מ-5,412, ספרת העשרות צריכה להיות קטנה מ-1. הספרה היחידה שקטנה מ-1 היא 0 (5,402 < 5,412).",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "5,4_2", inequalityRight = "5,412", inequalityMode = "DIGIT")
        ),
        MathQuestion(
            id = "seed_a03_5",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "בחרו את הסימן המתאים בין שני המספרים:",
            equationLtr = "12,050 [ ? ] 12,005",
            options = listOf(">", "<", "="),
            correctAnswer = ">",
            explanationHebrew = "ב-12,050 יש 5 עשרות (50), ואילו ב-12,005 יש 0 עשרות ו-5 יחידות בלבד. לכן 12,050 > 12,005.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "12,050", inequalityRight = "12,005", inequalityMode = "SIGN")
        ),

        // ==========================================
        // תחנה 4: מבנה עשרוני – בניית מספר
        // ==========================================
        MathQuestion(
            id = "seed_a04_1",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "הרכיבו בעזרת לבני המבנה העשרוני את המספר: 3 אלפים, 4 מאות, 2 עשרות ו-6 יחידות.",
            equationLtr = "3 × 1,000 + 4 × 100 + 2 × 10 + 6 × 1",
            options = listOf("3,426", "3,246", "4,326", "3,462"),
            correctAnswer = "3,426",
            explanationHebrew = "3 אלפים (3,000) + 4 מאות (400) + 2 עשרות (20) + 6 יחידות (6) יוצרים את המספר 3,426.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 3426)
        ),
        MathQuestion(
            id = "seed_a04_2",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר המורכב מ-5 אלפים, 0 מאות, 8 עשרות ו-3 יחידות:",
            equationLtr = "5 × 1,000 + 8 × 10 + 3 × 1",
            options = listOf("5,083", "5,803", "5,830", "583"),
            correctAnswer = "5,083",
            explanationHebrew = "5,000 + 80 + 3 = 5,083. מקום המאות ריק ולכן מופיע בו 0.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 5083)
        ),
        MathQuestion(
            id = "seed_a04_3",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "שימו לב להמרה! בנו את המספר השווה ל-2 אלפים, 13 מאות ו-5 יחידות:",
            equationLtr = "2 × 1,000 + 13 × 100 + 5 × 1",
            options = listOf("3,305", "2,135", "2,305", "3,035"),
            correctAnswer = "3,305",
            explanationHebrew = "13 מאות הן 1,300 (אלף אחד ו-3 מאות). נוסיף ל-2,000 ונקבל 3,300, ועוד 5 יחידות = 3,305!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 3305, extraHintGroups = "זכרו: 10 מאות = אלף אחד!")
        ),
        MathQuestion(
            id = "seed_a04_4",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר השווה ל-4 אלפים, 15 עשרות ו-7 יחידות:",
            equationLtr = "4 × 1,000 + 15 × 10 + 7 × 1",
            options = listOf("4,157", "4,057", "4,517", "5,507"),
            correctAnswer = "4,157",
            explanationHebrew = "15 עשרות הן 150 (מאה אחת ו-5 עשרות). יחד עם 4,000 ו-7 יחידות מקבלים 4,157.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 4157, extraHintGroups = "15 עשרות = מאה אחת ו-5 עשרות (150)")
        ),

        // ==========================================
        // תחנה 5: ארבע פעולות חשבון במאונך
        // ==========================================
        MathQuestion(
            id = "seed_a05_1",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיבור במאונך (היעזרו בתיבות הזיכרון מעל הטורים!):",
            equationLtr = "348 + 275",
            options = listOf("623", "513", "613", "523"),
            correctAnswer = "623",
            explanationHebrew = "אחדות: 8+5=13 (כותבים 3 וזוכרים 1 לעשרות). עשרות: 4+7+1=12 (כותבים 2 וזוכרים 1 למאות). מאות: 3+2+1=6 -> 623.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 348, verticalBottom = 275, verticalOp = "+")
        ),
        MathQuestion(
            id = "seed_a05_2",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיסור במאונך עם פריטה:",
            equationLtr = "604 - 238",
            options = listOf("366", "376", "434", "466"),
            correctAnswer = "366",
            explanationHebrew = "באחדות אי אפשר להחסיר 8 מ-4. פורטים מהמאות (6 מאות הופכות ל-5 מאות ו-10 עשרות, ומהן פורטים עשרת לאחדות: 14-8=6, בעשרות 9-3=6, במאות 5-2=3) -> 366.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 604, verticalBottom = 238, verticalOp = "-")
        ),
        MathQuestion(
            id = "seed_a05_3",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל הכפל במאונך:",
            equationLtr = "126 × 4",
            options = listOf("504", "484", "524", "404"),
            correctAnswer = "504",
            explanationHebrew = "אחדות: 6×4=24 (כותבים 4 וזוכרים 2). עשרות: 2×4=8 ועוד 2 שזכרנו = 10 (כותבים 0 וזוכרים 1). מאות: 1×4=4 ועוד 1 = 5 -> 504.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 126, verticalBottom = 4, verticalOp = "×")
        ),
        MathQuestion(
            id = "seed_a05_4",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיבור באלפים במאונך:",
            equationLtr = "1,467 + 2,854",
            options = listOf("4,321", "4,221", "3,321", "4,311"),
            correctAnswer = "4,321",
            explanationHebrew = "אחדות: 7+4=11 (1 וזוכרים 1). עשרות: 6+5+1=12 (2 וזוכרים 1). מאות: 4+8+1=13 (3 וזוכרים 1). אלפים: 1+2+1=4 -> 4,321.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 1467, verticalBottom = 2854, verticalOp = "+")
        ),
        MathQuestion(
            id = "seed_a05_5",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל הכפל במאונך:",
            equationLtr = "238 × 3",
            options = listOf("714", "694", "704", "614"),
            correctAnswer = "714",
            explanationHebrew = "8×3=24 (כותבים 4, זוכרים 2). 3×3=9 ועוד 2 = 11 (כותבים 1, זוכרים 1). 2×3=6 ועוד 1 = 7 -> 714.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 238, verticalBottom = 3, verticalOp = "×")
        ),

        // ==========================================
        // תחנה 6: סדר פעולות חשבון
        // ==========================================
        MathQuestion(
            id = "seed_a06_1",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו לפי סדר פעולות חשבון (בחרו תחילה את הפעולה הראשונה!):",
            equationLtr = "20 - 3 × 4",
            options = listOf("8", "68", "13", "24"),
            correctAnswer = "8",
            explanationHebrew = "כפל קודם לחיסור! תחילה נחשב 3 × 4 = 12, ואז נחסר משמאל לימין: 20 - 12 = 8.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("3 × 4", "20 - 3"),
                step1Correct = "3 × 4",
                reducedExpressionLtr = "20 - 12 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_2",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו לפי סדר פעולות חשבון:",
            equationLtr = "18 + 24 ÷ 6",
            options = listOf("22", "7", "24", "14"),
            correctAnswer = "22",
            explanationHebrew = "חילוק קודם לחיבור! תחילה נחשב 24 ÷ 6 = 4, ולאחר מכן נחבר: 18 + 4 = 22.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("24 ÷ 6", "18 + 24"),
                step1Correct = "24 ÷ 6",
                reducedExpressionLtr = "18 + 4 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_3",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו את התרגיל עם הסוגריים:",
            equationLtr = "(15 + 5) ÷ 4",
            options = listOf("5", "16", "4", "10"),
            correctAnswer = "5",
            explanationHebrew = "סוגריים קודמים לכל פעולה! תחילה נחשב בתוך הסוגריים: 15 + 5 = 20, ואז 20 ÷ 4 = 5.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("(15 + 5)", "5 ÷ 4"),
                step1Correct = "(15 + 5)",
                reducedExpressionLtr = "20 ÷ 4 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_4",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו שלב-אחר-שלב את התרגיל:",
            equationLtr = "50 - (12 + 8) × 2",
            options = listOf("10", "60", "26", "30"),
            correctAnswer = "10",
            explanationHebrew = "תחילה סוגריים: 12 + 8 = 20. קיבלנו 50 - 20 × 2. כעת כפל קודם לחיסור: 20 × 2 = 40, ולבסוף 50 - 40 = 10!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: מה פותרים קודם בתרגיל?",
                step1Options = listOf("(12 + 8)", "8 × 2", "50 - 12"),
                step1Correct = "(12 + 8)",
                reducedExpressionLtr = "50 - 20 × 2 = ?"
            )
        ),

        // ==========================================
        // תחנה 7: השלמת משוואות
        // ==========================================
        MathQuestion(
            id = "seed_a07_1",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "מצאו את המספר החסר כדי ששני צדי המשוואה יהיו שווים:",
            equationLtr = "___ + 15 = 40 - 10",
            options = listOf("15", "25", "30", "45"),
            correctAnswer = "15",
            explanationHebrew = "נחשב תחילה את הצד הפתור: 40 - 10 = 30. כעת נשאל: איזה מספר ועוד 15 שווה 30? 30 - 15 = 15!",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a07_2",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "איזה מספר חסר במשוואה?",
            equationLtr = "6 × ___ = 18 + 18",
            options = listOf("6", "3", "9", "36"),
            correctAnswer = "6",
            explanationHebrew = "בצד ימין: 18 + 18 = 36. כעת נשאל: 6 כפול כמה שווה 36? 36 ÷ 6 = 6!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a07_3",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "השלימו את המספר החסר במשוואה:",
            equationLtr = "80 - ___ = 9 × 6",
            options = listOf("26", "54", "34", "24"),
            correctAnswer = "26",
            explanationHebrew = "בצד ימין: 9 × 6 = 54. כעת נשאל: 80 פחות כמה שווה 54? נחשב 80 - 54 = 26.",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a07_4",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "השלימו את המספר החסר כדי לאזן את המשוואה:",
            equationLtr = "120 + 30 = ___ + 50",
            options = listOf("100", "150", "80", "200"),
            correctAnswer = "100",
            explanationHebrew = "בצד שמאל: 120 + 30 = 150. לכן גם צד ימין צריך להיות 150: 100 + 50 = 150.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a07_5",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "מצאו את הנעלם במשוואת החילוק:",
            equationLtr = "___ ÷ 4 = 20 - 13",
            options = listOf("28", "7", "24", "32"),
            correctAnswer = "28",
            explanationHebrew = "בצד ימין: 20 - 13 = 7. איזה מספר לחלק ל-4 נותן 7? נכפול 7 × 4 = 28!",
            difficulty = Difficulty.CHALLENGING
        ),

        // ==========================================
        // תחנה 8: פתרון בעיה מילולית בעזרת תרגיל פתור
        // ==========================================
        MathQuestion(
            id = "seed_a08_1",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "נתון התרגיל הפתור למעלה. באולם ספורט סידרו 13 שורות ובכל שורה 15 כיסאות. כמה כיסאות סידרו בסך הכל? היעזרו בתרגיל הפתור!",
            equationLtr = "12 × 15 = 180",
            options = listOf("195", "192", "193", "185"),
            correctAnswer = "195",
            explanationHebrew = "12 שורות של 15 הן 180 כיסאות. אם הוסיפו עוד שורה אחת של 15 כיסאות (13 × 15), פשוט נוסיף 15 ל-180: 180 + 15 = 195!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a08_2",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "איזו בעיה מילולית מתאימה בדיוק לתרגיל הפתור שלמעלה?",
            equationLtr = "12 × 5 = 60",
            options = listOf(
                "בכל מארז יש 12 מדבקות. דנה קנתה 5 מארזים. כמה מדבקות יש לה?",
                "לדנה היו 12 מדבקות והיא קיבלה עוד 5 מדבקות. כמה יש לה?",
                "60 מדבקות חולקו ל-12 ילדים, ועוד 5 נשארו בצד.",
                "לדנה היו 60 מדבקות והיא נתנה 5 לחברה."
            ),
            correctAnswer = "בכל מארז יש 12 מדבקות. דנה קנתה 5 מארזים. כמה מדבקות יש לה?",
            explanationHebrew = "5 קבוצות שוות של 12 מדבקות מתאימות לתרגיל הכפל 12 × 5 = 60.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a08_3",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: בקונדיטוריה ארזו 360 עוגיות בקופסאות שבכל אחת 15 עוגיות. כמה קופסאות מילאו?",
            equationLtr = "24 × 15 = 360",
            options = listOf("24", "15", "345", "375"),
            correctAnswer = "24",
            explanationHebrew = "מתרגיל הכפל 24 × 15 = 360 נובע תרגיל החילוק ההפוך: 360 ÷ 15 = 24 קופסאות!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a08_4",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: מפעל ייצר 24 ארגזים ובכל ארגז 14 בקבוקי מיץ (בקבוק אחד פחות מ-15 בכל ארגז). כמה בקבוקים ייצר?",
            equationLtr = "24 × 15 = 360",
            options = listOf("336", "345", "346", "384"),
            correctAnswer = "336",
            explanationHebrew = "בכל אחד מ-24 הארגזים יש בקבוק אחד פחות, כלומר 24 בקבוקים פחות מ-360: 360 - 24 = 336!",
            difficulty = Difficulty.CHALLENGING
        ),

        // ==========================================
        // תחנה 9: בעיות מילוליות (דו-שלבי)
        // ==========================================
        MathQuestion(
            id = "seed_a09_1",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "נועה קנתה 4 מחברות במחיר 8 ש\"ח למחברת, וקלמר אחד במחיר 25 ש\"ח. כמה שילמה נועה בסך הכל?",
            equationLtr = "",
            options = listOf("57", "49", "37", "116"),
            correctAnswer = "57",
            explanationHebrew = "שלב א': מחיר 4 המחברות הוא 4 × 8 = 32 ש\"ח. שלב ב': נוסיף את מחיר הקלמר 32 + 25 = 57 ש\"ח.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("4 × 8 + 25", "(8 + 25) × 4", "4 + 8 + 25"),
                correctExpressionLtr = "4 × 8 + 25"
            )
        ),
        MathQuestion(
            id = "seed_a09_2",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "לטיול שכבת ד' יצאו 96 תלמידים ו-4 מורים. הם התחלקו שווה בשווה בין 4 אוטובוסים. כמה נוסעים היו בכל אוטובוס?",
            equationLtr = "",
            options = listOf("25", "24", "28", "100"),
            correctAnswer = "25",
            explanationHebrew = "שלב א': סך כל הנוסעים הוא (96 + 4) = 100 נוסעים. שלב ב': נחלק ל-4 אוטובוסים: 100 ÷ 4 = 25 נוסעים בכל אוטובוס.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("(96 + 4) ÷ 4", "96 ÷ 4 + 4", "96 + 4 × 4"),
                correctExpressionLtr = "(96 + 4) ÷ 4"
            )
        ),
        MathQuestion(
            id = "seed_a09_3",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "לאיתי היו 100 ש\"ח. הוא קנה 3 חבילות קלפים במחיר 18 ש\"ח לחבילה. כמה עודף נשאר לאיתי?",
            equationLtr = "",
            options = listOf("46", "54", "82", "36"),
            correctAnswer = "46",
            explanationHebrew = "שלב א': עלות 3 החבילות היא 3 × 18 = 54 ש\"ח. שלב ב': העודף מ-100 ש\"ח הוא 100 - 54 = 46 ש\"ח.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("100 - 3 × 18", "(100 - 18) × 3", "100 - 18 - 3"),
                correctExpressionLtr = "100 - 3 × 18"
            )
        ),
        MathQuestion(
            id = "seed_a09_4",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "בספריית בית הספר היו 450 ספרים. השבוע הוסיפו 6 ארגזים שבכל אחד 20 ספרים, והשאילו לתלמידים 70 ספרים. כמה ספרים יש כעת בספרייה?",
            equationLtr = "",
            options = listOf("500", "570", "400", "520"),
            correctAnswer = "500",
            explanationHebrew = "הספרים שנוספו: 6 × 20 = 120. יחד היו 450 + 120 = 570 ספרים. לאחר השאלת 70 ספרים נשארו: 570 - 70 = 500 ספרים.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("450 + 6 × 20 - 70", "(450 + 6) × 20 - 70", "450 - 6 × 20 + 70"),
                correctExpressionLtr = "450 + 6 × 20 - 70"
            )
        ),

        // ==========================================
        // תחנה 10: השלמת מספרים מתאימים בתרגיל
        // ==========================================
        MathQuestion(
            id = "seed_a10_1",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "גלו מהי הספרה החסרה במקום הסימן [?] בתרגיל החיבור:",
            equationLtr = "4[?]3 + 125 = 598",
            options = listOf("7", "6", "8", "5"),
            correctAnswer = "7",
            explanationHebrew = "באחדות: 3 + 5 = 8 (אין המרה). בעשרות: [?] + 2 = 9, לכן הספרה החסרה היא 7! נבדוק: 473 + 125 = 598.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a10_2",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "מהי הספרה החסרה במקום הסימן [?] בתרגיל החיסור?",
            equationLtr = "72[?] - 314 = 415",
            options = listOf("9", "1", "8", "0"),
            correctAnswer = "9",
            explanationHebrew = "בטור האחדות: [?] פחות 4 שווה 5. מכיוון ש-5 + 4 = 9, הספרה החסרה היא 9 (729 - 314 = 415).",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a10_3",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "שימו לב להמרה! מהי הספרה החסרה במקום [?] בתרגיל?",
            equationLtr = "[?]45 + 283 = 628",
            options = listOf("3", "4", "2", "5"),
            correctAnswer = "3",
            explanationHebrew = "באחדות: 5+3=8. בעשרות: 4+8=12 (כותבים 2 וזוכרים 1 למאות!). במאות: [?] + 2 + 1 = 6, לכן [?] = 3! (345 + 283 = 628).",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a10_4",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "מהי הספרה החסרה בתרגיל הכפל?",
            equationLtr = "1[?]4 × 3 = 492",
            options = listOf("6", "5", "7", "3"),
            correctAnswer = "6",
            explanationHebrew = "נחלק 492 ÷ 3 = 164 (או נבדוק: 4×3=12, זוכרים 1. בעשרות: 6×3+1=19, זוכרים 1. במאות: 1×3+1=4). הספרה החסרה היא 6!",
            difficulty = Difficulty.CHALLENGING
        ),

        // ==========================================
        // תחנה 11: ישר המספרים
        // ==========================================
        MathQuestion(
            id = "seed_a11_1",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "גררו את הסיכה על ישר המספרים אל המיקום המדויק של המספר 350:",
            equationLtr = "350",
            options = listOf("350", "300", "450", "250"),
            correctAnswer = "350",
            explanationHebrew = "ישר המספרים מ-0 עד 1,000 מחולק לקפיצות של 50. המספר 350 נמצא בדיוק באמצע בין 300 ל-400!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 0, lineMax = 1000, lineStep = 50, lineTarget = 350, lineMode = "DRAG_PIN")
        ),
        MathQuestion(
            id = "seed_a11_2",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "איזה מספר מסומן בסיכה על ישר המספרים?",
            equationLtr = "0 ... ? ... 1,000",
            options = listOf("600", "500", "700", "650"),
            correctAnswer = "600",
            explanationHebrew = "הקטע מ-0 עד 1,000 מחולק ל-10 חלקים שווים, ולכן כל שנתה היא קפיצה של 100. השנתה השישית היא 600.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 0, lineMax = 1000, lineStep = 100, lineTarget = 600, lineMode = "READ_PIN")
        ),
        MathQuestion(
            id = "seed_a11_3",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "גררו את הסיכה אל המיקום המדויק של המספר 1,250 על ישר המספרים:",
            equationLtr = "1,250",
            options = listOf("1,250", "1,200", "1,500", "1,750"),
            correctAnswer = "1,250",
            explanationHebrew = "בין 1,000 ל-2,000 יש הפרש של 1,000. אמצע הקטע הוא 1,500, וחצי הדרך בין 1,000 ל-1,500 היא 1,250!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 1000, lineMax = 2000, lineStep = 50, lineTarget = 1250, lineMode = "DRAG_PIN")
        ),
        MathQuestion(
            id = "seed_a11_4",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "הסתכלו על הסיכה שעל ישר המספרים (בין 2,000 ל-3,000). איזה מספר היא מסמנת?",
            equationLtr = "2,000 ... ? ... 3,000",
            options = listOf("2,750", "2,250", "2,500", "2,800"),
            correctAnswer = "2,750",
            explanationHebrew = "כל שנתה גדולה היא 250 (2,000 -> 2,250 -> 2,500 -> 2,750 -> 3,000). הסיכה נמצאת בשנתה השלישית אחרי 2,000, כלומר 2,750.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 2000, lineMax = 3000, lineStep = 250, lineTarget = 2750, lineMode = "READ_PIN")
        ),

        // ==========================================
        // תחנה 12: השבר הפשוט
        // ==========================================
        MathQuestion(
            id = "seed_a12_1",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "לחצו על משולשי הפיצה כדי לצבוע בדיוק את השבר שלוש שמיניות:",
            equationLtr = "3/8",
            options = listOf("3/8", "5/8", "3/6", "1/8"),
            correctAnswer = "3/8",
            explanationHebrew = "המכנה 8 מציין שהפיצה מחולקת ל-8 משולשים שווים, והמונה 3 מציין שצובעים 3 משולשים מתוכם!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(fractionMode = "COLOR_PIZZA", numerator1 = 3, denominator1 = 8)
        ),
        MathQuestion(
            id = "seed_a12_2",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "איזה שבר מייצג החלק הצבוע בפס השברים שלפניכם? (שימו לב למונה ולמכנה!)",
            equationLtr = "? / ?",
            options = listOf("4/7", "4/3", "3/7", "7/4"),
            correctAnswer = "4/7",
            explanationHebrew = "השלם מחולק ל-7 חלקים שווים (המכנה = 7), ומתוכם צבועים 4 חלקים (המונה = 4), ולכן השבר הוא 4/7.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(fractionMode = "IDENTIFY_BAR", numerator1 = 4, denominator1 = 7)
        ),
        MathQuestion(
            id = "seed_a12_3",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "הסתכלו על שני פסי השברים החופפים. איזה סימן מתאים להשוואה ביניהם?",
            equationLtr = "1/3 [ ? ] 1/6",
            options = listOf(">", "<", "="),
            correctAnswer = ">",
            explanationHebrew = "כשמחלקים אותו שלם ל-3 חלקים שווים, כל חלק גדול יותר מאשר כשמחלקים אותו ל-6 חלקים שווים! לכן 1/3 > 1/6.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "COMPARE_BARS",
                numerator1 = 1,
                denominator1 = 3,
                numerator2 = 1,
                denominator2 = 6
            )
        ),
        MathQuestion(
            id = "seed_a12_4",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "מיון מהיר: האם השבר שלפניכם שווה בדיוק לחצי (1/2)?",
            equationLtr = "4/8",
            options = listOf("כן, שווה ל-1/2", "לא, שונה מ-1/2"),
            correctAnswer = "כן, שווה ל-1/2",
            explanationHebrew = "בשבר 4/8 המונה (4) הוא בדיוק חצי מהמכנה (8), ולכן 4 חלקים מתוך 8 שווים בדיוק ל-1/2 שלם!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "HALF_SORT",
                numerator1 = 4,
                denominator1 = 8,
                numerator2 = 1,
                denominator2 = 2
            )
        ),
        MathQuestion(
            id = "seed_a12_5",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "מיון מהיר: האם השבר שלפניכם שווה לחצי (1/2)?",
            equationLtr = "2/5",
            options = listOf("לא, שונה מ-1/2", "כן, שווה ל-1/2"),
            correctAnswer = "לא, שונה מ-1/2",
            explanationHebrew = "כפול 2 של המונה 2 הוא 4 ולא 5 (2 הוא פחות מחצי מ-5), ולכן 2/5 קטן מ-1/2.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "HALF_SORT",
                numerator1 = 2,
                denominator1 = 5,
                numerator2 = 1,
                denominator2 = 2
            )
        )
    ) + ArithmeticExtraSeedBank.buildQuestions()
}
