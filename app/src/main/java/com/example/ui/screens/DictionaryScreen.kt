package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DifficultyLevel
import com.example.data.VocabWord
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.VocabListCard
import java.util.Locale

@Composable
fun DictionaryScreen(
    words: List<VocabWord>,
    query: String,
    difficultyFilter: DifficultyLevel?,
    activeSpeakingText: String?,
    onQueryChange: (String) -> Unit,
    onDifficultyChange: (DifficultyLevel?) -> Unit,
    onOpenWord: (VocabWord) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleFavourite: (Int) -> Unit
) {
    val filtered = remember(words, query, difficultyFilter) {
        val byDifficulty = if (difficultyFilter == null) words else words.filter { it.difficulty == difficultyFilter }
        if (query.isBlank()) byDifficulty
        else {
            val q = query.trim().lowercase(Locale.ROOT)
            byDifficulty.filter { w ->
                w.word.lowercase(Locale.ROOT).contains(q) ||
                    w.bengaliPronunciation.contains(q) ||
                    w.bengaliMeanings.contains(q) ||
                    w.englishDefinition.lowercase(Locale.ROOT).contains(q) ||
                    w.synonyms.any {
                        it.word.lowercase(Locale.ROOT).contains(q) || it.bengaliMeaning.contains(q)
                    } ||
                    w.antonyms.any {
                        it.word.lowercase(Locale.ROOT).contains(q) || it.bengaliMeaning.contains(q)
                    }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(14.dp))
        Text(
            text = "Offline Dictionary",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Search English, বাংলা, synonyms & antonyms instantly offline",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("dictionary_search_input"),
            placeholder = { Text(stringResource(R.string.search_placeholder)) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Filled.Close, contentDescription = "Clear search")
                    }
                }
            },
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            )
        )

        Spacer(Modifier.height(10.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = difficultyFilter == null,
                    onClick = { onDifficultyChange(null) },
                    label = { Text("All (${words.size})") }
                )
            }
            items(DifficultyLevel.entries) { level ->
                FilterChip(
                    selected = difficultyFilter == level,
                    onClick = {
                        onDifficultyChange(if (difficultyFilter == level) null else level)
                    },
                    label = { Text(level.label) }
                )
            }
        }

        Spacer(Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "${filtered.size} result${if (filtered.size == 1) "" else "s"}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (filtered.isEmpty()) {
                item {
                    EmptyStateCard(
                        icon = Icons.Outlined.SearchOff,
                        title = stringResource(R.string.empty_search_title),
                        body = stringResource(R.string.empty_search_body),
                        actionLabel = "Reset Search",
                        onAction = {
                            onQueryChange("")
                            onDifficultyChange(null)
                        }
                    )
                }
            } else {
                items(filtered, key = { it.id }) { word ->
                    VocabListCard(
                        word = word,
                        onClick = { onOpenWord(word) },
                        onSpeak = { onSpeak(word.word) },
                        onToggleFavourite = { onToggleFavourite(word.id) },
                        isSpeaking = activeSpeakingText == word.word
                    )
                }
            }
        }
    }
}
