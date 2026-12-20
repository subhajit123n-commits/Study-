package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LearningStatus
import com.example.data.VocabWord
import com.example.ui.components.DifficultyBadge
import com.example.ui.theme.JetBrainsMonoFont
import com.example.ui.theme.NotoSansBengaliFont
import com.example.ui.theme.StatusDifficultAmber
import com.example.ui.theme.StatusKnownGreen
import com.example.ui.theme.StatusKnownSoftDark
import com.example.ui.theme.StatusKnownSoftLight
import com.example.ui.theme.StatusUnknownRed
import com.example.ui.theme.StatusUnknownSoftDark
import com.example.ui.theme.StatusUnknownSoftLight

private const val QUIZ_SESSION_SIZE = 10

@Composable
fun QuizScreen(
    words: List<VocabWord>,
    onSpeak: (String) -> Unit,
    onMarkStatus: (Int, LearningStatus) -> Unit
) {
    if (words.size < 4) return

    var sessionSeed by remember { mutableIntStateOf(0) }
    val sessionWords = remember(sessionSeed, words.size) {
        words.shuffled().take(QUIZ_SESSION_SIZE.coerceAtMost(words.size))
    }

    var questionIndex by remember(sessionSeed) { mutableIntStateOf(0) }
    var selectedAnswer by remember(sessionSeed) { mutableStateOf<String?>(null) }
    var score by remember(sessionSeed) { mutableIntStateOf(0) }
    var streak by remember(sessionSeed) { mutableIntStateOf(0) }
    var bestStreak by remember(sessionSeed) { mutableIntStateOf(0) }
    var isCompleted by remember(sessionSeed) { mutableStateOf(false) }

    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    if (isCompleted) {
        val percent = ((score.toFloat() / sessionWords.size) * 100).toInt()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = StatusDifficultAmber,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "Quiz Complete!",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "You scored $score out of ${sessionWords.size} ($percent%)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Best streak: $bestStreak in a row",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(22.dp))
                    Button(
                        onClick = { sessionSeed++ },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("quiz_retry_button")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.action_retry_quiz))
                    }
                }
            }
        }
        return
    }

    val currentWord = sessionWords[questionIndex]
    val correctOption = remember(currentWord.id) {
        currentWord.bengaliMeanings.substringBefore(",").trim()
    }
    val options = remember(sessionSeed, questionIndex) {
        val distractors = words
            .filter { it.id != currentWord.id }
            .map { it.bengaliMeanings.substringBefore(",").trim() }
            .distinct()
            .filter { it != correctOption }
            .shuffled()
            .take(3)
        (distractors + correctOption).shuffled()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header & Score Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "EN → BN Quiz",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Question ${questionIndex + 1} of ${sessionWords.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (streak >= 2) {
                    Surface(
                        color = StatusDifficultAmber.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Filled.LocalFireDepartment,
                                contentDescription = null,
                                tint = StatusDifficultAmber,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(3.dp))
                            Text(
                                text = "$streak",
                                style = MaterialTheme.typography.labelMedium,
                                color = StatusDifficultAmber
                            )
                        }
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Score: $score",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        LinearProgressIndicator(
            progress = { ((questionIndex + if (selectedAnswer != null) 1 else 0).toFloat() / sessionWords.size).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        // Question Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = currentWord.partOfSpeech,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    DifficultyBadge(currentWord.difficulty)
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Select the best Bengali meaning for:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = currentWord.word,
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    FilledIconButton(
                        onClick = { onSpeak(currentWord.word) },
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    ) {
                        Icon(
                            Icons.Filled.VolumeUp,
                            contentDescription = stringResource(R.string.cd_listen_pronunciation)
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${currentWord.bengaliPronunciation}  •  ${currentWord.ipa}",
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFont),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Answer Options
        options.forEachIndexed { idx, option ->
            val isCorrect = option == correctOption
            val isSelected = option == selectedAnswer
            val containerColor = when {
                selectedAnswer == null -> MaterialTheme.colorScheme.surface
                isCorrect -> if (isDark) StatusKnownSoftDark else StatusKnownSoftLight
                isSelected -> if (isDark) StatusUnknownSoftDark else StatusUnknownSoftLight
                else -> MaterialTheme.colorScheme.surface
            }
            val borderColor = when {
                selectedAnswer == null -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                isCorrect -> StatusKnownGreen
                isSelected -> StatusUnknownRed
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = containerColor),
                border = BorderStroke(if (selectedAnswer != null && (isCorrect || isSelected)) 1.5.dp else 1.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quiz_option_$idx")
                    .clickable(enabled = selectedAnswer == null) {
                        selectedAnswer = option
                        if (isCorrect) {
                            score++
                            streak++
                            if (streak > bestStreak) bestStreak = streak
                            onMarkStatus(currentWord.id, LearningStatus.KNOWN)
                        } else {
                            streak = 0
                            onMarkStatus(currentWord.id, LearningStatus.DIFFICULT)
                        }
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = NotoSansBengaliFont,
                            fontWeight = if (selectedAnswer != null && (isCorrect || isSelected)) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (selectedAnswer != null && isCorrect) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = "Correct",
                            tint = StatusKnownGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Explanation & Next Button
        AnimatedVisibility(visible = selectedAnswer != null) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (selectedAnswer == correctOption) "Correct! Saved as Known."
                            else "Added to Difficult queue for revision.",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selectedAnswer == correctOption) StatusKnownGreen else StatusDifficultAmber
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = currentWord.bengaliExplanation,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = NotoSansBengaliFont),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onSpeak(currentWord.exampleSentence1) },
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Example")
                    }
                    Button(
                        onClick = {
                            if (questionIndex + 1 >= sessionWords.size) {
                                isCompleted = true
                            } else {
                                selectedAnswer = null
                                questionIndex++
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Text(
                            if (questionIndex + 1 >= sessionWords.size) "See Summary"
                            else stringResource(R.string.action_next_question)
                        )
                    }
                }
            }
        }
    }
}
