package com.heshbon.mivdak.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface HeshbonDao {
    @Query("SELECT COUNT(*) FROM questions")
    suspend fun countAllQuestions(): Int

    @Query("SELECT COUNT(*) FROM questions WHERE isAiGenerated = 0")
    suspend fun countSeedQuestions(): Int

    @Query("SELECT COUNT(*) FROM questions WHERE topicId = :topicId AND isAiGenerated = 1")
    suspend fun countAiQuestionsForTopic(topicId: String): Int

    @Query("SELECT * FROM questions WHERE topicId = :topicId ORDER BY isAiGenerated DESC, createdAtEpochMs DESC")
    suspend fun getQuestionsByTopic(topicId: String): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE topicId = :topicId AND difficultyName = :difficulty ORDER BY isAiGenerated DESC, createdAtEpochMs DESC")
    suspend fun getQuestionsByTopicAndDifficulty(topicId: String, difficulty: String): List<QuestionEntity>

    @Query("SELECT * FROM questions")
    suspend fun getAllQuestions(): List<QuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    @Query("SELECT * FROM topic_progress")
    fun observeAllProgress(): Flow<List<TopicProgressEntity>>

    @Query("SELECT * FROM topic_progress")
    suspend fun getAllProgressSnapshot(): List<TopicProgressEntity>

    @Query("SELECT * FROM topic_progress WHERE topicId = :topicId LIMIT 1")
    suspend fun getProgressForTopic(topicId: String): TopicProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: TopicProgressEntity)

    @Query("DELETE FROM topic_progress")
    suspend fun clearAllProgress()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamResult(result: ExamResultEntity)

    @Query("SELECT * FROM exam_results ORDER BY completedAtEpochMs DESC LIMIT 20")
    fun observeRecentExams(): Flow<List<ExamResultEntity>>
}

@Database(
    entities = [
        QuestionEntity::class,
        TopicProgressEntity::class,
        ExamResultEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class HeshbonDatabase : RoomDatabase() {
    abstract fun dao(): HeshbonDao

    companion object {
        @Volatile
        private var INSTANCE: HeshbonDatabase? = null

        fun getInstance(context: Context): HeshbonDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HeshbonDatabase::class.java,
                    "heshbon_mivdak_v1.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
