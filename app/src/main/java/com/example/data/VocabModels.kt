package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale

enum class DifficultyLevel(
    val label: String,
    val bengaliLabel: String,
    val colorHex: Long
) {
    MEDIUM("Medium", "মাঝারি", 0xFF0284C7),
    UPPER_INTERMEDIATE("Upper-Int", "উচ্চ-মাঝারি", 0xFFD97706),
    ADVANCED("Advanced", "উন্নত", 0xFFDC2626)
}

enum class LearningStatus(val label: String, val bengaliLabel: String) {
    UNLEARNED("New", "নতুন"),
    KNOWN("Known", "জানা আছে"),
    UNKNOWN("Practice", "অজানা"),
    DIFFICULT("Difficult", "কঠিন")
}

data class RelatedWord(
    val word: String,
    val bengaliPronunciation: String,
    val ipa: String,
    val bengaliMeaning: String
)

@Entity(tableName = "vocabulary_words")
data class VocabWordEntity(
    @PrimaryKey val id: Int,
    val setNumber: Int,
    val word: String,
    val bengaliPronunciation: String,
    val ipa: String,
    val bengaliMeanings: String,
    val englishDefinition: String,
    val bengaliExplanation: String,
    val partOfSpeech: String,
    val difficulty: String,
    val imageKey: String,
    val exampleSentence1: String,
    val exampleTranslation1: String,
    val exampleSentence2: String,
    val exampleTranslation2: String,
    val synonymsJson: String,
    val antonymsJson: String,
    val noDirectAntonymNote: String? = null,
    val status: String = LearningStatus.UNLEARNED.name,
    val isFavourite: Boolean = false,
    val reviewCount: Int = 0,
    val nextReviewEpochMs: Long = 0L,
    val lastViewedEpochMs: Long = 0L
)

data class VocabWord(
    val id: Int,
    val setNumber: Int,
    val word: String,
    val bengaliPronunciation: String,
    val ipa: String,
    val bengaliMeanings: String,
    val englishDefinition: String,
    val bengaliExplanation: String,
    val partOfSpeech: String,
    val difficulty: DifficultyLevel,
    val imageKey: String,
    val exampleSentence1: String,
    val exampleTranslation1: String,
    val exampleSentence2: String,
    val exampleTranslation2: String,
    val synonyms: List<RelatedWord>,
    val antonyms: List<RelatedWord>,
    val noDirectAntonymNote: String? = null,
    val status: LearningStatus = LearningStatus.UNLEARNED,
    val isFavourite: Boolean = false,
    val reviewCount: Int = 0,
    val nextReviewEpochMs: Long = 0L,
    val lastViewedEpochMs: Long = 0L
)

object RelatedWordJson {
    fun encode(items: List<RelatedWord>): String {
        val array = JSONArray()
        for (item in items) {
            val obj = JSONObject()
                .put("word", item.word)
                .put("bengaliPronunciation", item.bengaliPronunciation)
                .put("ipa", item.ipa)
                .put("bengaliMeaning", item.bengaliMeaning)
            array.put(obj)
        }
        return array.toString()
    }

    fun decode(json: String): List<RelatedWord> {
        if (json.isBlank()) return emptyList()
        return try {
            val array = JSONArray(json)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        RelatedWord(
                            word = obj.optString("word"),
                            bengaliPronunciation = obj.optString("bengaliPronunciation"),
                            ipa = obj.optString("ipa"),
                            bengaliMeaning = obj.optString("bengaliMeaning")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}

fun VocabWordEntity.toDomain(): VocabWord = VocabWord(
    id = id,
    setNumber = setNumber,
    word = word,
    bengaliPronunciation = bengaliPronunciation,
    ipa = ipa,
    bengaliMeanings = bengaliMeanings,
    englishDefinition = englishDefinition,
    bengaliExplanation = bengaliExplanation,
    partOfSpeech = partOfSpeech,
    difficulty = DifficultyLevel.entries.find { it.name == difficulty } ?: DifficultyLevel.MEDIUM,
    imageKey = imageKey,
    exampleSentence1 = exampleSentence1,
    exampleTranslation1 = exampleTranslation1,
    exampleSentence2 = exampleSentence2,
    exampleTranslation2 = exampleTranslation2,
    synonyms = RelatedWordJson.decode(synonymsJson),
    antonyms = RelatedWordJson.decode(antonymsJson),
    noDirectAntonymNote = noDirectAntonymNote,
    status = LearningStatus.entries.find { it.name == status } ?: LearningStatus.UNLEARNED,
    isFavourite = isFavourite,
    reviewCount = reviewCount,
    nextReviewEpochMs = nextReviewEpochMs,
    lastViewedEpochMs = lastViewedEpochMs
)

fun VocabWord.toEntity(): VocabWordEntity = VocabWordEntity(
    id = id,
    setNumber = setNumber,
    word = word,
    bengaliPronunciation = bengaliPronunciation,
    ipa = ipa,
    bengaliMeanings = bengaliMeanings,
    englishDefinition = englishDefinition,
    bengaliExplanation = bengaliExplanation,
    partOfSpeech = partOfSpeech,
    difficulty = difficulty.name,
    imageKey = imageKey,
    exampleSentence1 = exampleSentence1,
    exampleTranslation1 = exampleTranslation1,
    exampleSentence2 = exampleSentence2,
    exampleTranslation2 = exampleTranslation2,
    synonymsJson = RelatedWordJson.encode(synonyms),
    antonymsJson = RelatedWordJson.encode(antonyms),
    noDirectAntonymNote = noDirectAntonymNote,
    status = status.name,
    isFavourite = isFavourite,
    reviewCount = reviewCount,
    nextReviewEpochMs = nextReviewEpochMs,
    lastViewedEpochMs = lastViewedEpochMs
)

object VocabDataValidator {
    private val forbiddenBasicWords = setOf(
        "apple", "book", "water", "beautiful", "happy", "sad", "good", "bad",
        "big", "small", "eat", "drink", "go", "come", "run", "walk", "school",
        "house", "friend", "family"
    )

    fun validateBatch(words: List<VocabWord>): List<String> {
        val issues = mutableListOf<String>()
        val seenWords = mutableSetOf<String>()

        for (w in words) {
            val normalized = w.word.trim().lowercase(Locale.ROOT)
            if (normalized in forbiddenBasicWords) {
                issues.add("BASIC WORD VIOLATION: '${w.word}' is too basic.")
            }
            if (!seenWords.add(normalized)) {
                issues.add("DUPLICATE WORD: '${w.word}' appears more than once.")
            }
            if (w.bengaliPronunciation.isBlank() || w.ipa.isBlank() || w.bengaliMeanings.isBlank()) {
                issues.add("MISSING FIELD: '${w.word}' lacks pronunciation, IPA, or Bengali meaning.")
            }
            if (w.exampleSentence1.isBlank() || w.exampleTranslation1.isBlank() ||
                w.exampleSentence2.isBlank() || w.exampleTranslation2.isBlank()
            ) {
                issues.add("MISSING EXAMPLE: '${w.word}' requires 2 translated example sentences.")
            }
            if (w.synonyms.any { it.bengaliMeaning.isBlank() || it.bengaliPronunciation.isBlank() || it.ipa.isBlank() }) {
                issues.add("INCOMPLETE SYNONYM: '${w.word}' has a synonym missing Bengali/IPA info.")
            }
            if (w.antonyms.isEmpty() && w.noDirectAntonymNote.isNullOrBlank()) {
                issues.add("MISSING ANTONYM NOTE: '${w.word}' must include antonyms or a no-antonym note.")
            }
        }
        return issues
    }
}
