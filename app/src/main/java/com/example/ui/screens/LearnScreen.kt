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
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DifficultyLevel
import com.example.data.LearningStatus
import com.example.data.VocabWord
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.VocabListCard
import com.example.ui.theme.NotoSansBengaliFont
import com.example.ui.theme.StatusKnownGreen

@Composable
fun LearnScreen(
    words: List<VocabWord>,
    selectedSet: Int,
    difficultyFilter: DifficultyLevel?,
    activeSpeakingText: String?,
    onSelectSet: (Int) -> Unit,
    onSelectDifficulty: (DifficultyLevel?) -> Unit,
    onOpenWord: (VocabWord) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleFavourite: (Int) -> Unit
) {
    val setWords = remember(words, selectedSet) {
        words.filter { it.setNumber == selectedSet }
    }
    val filteredWords = remember(setWords, difficultyFilter) {
        if (difficultyFilter == null) setWords
        else setWords.filter { it.difficulty == difficultyFilter }
    }
    val setLearnedCount = setWords.count { it.status == LearningStatus.KNOWN }
    val loadedSets = remember(words) { words.map { it.setNumber }.distinct().sorted() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Vocabulary Sets",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Medium (Sets 1–40) • Upper-Int (41–68) • Advanced (69–100)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Set Selector Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items((1..6).toList()) { setNum ->
                    val count = words.count { it.setNumber == setNum }
                    val isLoaded = setNum in loadedSets
                    val label = if (isLoaded) "Set $setNum ($count/25)" else "Set $setNum"
                    FilterChip(
                        selected = selectedSet == setNum,
                        onClick = { onSelectSet(setNum) },
                        label = { Text(label, maxLines = 1) },
                        enabled = isLoaded,
                        modifier = Modifier.testTag("learn_set_chip_$setNum"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }

        // Current Set Progress Summary
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Set $selectedSet Progress",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = if (selectedSet == 1) "মাঝারি থেকে উচ্চ-মাঝারি শব্দভাণ্ডার"
                                else "উচ্চ-মাঝারি ও উন্নত শব্দভাণ্ডার (প্রিভিউ)",
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = NotoSansBengaliFont),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "$setLearnedCount / ${setWords.size}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = StatusKnownGreen
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = {
                            if (setWords.isEmpty()) 0f
                            else (setLearnedCount.toFloat() / setWords.size).coerceIn(0f, 1f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = StatusKnownGreen,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }
        }

        // Difficulty Filter Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = difficultyFilter == null,
                        onClick = { onSelectDifficulty(null) },
                        label = { Text("All (${setWords.size})") }
                    )
                }
                items(DifficultyLevel.entries) { level ->
                    val count = setWords.count { it.difficulty == level }
                    if (count > 0) {
                        FilterChip(
                            selected = difficultyFilter == level,
                            onClick = {
                                onSelectDifficulty(if (difficultyFilter == level) null else level)
                            },
                            label = { Text("${level.label} ($count)") }
                        )
                    }
                }
            }
        }

        if (filteredWords.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.MenuBook,
                    title = "No Words Match Filter",
                    body = "Select 'All' or choose another set to continue learning.",
                    actionLabel = "Clear Filter",
                    onAction = { onSelectDifficulty(null) }
                )
            }
        } else {
            items(filteredWords, key = { it.id }) { word ->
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
