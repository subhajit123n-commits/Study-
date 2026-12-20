package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DifficultyLevel
import com.example.data.LearningStatus
import com.example.data.VocabDataValidator
import com.example.data.VocabMasterDatabase
import com.example.data.VocabRepository
import com.example.data.VocabWord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class NavTab {
    HOME, LEARN, QUIZ, REVISION, DICTIONARY, PROGRESS
}

enum class RevisionFilter(val label: String) {
    ALL("All Queue"),
    FAVOURITES("Favourites"),
    DIFFICULT("Difficult"),
    UNKNOWN("Practice")
}

data class VocabUiState(
    val isLoading: Boolean = true,
    val words: List<VocabWord> = emptyList(),
    val validationIssues: List<String> = emptyList(),
    val currentTab: NavTab = NavTab.HOME,
    val selectedWordId: Int? = null,
    val selectedSetNumber: Int = 1,
    val learnDifficultyFilter: DifficultyLevel? = null,
    val revisionFilter: RevisionFilter = RevisionFilter.ALL,
    val dictionaryQuery: String = "",
    val dictionaryDifficultyFilter: DifficultyLevel? = null,
    val isDarkMode: Boolean = false,
    val speechRate: Float = 0.92f,
    val ttsReady: Boolean = false,
    val activeSpeakingText: String? = null
) {
    val selectedWord: VocabWord?
        get() = selectedWordId?.let { id -> words.find { it.id == id } }

    val availableSetNumbers: List<Int>
        get() = words.map { it.setNumber }.distinct().sorted()
}

class VocabViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: VocabRepository =
        VocabRepository(VocabMasterDatabase.getInstance(application).vocabDao())

    private val _uiState = MutableStateFlow(VocabUiState())
    val uiState: StateFlow<VocabUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            repository.allWords.collect { wordList ->
                val issues = VocabDataValidator.validateBatch(wordList)
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        words = wordList,
                        validationIssues = issues
                    )
                }
            }
        }
    }

    fun selectTab(tab: NavTab) {
        _uiState.update { it.copy(currentTab = tab, selectedWordId = null) }
    }

    fun openWord(wordId: Int) {
        _uiState.update { it.copy(selectedWordId = wordId) }
        viewModelScope.launch {
            repository.markViewed(wordId)
        }
    }

    fun closeWordDetail() {
        _uiState.update { it.copy(selectedWordId = null) }
    }

    fun openAdjacentWord(offset: Int) {
        val state = _uiState.value
        val active = state.selectedWord ?: return
        val sameSet = state.words.filter { it.setNumber == active.setNumber }
        val pool = if (sameSet.size > 1) sameSet else state.words
        val idx = pool.indexOfFirst { it.id == active.id }
        if (idx == -1) return
        val nextIdx = (idx + offset + pool.size) % pool.size
        openWord(pool[nextIdx].id)
    }

    fun selectSet(setNumber: Int) {
        _uiState.update { it.copy(selectedSetNumber = setNumber) }
    }

    fun setLearnDifficultyFilter(level: DifficultyLevel?) {
        _uiState.update { it.copy(learnDifficultyFilter = level) }
    }

    fun setRevisionFilter(filter: RevisionFilter) {
        _uiState.update { it.copy(revisionFilter = filter) }
    }

    fun setDictionaryQuery(query: String) {
        _uiState.update { it.copy(dictionaryQuery = query) }
    }

    fun setDictionaryDifficultyFilter(level: DifficultyLevel?) {
        _uiState.update { it.copy(dictionaryDifficultyFilter = level) }
    }

    fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    fun setTtsReady(ready: Boolean) {
        _uiState.update { it.copy(ttsReady = ready) }
    }

    fun setActiveSpeakingText(text: String?) {
        _uiState.update { it.copy(activeSpeakingText = text) }
    }

    fun setSpeechRate(rate: Float) {
        _uiState.update { it.copy(speechRate = rate.coerceIn(0.5f, 1.4f)) }
    }

    fun updateLearningStatus(wordId: Int, status: LearningStatus) {
        viewModelScope.launch {
            repository.setLearningStatus(wordId, status)
        }
    }

    fun toggleFavourite(wordId: Int) {
        val current = _uiState.value.words.find { it.id == wordId }?.isFavourite ?: return
        viewModelScope.launch {
            repository.toggleFavourite(wordId, current)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetProgress()
        }
    }
}
