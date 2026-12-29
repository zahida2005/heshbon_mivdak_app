package com.heshbon.mivdak.data.seed

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog

/**
 * Additional handcrafted seed questions ensuring every Arithmetic station (1..12)
 * has at least 10 rich, interactive 4th-grade questions out of the box.
 */
object ArithmeticExtraSeedBank {

    fun buildQuestions(): List<MathQuestion> = listOf(
        // ==========================================
        // תחנה 1: ערך ספרה במספר (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a01_6",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 6 במספר שלפניכם?",
            equationLtr = "6,319",
            options = listOf("6,000", "600", "60", "6"),
            correctAnswer = "6,000",
            explanationHebrew = "במספר 6,319 הספרה 6 נמצאת במקום האלפים, ולכן ערכה הוא 6,000.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "6", targetNumber = 6319)
        ),
        MathQuestion(
            id = "seed_a01_7",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 9 במספר שלפניכם?",
            equationLtr = "14,259",
            options = listOf("9", "90", "900", "9,000"),
            correctAnswer = "9",
            explanationHebrew = "במספר 14,259 הספרה 9 נמצאת במקום היחידות (האחדות), ולכן ערכה הוא 9.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "9", targetNumber = 14259)
        ),
        MathQuestion(
            id = "seed_a01_8",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 8 במספר שלפניכם?",
            equationLtr = "35,841",
            options = listOf("800", "8,000", "80", "8"),
            correctAnswer = "800",
            explanationHebrew = "במספר 35,841 הספרה 8 נמצאת במקום המאות (8 מאות), ולכן ערכה הוא 800.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "8", targetNumber = 35841)
        ),
        MathQuestion(
            id = "seed_a01_9",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 3 במספר שלפניכם?",
            equationLtr = "31,705",
            options = listOf("30,000", "3,000", "300", "30"),
            correctAnswer = "30,000",
            explanationHebrew = "במספר 31,705 הספרה 3 נמצאת במקום עשרות האלפים (3 עשרות אלפים), ולכן ערכה 30,000.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "3", targetNumber = 31705)
        ),
        MathQuestion(
            id = "seed_a01_10",
            topicId = TopicCatalog.ARITH_1_DIGIT_VALUE,
            questionText = "מהו ערכה של הספרה 7 במספר שלפניכם?",
            equationLtr = "42,176",
            options = listOf("70", "700", "7", "7,000"),
            correctAnswer = "70",
            explanationHebrew = "במספר 42,176 הספרה 7 נמצאת במקום העשרות, ולכן ערכה הוא 70.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
            payload = InteractivePayload(highlightDigitChar = "7", targetNumber = 42176)
        ),

