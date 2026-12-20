package com.example

import com.example.data.VocabDataValidator
import com.example.data.VocabSeedRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VocabDataValidatorTest {
    @Test
    fun allSeedWordsPassQualityValidator() {
        val words = VocabSeedRepository.allSeedWords
        val issues = VocabDataValidator.validateBatch(words)
        assertTrue("Expected zero validation issues, found: $issues", issues.isEmpty())
    }

    @Test
    fun seedContainsUniqueIdsAndCompleteSet1() {
        val words = VocabSeedRepository.allSeedWords
        assertEquals(words.size, words.map { it.id }.distinct().size)
        assertEquals(25, words.count { it.setNumber == 1 })
        assertEquals(10, words.count { it.setNumber == 2 })
    }
}
