package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VocabRepository(private val vocabDao: VocabDao) {

    val allWords: Flow<List<VocabWord>> = vocabDao.observeAllWords()
        .map { entities -> entities.map { it.toDomain() } }

    suspend fun ensureSeeded() {
        if (vocabDao.getWordCount() < VocabSeedRepository.allSeedWords.size) {
            val existingById = mutableMapOf<Int, VocabWordEntity>()
            for (seed in VocabSeedRepository.allSeedWords) {
                val existing = vocabDao.getWordById(seed.id)
                existingById[seed.id] = if (existing != null) {
                    seed.toEntity().copy(
                        status = existing.status,
                        isFavourite = existing.isFavourite,
                        reviewCount = existing.reviewCount,
                        nextReviewEpochMs = existing.nextReviewEpochMs,
                        lastViewedEpochMs = existing.lastViewedEpochMs
                    )
                } else {
                    seed.toEntity()
                }
            }
            vocabDao.insertAll(existingById.values.toList())
        }
    }

    suspend fun setLearningStatus(wordId: Int, newStatus: LearningStatus) {
        val now = System.currentTimeMillis()
        val intervalMs = when (newStatus) {
            LearningStatus.KNOWN -> 7L * 24L * 60L * 60L * 1000L
            LearningStatus.DIFFICULT -> 12L * 60L * 60L * 1000L
            LearningStatus.UNKNOWN -> 4L * 60L * 60L * 1000L
            LearningStatus.UNLEARNED -> 0L
        }
        vocabDao.updateLearningStatus(
            id = wordId,
            status = newStatus.name,
            nextReviewMs = if (intervalMs > 0L) now + intervalMs else 0L,
            viewedMs = now
        )
    }

    suspend fun toggleFavourite(wordId: Int, currentIsFav: Boolean) {
        vocabDao.updateFavourite(wordId, !currentIsFav)
    }

    suspend fun markViewed(wordId: Int) {
        vocabDao.updateLastViewed(wordId, System.currentTimeMillis())
    }

    suspend fun resetProgress() {
        vocabDao.resetAllProgress()
    }
}