        // ==========================================
        // תחנה 2: כתיבת מספר בספרות (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a02_6",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"ארבעת אלפים ושלוש מאות ועשרים\"?",
            equationLtr = "?",
            options = listOf("4,320", "4,302", "4,230", "43,020"),
            correctAnswer = "4,320",
            explanationHebrew = "4 אלפים (4,000) + 3 מאות (300) + 2 עשרות (20) + 0 יחידות = 4,320.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a02_7",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"ששת אלפים ותשעים\"?",
            equationLtr = "?",
            options = listOf("6,090", "6,900", "6,009", "60,090"),
            correctAnswer = "6,090",
            explanationHebrew = "6 אלפים, 0 מאות, 9 עשרות (90) ו-0 יחידות -> 6,090.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a02_8",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"שנים עשר אלף וארבעים וחמש\"?",
            equationLtr = "?",
            options = listOf("12,045", "12,450", "12,405", "21,045"),
            correctAnswer = "12,045",
            explanationHebrew = "שנים עשר אלף = 12,000, אין מאות (0 במאות), וארבעים וחמש = 45 -> יחד 12,045.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a02_9",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"שלושים אלף ושבע\"?",
            equationLtr = "?",
            options = listOf("30,007", "30,070", "3,007", "30,700"),
            correctAnswer = "30,007",
            explanationHebrew = "שלושים אלף הם 30,000 ועוד 7 יחידות בלבד -> 30,007.",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a02_10",
            topicId = TopicCatalog.ARITH_2_WORD_TO_DIGITS,
            questionText = "כיצד כותבים בספרות את המספר: \"שבעה עשר אלף ושש מאות ושלושים ואחת\"?",
            equationLtr = "?",
            options = listOf("17,631", "17,361", "17,613", "71,631"),
            correctAnswer = "17,631",
            explanationHebrew = "17 אלפים (17,000) + 6 מאות (600) + 3 עשרות (30) + 1 יחידה = 17,631.",
            difficulty = Difficulty.MEDIUM
        ),

        // ==========================================
        // תחנה 3: השלמת אי-שוויונים (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a03_6",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "בחרו את הסימן המתאים בין שני המספרים:",
            equationLtr = "7,310 [ ? ] 7,130",
            options = listOf(">", "<", "="),
            correctAnswer = ">",
            explanationHebrew = "האלפים שווים (7), ובמקום המאות 3 מאות גדול מ-1 מאה, לכן 7,310 > 7,130.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "7,310", inequalityRight = "7,130", inequalityMode = "SIGN")
        ),
        MathQuestion(
            id = "seed_a03_7",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "בחרו את הסימן המתאים בין שני הביטויים:",
            equationLtr = "4,000 + 650 [ ? ] 4,700 - 100",
            options = listOf(">", "<", "="),
            correctAnswer = ">",
            explanationHebrew = "בצד שמאל: 4,650. בצד ימין: 4,700 - 100 = 4,600. מאחר ש-4,650 גדול מ-4,600 נבחר >.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "4,000 + 650", inequalityRight = "4,700 - 100", inequalityMode = "SIGN")
        ),
        MathQuestion(
            id = "seed_a03_8",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "איזו ספרה מתאימה במקום הקו כדי שהאי-שוויון יהיה נכון?",
            equationLtr = "6,829 < 6,_29",
            options = listOf("9", "8", "7", "6"),
            correctAnswer = "9",
            explanationHebrew = "כדי שהמספר הימני יהיה גדול מ-6,829, ספרת המאות שלו חייבת להיות גדולה מ-8, כלומר 9 (6,829 < 6,929).",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "6,829", inequalityRight = "6,_29", inequalityMode = "DIGIT")
        ),
        MathQuestion(
            id = "seed_a03_9",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "איזו ספרה מתאימה במקום הקו כדי לקבל שוויון?",
            equationLtr = "9,4_0 = 9,400 + 50",
            options = listOf("5", "4", "0", "9"),
            correctAnswer = "5",
            explanationHebrew = "בצד ימין: 9,400 + 50 = 9,450. לכן ספרת העשרות החסרה היא 5.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "9,4_0", inequalityRight = "9,450", inequalityMode = "DIGIT")
        ),
        MathQuestion(
            id = "seed_a03_10",
            topicId = TopicCatalog.ARITH_3_INEQUALITIES,
            questionText = "בחרו את הסימן המתאים בין שני הביטויים:",
            equationLtr = "600 × 3 [ ? ] 2,000 - 200",
            options = listOf("=", "<", ">"),
            correctAnswer = "=",
            explanationHebrew = "בצד שמאל: 600 × 3 = 1,800. בצד ימין: 2,000 - 200 = 1,800. שני הביטויים שווים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.INEQUALITY_BUILDER,
            payload = InteractivePayload(inequalityLeft = "600 × 3", inequalityRight = "2,000 - 200", inequalityMode = "SIGN")
        ),

        // ==========================================
        // תחנה 4: מבנה עשרוני – בניית מספר (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a04_5",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו בעזרת הלבנים את המספר: 2 אלפים, 6 מאות, 5 עשרות ו-1 יחידה.",
            equationLtr = "2 × 1,000 + 6 × 100 + 5 × 10 + 1 × 1",
            options = listOf("2,651", "2,561", "6,251", "2,615"),
            correctAnswer = "2,651",
            explanationHebrew = "2,000 + 600 + 50 + 1 = 2,651.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 2651)
        ),
        MathQuestion(
            id = "seed_a04_6",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר המורכב מ-6 אלפים, 3 מאות, 0 עשרות ו-4 יחידות:",
            equationLtr = "6 × 1,000 + 3 × 100 + 4 × 1",
            options = listOf("6,304", "6,340", "6,034", "634"),
            correctAnswer = "6,304",
            explanationHebrew = "6,000 + 300 + 4 = 6,304 (אפס שומר מקום בעשרות).",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 6304)
        ),
        MathQuestion(
            id = "seed_a04_7",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר השווה ל-1 אלף, 14 מאות, 3 עשרות ו-2 יחידות:",
            equationLtr = "1 × 1,000 + 14 × 100 + 3 × 10 + 2 × 1",
            options = listOf("2,432", "1,432", "1,143", "2,342"),
            correctAnswer = "2,432",
            explanationHebrew = "14 מאות הן 1,400 (אלף אחד ו-4 מאות). נוסיף ל-1,000 ונקבל 2,400, ועוד 32 = 2,432!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 2432, extraHintGroups = "14 מאות = אלף אחד ו-4 מאות")
        ),
        MathQuestion(
            id = "seed_a04_8",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר השווה ל-3 אלפים, 2 מאות ו-16 עשרות:",
            equationLtr = "3 × 1,000 + 2 × 100 + 16 × 10",
            options = listOf("3,360", "3,216", "3,260", "4,800"),
            correctAnswer = "3,360",
            explanationHebrew = "16 עשרות הן 160 (מאה אחת ו-6 עשרות). יחד עם 3,200 מקבלים 3,360.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 3360, extraHintGroups = "16 עשרות = מאה אחת ו-6 עשרות (160)")
        ),
        MathQuestion(
            id = "seed_a04_9",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "בנו את המספר המורכב מ-4 אלפים ו-9 יחידות בלבד:",
            equationLtr = "4 × 1,000 + 9 × 1",
            options = listOf("4,009", "4,090", "4,900", "409"),
            correctAnswer = "4,009",
            explanationHebrew = "4 אלפים ו-9 יחידות ללא מאות וללא עשרות נותנים 4,009.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 4009)
        ),
        MathQuestion(
            id = "seed_a04_10",
            topicId = TopicCatalog.ARITH_4_DECIMAL_STRUCTURE,
            questionText = "שימו לב להמרה כפולה! בנו את המספר השווה ל-2 אלפים, 11 מאות ו-12 עשרות:",
            equationLtr = "2 × 1,000 + 11 × 100 + 12 × 10",
            options = listOf("3,220", "2,112", "3,120", "2,220"),
            correctAnswer = "3,220",
            explanationHebrew = "2,000 + 1,100 + 120 = 3,220! (3 אלפים, 2 מאות, 2 עשרות ו-0 יחידות).",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
            payload = InteractivePayload(decimalTarget = 3220, extraHintGroups = "11 מאות = 1,100 וגם 12 עשרות = 120")
        ),

        // ==========================================
        // תחנה 5: ארבע פעולות חשבון במאונך (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a05_6",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיבור במאונך:",
            equationLtr = "456 + 387",
            options = listOf("843", "833", "743", "844"),
            correctAnswer = "843",
            explanationHebrew = "אחדות: 6+7=13 (3 וזוכרים 1). עשרות: 5+8+1=14 (4 וזוכרים 1). מאות: 4+3+1=8 -> 843.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 456, verticalBottom = 387, verticalOp = "+")
        ),
        MathQuestion(
            id = "seed_a05_7",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיסור במאונך:",
            equationLtr = "852 - 379",
            options = listOf("473", "483", "573", "477"),
            correctAnswer = "473",
            explanationHebrew = "באחדות: פורטים מעשרות 12-9=3. בעשרות נותר 4, פורטים ממאות: 14-7=7. במאות: 7-3=4 -> 473.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 852, verticalBottom = 379, verticalOp = "-")
        ),
        MathQuestion(
            id = "seed_a05_8",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיסור מאלף שלם במאונך:",
            equationLtr = "1,000 - 465",
            options = listOf("535", "545", "635", "645"),
            correctAnswer = "535",
            explanationHebrew = "פורטים מ-1,000: באחדות 10-5=5, בעשרות 9-6=3, במאות 9-4=5 -> 535.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 1000, verticalBottom = 465, verticalOp = "-")
        ),
        MathQuestion(
            id = "seed_a05_9",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל הכפל במאונך:",
            equationLtr = "145 × 6",
            options = listOf("870", "840", "670", "860"),
            correctAnswer = "870",
            explanationHebrew = "5×6=30 (0 וזוכרים 3). 4×6+3=27 (7 וזוכרים 2). 1×6+2=8 -> 870.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 145, verticalBottom = 6, verticalOp = "×")
        ),
        MathQuestion(
            id = "seed_a05_10",
            topicId = TopicCatalog.ARITH_5_VERTICAL_OPS,
            questionText = "פתרו את תרגיל החיבור באלפים במאונך:",
            equationLtr = "2,649 + 3,572",
            options = listOf("6,221", "6,121", "5,221", "6,211"),
            correctAnswer = "6,221",
            explanationHebrew = "9+2=11 (1, זוכרים 1). 4+7+1=12 (2, זוכרים 1). 6+5+1=12 (2, זוכרים 1). 2+3+1=6 -> 6,221.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.VERTICAL_MATH_GRID,
            payload = InteractivePayload(verticalTop = 2649, verticalBottom = 3572, verticalOp = "+")
        ),

        // ==========================================
        // תחנה 6: סדר פעולות חשבון (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a06_5",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו לפי סדר פעולות חשבון:",
            equationLtr = "30 + 5 × 6",
            options = listOf("60", "210", "41", "35"),
            correctAnswer = "60",
            explanationHebrew = "כפל קודם לחיבור! 5 × 6 = 30, ואז 30 + 30 = 60.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("5 × 6", "30 + 5"),
                step1Correct = "5 × 6",
                reducedExpressionLtr = "30 + 30 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_6",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו שלב-אחר-שלב לפי סדר פעולות חשבון:",
            equationLtr = "40 - 32 ÷ 8",
            options = listOf("36", "1", "32", "44"),
            correctAnswer = "36",
            explanationHebrew = "חילוק קודם לחיסור! תחילה 32 ÷ 8 = 4, ואז 40 - 4 = 36.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("32 ÷ 8", "40 - 32"),
                step1Correct = "32 ÷ 8",
                reducedExpressionLtr = "40 - 4 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_7",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו את התרגיל עם הסוגריים:",
            equationLtr = "(24 - 9) × 3",
            options = listOf("45", "15", "3", "51"),
            correctAnswer = "45",
            explanationHebrew = "סוגריים קודמים לכל! 24 - 9 = 15, ולאחר מכן 15 × 3 = 45.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: מה פותרים קודם?",
                step1Options = listOf("(24 - 9)", "9 × 3"),
                step1Correct = "(24 - 9)",
                reducedExpressionLtr = "15 × 3 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_8",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "פתרו לפי סדר פעולות חשבון:",
            equationLtr = "7 × 4 + 12 ÷ 3",
            options = listOf("32", "13", "40", "24"),
            correctAnswer = "32",
            explanationHebrew = "פותרים את הכפל והחילוק לפני החיבור: 7 × 4 = 28 וגם 12 ÷ 3 = 4. לבסוף מחברים: 28 + 4 = 32!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים לפני החיבור?",
                step1Options = listOf("7 × 4", "4 + 12"),
                step1Correct = "7 × 4",
                reducedExpressionLtr = "28 + 12 ÷ 3 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_9",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "שימו לב: כשיש רק חיסור וחיבור ללא סוגריים, פותרים משמאל לימין!",
            equationLtr = "45 - 15 + 10",
            options = listOf("40", "20", "30", "50"),
            correctAnswer = "40",
            explanationHebrew = "חיבור וחיסור הם באותה דרגה ולכן פותרים משמאל לימין: קודם 45 - 15 = 30, ואז 30 + 10 = 40!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: מה מחשבים קודם משמאל לימין?",
                step1Options = listOf("45 - 15", "15 + 10"),
                step1Correct = "45 - 15",
                reducedExpressionLtr = "30 + 10 = ?"
            )
        ),
        MathQuestion(
            id = "seed_a06_10",
            topicId = TopicCatalog.ARITH_6_ORDER_OF_OPS,
            questionText = "אתגר סוגריים וכפל:",
            equationLtr = "60 ÷ (10 - 4) + 7",
            options = listOf("17", "13", "5", "20"),
            correctAnswer = "17",
            explanationHebrew = "תחילה סוגריים: 10 - 4 = 6. אחר כך חילוק קודם לחיבור: 60 ÷ 6 = 10. לבסוף 10 + 7 = 17!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
            payload = InteractivePayload(
                step1Prompt = "שלב 1: איזו פעולה מבצעים ראשונה?",
                step1Options = listOf("(10 - 4)", "60 ÷ 10", "4 + 7"),
                step1Correct = "(10 - 4)",
                reducedExpressionLtr = "60 ÷ 6 + 7 = ?"
            )
        ),

        // ==========================================
        // תחנה 7: השלמת משוואות (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a07_6",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "מצאו את המספר החסר במשוואה:",
            equationLtr = "25 + ___ = 60 - 15",
            options = listOf("20", "35", "45", "10"),
            correctAnswer = "20",
            explanationHebrew = "בצד ימין: 60 - 15 = 45. כעת 45 - 25 = 20, ולכן 25 + 20 = 45.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a07_7",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "השלימו את המספר החסר במשוואה:",
            equationLtr = "___ - 18 = 7 × 4",
            options = listOf("46", "28", "10", "36"),
            correctAnswer = "46",
            explanationHebrew = "בצד ימין: 7 × 4 = 28. איזה מספר פחות 18 נותן 28? נחבר 28 + 18 = 46!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a07_8",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "איזה מספר חסר כדי לאזן את שני צדי המשוואה?",
            equationLtr = "8 × 5 = ___ + 14",
            options = listOf("26", "40", "54", "24"),
            correctAnswer = "26",
            explanationHebrew = "בצד שמאל: 8 × 5 = 40. בצד ימין: 40 - 14 = 26.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a07_9",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "מצאו את המספר החסר במשוואת החילוק:",
            equationLtr = "45 ÷ ___ = 12 - 7",
            options = listOf("9", "5", "8", "15"),
            correctAnswer = "9",
            explanationHebrew = "בצד ימין: 12 - 7 = 5. 45 לחלק לכמה שווה 5? 45 ÷ 9 = 5!",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a07_10",
            topicId = TopicCatalog.ARITH_7_EQUATIONS,
            questionText = "השלימו את המספר החסר במשוואה באלפים:",
            equationLtr = "1,000 - 300 = 450 + ___",
            options = listOf("250", "350", "700", "150"),
            correctAnswer = "250",
            explanationHebrew = "בצד שמאל: 1,000 - 300 = 700. בצד ימין: 700 - 450 = 250.",
            difficulty = Difficulty.EASY
        ),

        // ==========================================
        // תחנה 8: פתרון בעיה מילולית בעזרת תרגיל פתור (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a08_5",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "היעזרו בתרגיל הפתור: בהצגה ישבו הילדים ב-18 שורות ובכל שורה 21 ילדים (ילד אחד יותר מ-20 בכל שורה). כמה ילדים ישבו בהצגה?",
            equationLtr = "18 × 20 = 360",
            options = listOf("378", "361", "380", "342"),
            correctAnswer = "378",
            explanationHebrew = "בכל אחת מ-18 השורות נוסף ילד אחד, כלומר עוד 18 ילדים: 360 + 18 = 378 ילדים!",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a08_6",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: חילקו 420 תפוחים שווה בשווה ל-14 ארגזים. כמה תפוחים בכל ארגז?",
            equationLtr = "14 × 30 = 420",
            options = listOf("30", "14", "406", "28"),
            correctAnswer = "30",
            explanationHebrew = "מתרגיל הכפל 14 × 30 = 420 נובע מיד ש-420 ÷ 14 = 30 תפוחים בכל ארגז.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a08_7",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "איזו בעיה מילולית מתאימה לתרגיל הפתור שלמעלה?",
            equationLtr = "96 ÷ 8 = 12",
            options = listOf(
                "96 בלונים חולקו שווה בשווה ל-8 זרים. כמה בלונים בכל זר?",
                "קנו 96 בלונים ועוד 8 בלונים למסיבה. כמה בלונים קנו?",
                "בכל שקית יש 96 בלונים וקנו 8 שקיות.",
                "היו 96 בלונים ו-8 התפוצצו. כמה נשארו?"
            ),
            correctAnswer = "96 בלונים חולקו שווה בשווה ל-8 זרים. כמה בלונים בכל זר?",
            explanationHebrew = "חלוקת 96 פריטים ל-8 קבוצות שוות מתאימה לתרגיל החילוק 96 ÷ 8 = 12.",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a08_8",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: כרטיס לסרט עולה 32 ש\"ח. כמה יעלו 16 כרטיסים (פי 2 מ-8 כרטיסים)?",
            equationLtr = "8 × 32 = 256",
            options = listOf("512", "288", "264", "502"),
            correctAnswer = "512",
            explanationHebrew = "16 כרטיסים הם פי 2 מ-8 כרטיסים, ולכן גם המחיר יהיה כפול מ-256: 256 × 2 = 512 ש\"ח!",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a08_9",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: בספרייה סידרו 15 מדפים ובכל מדף 19 ספרים (ספר אחד פחות מ-20 בכל מדף). כמה ספרים סידרו?",
            equationLtr = "15 × 20 = 300",
            options = listOf("285", "299", "280", "315"),
            correctAnswer = "285",
            explanationHebrew = "בכל אחד מ-15 המדפים יש ספר אחד פחות, כלומר 15 ספרים פחות מ-300: 300 - 15 = 285.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a08_10",
            topicId = TopicCatalog.ARITH_8_SOLVED_EXPR_WORD,
            questionText = "בעזרת התרגיל הפתור: במפעל שוקולד ייצרו 4,800 פרלינים וארזו אותם בקופסאות של 20 פרלינים (פי 10 יותר פרלינים מ-480). כמה קופסאות מילאו?",
            equationLtr = "480 ÷ 20 = 24",
            options = listOf("240", "24", "48", "2,400"),
            correctAnswer = "240",
            explanationHebrew = "כאשר הכמות הכוללת גדלה פי 10 (מ-480 ל-4,800) וגודל כל קופסה נשאר 20, מספר הקופסאות גדל פי 10: 24 × 10 = 240!",
            difficulty = Difficulty.CHALLENGING
        ),

        // ==========================================
        // תחנה 9: בעיות מילוליות דו-שלביות (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a09_5",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "יובל קנה 5 כדורי טניס במחיר 9 ש\"ח לכדור, ובקבוק מים ב-7 ש\"ח. כמה שילם יובל בסך הכל?",
            equationLtr = "",
            options = listOf("52", "45", "60", "21"),
            correctAnswer = "52",
            explanationHebrew = "שלב א': 5 × 9 = 45 ש\"ח עבור הכדורים. שלב ב': 45 + 7 = 52 ש\"ח בסך הכל.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("5 × 9 + 7", "(9 + 7) × 5", "5 + 9 + 7"),
                correctExpressionLtr = "5 × 9 + 7"
            )
        ),
        MathQuestion(
            id = "seed_a09_6",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "אמא אפתה 48 מאפינס שוקולד ו-24 מאפינס וניל, וארזה את כולם שווה בשווה ב-8 קופסאות. כמה מאפינס בכל קופסה?",
            equationLtr = "",
            options = listOf("9", "6", "12", "8"),
            correctAnswer = "9",
            explanationHebrew = "סך הכל אפתה 48 + 24 = 72 מאפינס. נחלק ל-8 קופסאות: 72 ÷ 8 = 9 מאפינס בכל קופסה.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("(48 + 24) ÷ 8", "48 + 24 ÷ 8", "48 ÷ 8 + 24"),
                correctExpressionLtr = "(48 + 24) ÷ 8"
            )
        ),
        MathQuestion(
            id = "seed_a09_7",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "למאיה היו 80 מדבקות. היא חילקה 5 מדבקות לכל אחת מ-6 חברותיה. כמה מדבקות נשארו למאיה?",
            equationLtr = "",
            options = listOf("50", "30", "69", "45"),
            correctAnswer = "50",
            explanationHebrew = "מאיה חילקה 6 × 5 = 30 מדבקות. נשארו לה: 80 - 30 = 50 מדבקות.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("80 - 6 × 5", "(80 - 6) × 5", "80 - 6 - 5"),
                correctExpressionLtr = "80 - 6 × 5"
            )
        ),
        MathQuestion(
            id = "seed_a09_8",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "בכיתה ד'1 יש 28 תלמידים ובכיתה ד'2 יש 32 תלמידים. בשיעור ספורט התחלקו כל התלמידים יחד לקבוצות של 6 תלמידים. כמה קבוצות נוצרו?",
            equationLtr = "",
            options = listOf("10", "9", "12", "60"),
            correctAnswer = "10",
            explanationHebrew = "יחד בשתי הכיתות יש 28 + 32 = 60 תלמידים. נחלק לקבוצות של 6: 60 ÷ 6 = 10 קבוצות!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("(28 + 32) ÷ 6", "28 + 32 ÷ 6", "(32 - 28) × 6"),
                correctExpressionLtr = "(28 + 32) ÷ 6"
            )
        ),
        MathQuestion(
            id = "seed_a09_9",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "בחנות פרחים הכינו 7 זרים שבכל אחד 12 ורדים, ועוד 6 זרים שבכל אחד 10 ורדים. כמה ורדים יש בכל הזרים יחד?",
            equationLtr = "",
            options = listOf("144", "134", "154", "286"),
            correctAnswer = "144",
            explanationHebrew = "בזרים הראשונים: 7 × 12 = 84 ורדים. בזרים הנוספים: 6 × 10 = 60 ורדים. יחד: 84 + 60 = 144 ורדים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("7 × 12 + 6 × 10", "(7 + 6) × (12 + 10)", "7 + 12 + 6 + 10"),
                correctExpressionLtr = "7 × 12 + 6 × 10"
            )
        ),
        MathQuestion(
            id = "seed_a09_10",
            topicId = TopicCatalog.ARITH_9_WORD_PROBLEMS,
            questionText = "עומר חסך 200 ש\"ח. הוא קנה משחק קופסה ב-80 ש\"ח, ובכסף שנשאר קנה ספרים שמחיר כל ספר 30 ש\"ח. כמה ספרים קנה עומר?",
            equationLtr = "",
            options = listOf("4", "5", "3", "6"),
            correctAnswer = "4",
            explanationHebrew = "אחרי קניית המשחק נשאר לעומר: 200 - 80 = 120 ש\"ח. נחלק במחיר ספר (30 ש\"ח): 120 ÷ 30 = 4 ספרים!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.TWO_STEP_WORD_PROBLEM,
            payload = InteractivePayload(
                expressionOptionsLtr = listOf("(200 - 80) ÷ 30", "200 - 80 ÷ 30", "(200 + 80) ÷ 30"),
                correctExpressionLtr = "(200 - 80) ÷ 30"
            )
        ),

        // ==========================================
        // תחנה 10: השלמת מספרים מתאימים בתרגיל (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a10_5",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "גלו מהי הספרה החסרה במקום [?] בתרגיל החיבור:",
            equationLtr = "23[?] + 451 = 689",
            options = listOf("8", "7", "9", "6"),
            correctAnswer = "8",
            explanationHebrew = "בטור האחדות: [?] + 1 = 9, לכן הספרה החסרה היא 8 (238 + 451 = 689).",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a10_6",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "מהי הספרה החסרה במקום [?] בתרגיל החיסור?",
            equationLtr = "8[?]6 - 243 = 653",
            options = listOf("9", "8", "7", "1"),
            correctAnswer = "9",
            explanationHebrew = "באחדות 6-3=3. בעשרות: [?] פחות 4 שווה 5, ולכן [?] = 5 + 4 = 9 (896 - 243 = 653).",
            difficulty = Difficulty.EASY
        ),
        MathQuestion(
            id = "seed_a10_7",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "שימו לב להמרה בעשרות! מהי הספרה החסרה במקום [?]?",
            equationLtr = "378 + 2[?]4 = 632",
            options = listOf("5", "6", "4", "3"),
            correctAnswer = "5",
            explanationHebrew = "באחדות: 8+4=12 (כותבים 2 וזוכרים 1 לעשרות!). בעשרות: 7 + [?] + 1 = 13, ולכן [?] = 5 (378 + 254 = 632).",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a10_8",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "שימו לב לפריטה! מהי הספרה החסרה במקום [?] בתרגיל החיסור?",
            equationLtr = "642 - 1[?]7 = 455",
            options = listOf("8", "9", "7", "6"),
            correctAnswer = "8",
            explanationHebrew = "נבדוק: 642 - 455 = 187! לכן ספרת העשרות החסרה היא 8.",
            difficulty = Difficulty.MEDIUM
        ),
        MathQuestion(
            id = "seed_a10_9",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "מהי הספרה החסרה בתרגיל הכפל?",
            equationLtr = "2[?]5 × 4 = 940",
            options = listOf("3", "4", "2", "5"),
            correctAnswer = "3",
            explanationHebrew = "נחלק 940 ÷ 4 = 235! באחדות 5×4=20 (זוכרים 2), בעשרות 3×4+2=14 (כותבים 4 וזוכרים 1), במאות 2×4+1=9.",
            difficulty = Difficulty.CHALLENGING
        ),
        MathQuestion(
            id = "seed_a10_10",
            topicId = TopicCatalog.ARITH_10_MISSING_DIGITS,
            questionText = "גלו את הספרה החסרה באלפים:",
            equationLtr = "[?],420 + 3,580 = 6,000",
            options = listOf("2", "3", "1", "4"),
            correctAnswer = "2",
            explanationHebrew = "6,000 - 3,580 = 2,420! לכן ספרת האלפים החסרה היא 2.",
            difficulty = Difficulty.CHALLENGING
        ),

        // ==========================================
        // תחנה 11: ישר המספרים (שאלות 5–10)
        // ==========================================
        MathQuestion(
            id = "seed_a11_5",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "גררו את הסיכה אל המספר 800 על ישר המספרים (מ-0 עד 1,000):",
            equationLtr = "800",
            options = listOf("800", "700", "850", "900"),
            correctAnswer = "800",
            explanationHebrew = "על הישר מ-0 עד 1,000, המספר 800 נמצא שתי קפיצות של 100 לפני 1,000.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 0, lineMax = 1000, lineStep = 50, lineTarget = 800, lineMode = "DRAG_PIN")
        ),
        MathQuestion(
            id = "seed_a11_6",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "איזה מספר מסומן בסיכה על ישר המספרים (בין 0 ל-500)?",
            equationLtr = "0 ... ? ... 500",
            options = listOf("250", "200", "300", "150"),
            correctAnswer = "250",
            explanationHebrew = "הסיכה נמצאת בדיוק באמצע הקטע שבין 0 ל-500, כלומר ב-250!",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 0, lineMax = 500, lineStep = 50, lineTarget = 250, lineMode = "READ_PIN")
        ),
        MathQuestion(
            id = "seed_a11_7",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "גררו את הסיכה אל המיקום המדויק של המספר 3,400 על ישר המספרים:",
            equationLtr = "3,400",
            options = listOf("3,400", "3,200", "3,500", "3,600"),
            correctAnswer = "3,400",
            explanationHebrew = "בין 3,000 ל-4,000 כל קפיצה של 100 מתקדמת במאה אחת: 4 קפיצות מ-3,000 מביאות אותנו ל-3,400.",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 3000, lineMax = 4000, lineStep = 100, lineTarget = 3400, lineMode = "DRAG_PIN")
        ),
        MathQuestion(
            id = "seed_a11_8",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "איזה מספר מסומן בסיכה על ישר המספרים (בין 4,000 ל-6,000)?",
            equationLtr = "4,000 ... ? ... 6,000",
            options = listOf("5,500", "5,000", "4,500", "5,250"),
            correctAnswer = "5,500",
            explanationHebrew = "אמצע הישר הוא 5,000, והסיכה נמצאת בדיוק באמצע בין 5,000 ל-6,000 -> כלומר 5,500!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 4000, lineMax = 6000, lineStep = 500, lineTarget = 5500, lineMode = "READ_PIN")
        ),
        MathQuestion(
            id = "seed_a11_9",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "גררו את הסיכה אל המיקום המדויק של המספר 7,500 על ישר המספרים (מ-0 עד 10,000):",
            equationLtr = "7,500",
            options = listOf("7,500", "7,000", "8,000", "6,500"),
            correctAnswer = "7,500",
            explanationHebrew = "7,500 נמצא בדיוק באמצע בין 7,000 ל-8,000 (שלושה רבעים מהדרך ל-10,000).",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 0, lineMax = 10000, lineStep = 500, lineTarget = 7500, lineMode = "DRAG_PIN")
        ),
        MathQuestion(
            id = "seed_a11_10",
            topicId = TopicCatalog.ARITH_11_NUMBER_LINE,
            questionText = "הסתכלו על הסיכה שעל הישר (בין 1,000 ל-1,500 בקפיצות של 50). איזה מספר מסומן?",
            equationLtr = "1,000 ... ? ... 1,500",
            options = listOf("1,150", "1,100", "1,250", "1,200"),
            correctAnswer = "1,150",
            explanationHebrew = "הסיכה נמצאת 3 קפיצות של 50 אחרי 1,000: 1,000 + 150 = 1,150.",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.NUMBER_LINE,
            payload = InteractivePayload(lineMin = 1000, lineMax = 1500, lineStep = 50, lineTarget = 1150, lineMode = "READ_PIN")
        ),

        // ==========================================
        // תחנה 12: השבר הפשוט (שאלות 6–10)
        // ==========================================
        MathQuestion(
            id = "seed_a12_6",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "לחצו על משולשי הפיצה כדי לצבוע בדיוק את השבר חמש שישיות:",
            equationLtr = "5/6",
            options = listOf("5/6", "1/6", "5/8", "4/6"),
            correctAnswer = "5/6",
            explanationHebrew = "הפיצה מחולקת ל-6 משולשים שווים (מכנה 6) וצובעים 5 מתוכם (מונה 5) -> 5/6.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(fractionMode = "COLOR_PIZZA", numerator1 = 5, denominator1 = 6)
        ),
        MathQuestion(
            id = "seed_a12_7",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "איזה שבר מייצג החלק הצבוע בפס השברים שלפניכם?",
            equationLtr = "? / ?",
            options = listOf("2/5", "3/5", "2/3", "5/2"),
            correctAnswer = "2/5",
            explanationHebrew = "הפס מחולק ל-5 חלקים שווים (מכנה 5) וצבועים 2 חלקים (מונה 2) -> 2/5.",
            difficulty = Difficulty.EASY,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(fractionMode = "IDENTIFY_BAR", numerator1 = 2, denominator1 = 5)
        ),
        MathQuestion(
            id = "seed_a12_8",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "השוו בין שני פסי השברים בעלי אותו המכנה ובחרו את הסימן המתאים:",
            equationLtr = "3/8 [ ? ] 5/8",
            options = listOf("<", ">", "="),
            correctAnswer = "<",
            explanationHebrew = "כאשר המכנים שווים (שמיניות), השבר בעל המונה הגדול יותר הוא הגדול יותר: 3 שמיניות קטן מ-5 שמיניות!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "COMPARE_BARS",
                numerator1 = 3,
                denominator1 = 8,
                numerator2 = 5,
                denominator2 = 8
            )
        ),
        MathQuestion(
            id = "seed_a12_9",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "מיון מהיר: האם השבר שלוש שישיות (3/6) שווה לחצי (1/2)?",
            equationLtr = "3/6",
            options = listOf("כן, שווה ל-1/2", "לא, שונה מ-1/2"),
            correctAnswer = "כן, שווה ל-1/2",
            explanationHebrew = "המונה 3 הוא בדיוק חצי מהמכנה 6 (3 × 2 = 6), ולכן 3/6 = 1/2!",
            difficulty = Difficulty.MEDIUM,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "HALF_SORT",
                numerator1 = 3,
                denominator1 = 6,
                numerator2 = 1,
                denominator2 = 2
            )
        ),
        MathQuestion(
            id = "seed_a12_10",
            topicId = TopicCatalog.ARITH_12_FRACTIONS,
            questionText = "הסתכלו על שני פסי השברים החופפים. איזה סימן מתאים להשוואה ביניהם?",
            equationLtr = "2/4 [ ? ] 4/8",
            options = listOf("=", ">", "<"),
            correctAnswer = "=",
            explanationHebrew = "גם 2/4 וגם 4/8 שווים בדיוק לחצי (1/2) של השלם, ולכן הם שווים זה לזה!",
            difficulty = Difficulty.CHALLENGING,
            interactionType = InteractionType.FRACTION_VISUAL,
            payload = InteractivePayload(
                fractionMode = "COMPARE_BARS",
                numerator1 = 2,
                denominator1 = 4,
                numerator2 = 4,
                denominator2 = 8
            )
        )
    )
}
