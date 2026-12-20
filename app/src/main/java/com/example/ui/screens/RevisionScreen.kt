package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LearningStatus
import com.example.data.VocabWord
import com.example.ui.RevisionFilter
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.VocabListCard
import com.example.ui.theme.JetBrainsMonoFont
import com.example.ui.theme.NotoSansBengaliFont
import com.example.ui.theme.StatusKnownGreen

@Composable
fun RevisionScreen(
    words: List<VocabWord>,
    selectedFilter: RevisionFilter,
    activeSpeakingText: String?,
    onSelectFilter: (RevisionFilter) -> Unit,
    onOpenWord: (VocabWord) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleFavourite: (Int) -> Unit,
    onUpdateStatus: (Int, LearningStatus) -> Unit,
    onGoToLearn: () -> Unit
) {
    val queue = remember(words, selectedFilter) {
        when (selectedFilter) {
            RevisionFilter.ALL -> words.filter {
                it.status == LearningStatus.DIFFICULT || it.status == LearningStatus.UNKNOWN || it.isFavourite
            }
            RevisionFilter.FAVOURITES -> words.filter { it.isFavourite }
            RevisionFilter.DIFFICULT -> words.filter { it.status == LearningStatus.DIFFICULT }
            RevisionFilter.UNKNOWN -> words.filter { it.status == LearningStatus.UNKNOWN }
        }
    }

    var flashcardMode by remember { mutableStateOf(false) }
    var cardIndex by remember(selectedFilter, queue.size) { mutableIntStateOf(0) }
    var isFlipped by remember(cardIndex, selectedFilter) { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Revision & Favourites",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Spaced repetition queue (${queue.size} words)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (queue.isNotEmpty()) {
                    FilterChip(
                        selected = flashcardMode,
                        onClick = { flashcardMode = !flashcardMode },
                        label = { Text(if (flashcardMode) "List" else "Flashcards") },
                        leadingIcon = {
                            Icon(
                                imageVector = if (flashcardMode) Icons.Outlined.ViewAgenda else Icons.Filled.Style,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("revision_flashcard_toggle")
                    )
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(RevisionFilter.entries) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { onSelectFilter(filter) },
                        label = { Text(filter.label) },
                        modifier = Modifier.testTag("revision_filter_${filter.name.lowercase()}")
                    )
                }
            }
        }

        if (queue.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.AutoAwesome,
                    title = stringResource(R.string.empty_revision_title),
                    body = stringResource(R.string.empty_revision_body),
                    actionLabel = stringResource(R.string.action_start_learning),
                    onAction = onGoToLearn
                )
            }
        } else if (flashcardMode) {
            item {
                val safeIndex = cardIndex.coerceIn(0, queue.lastIndex)
                val word = queue[safeIndex]
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Card ${safeIndex + 1} of ${queue.size} • Tap card to flip",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isFlipped) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                            else MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .testTag("revision_flashcard_surface")
                            .clickable { isFlipped = !isFlipped }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (!isFlipped) {
                                DifficultyBadge(word.difficulty)
                                Spacer(Modifier.height(14.dp))
                                Text(
                                    text = word.word,
                                    style = MaterialTheme.typography.displaySmall,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = word.ipa,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFont),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(16.dp))
                                FilledIconButton(
                                    onClick = { onSpeak(word.word) },
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Icon(
                                        Icons.Filled.VolumeUp,
                                        contentDescription = stringResource(R.string.cd_listen_pronunciation),
                                        tint = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            } else {
                                Text(
                                    text = word.bengaliPronunciation,
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = NotoSansBengaliFont),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = word.bengaliMeanings,
                                    style = MaterialTheme.typography.titleLarge.copy(fontFamily = NotoSansBengaliFont),
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    text = word.exampleSentence1,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                isFlipped = false
                                cardIndex = (safeIndex + 1) % queue.size
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Keep Practicing")
                        }
                        Button(
                            onClick = {
                                onUpdateStatus(word.id, LearningStatus.KNOWN)
                                isFlipped = false
                                cardIndex = if (queue.size <= 1) 0 else safeIndex % (queue.size - 1)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = StatusKnownGreen
                            )
                        ) {
                            Text("Mastered")
                        }
                    }
                    OutlinedButton(
                        onClick = { onOpenWord(word) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Open Full Word Card")
                    }
                }
            }
        } else {
            items(queue, key = { it.id }) { word ->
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
