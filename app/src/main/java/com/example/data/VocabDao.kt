package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabDao {
    @Query("SELECT * FROM vocabulary_words ORDER BY setNumber ASC, id ASC")
    fun observeAllWords(): Flow<List<VocabWordEntity>>

    @Query("SELECT COUNT(*) FROM vocabulary_words")
    suspend fun getWordCount(): Int

    @Query("SELECT * FROM vocabulary_words WHERE id = :id LIMIT 1")
    suspend fun getWordById(id: Int): VocabWordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<VocabWordEntity>)

    @Update
    suspend fun updateWord(word: VocabWordEntity)

    @Query(
        "UPDATE vocabulary_words SET status = :status, reviewCount = reviewCount + 1, " +
            "nextReviewEpochMs = :nextReviewMs, lastViewedEpochMs = :viewedMs WHERE id = :id"
    )
    suspend fun updateLearningStatus(
        id: Int,
        status: String,
        nextReviewMs: Long,
        viewedMs: Long
    )

    @Query("UPDATE vocabulary_words SET isFavourite = :isFav WHERE id = :id")
    suspend fun updateFavourite(id: Int, isFav: Boolean)

    @Query("UPDATE vocabulary_words SET lastViewedEpochMs = :viewedMs WHERE id = :id")
    suspend fun updateLastViewed(id: Int, viewedMs: Long)

    @Query("UPDATE vocabulary_words SET status = 'UNLEARNED', isFavourite = 0, reviewCount = 0, nextReviewEpochMs = 0, lastViewedEpochMs = 0")
    suspend fun resetAllProgress()
}
