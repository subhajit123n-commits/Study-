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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DifficultyLevel
import com.example.data.LearningStatus
import com.example.data.VocabWord
import com.example.ui.components.SectionCard
import com.example.ui.theme.JetBrainsMonoFont
import com.example.ui.theme.StatusDifficultAmber
import com.example.ui.theme.StatusKnownGreen
import com.example.ui.theme.StatusUnknownRed

@Composable
fun ProgressScreen(
    words: List<VocabWord>,
    onResetProgress: () -> Unit
) {
    var showResetDialog by remember { mutableStateOf(false) }

    val known = words.count { it.status == LearningStatus.KNOWN }
    val difficult = words.count { it.status == LearningStatus.DIFFICULT }
    val unknown = words.count { it.status == LearningStatus.UNKNOWN }
    val unlearned = words.count { it.status == LearningStatus.UNLEARNED }
    val favs = words.count { it.isFavourite }
    val totalReviews = words.sumOf { it.reviewCount }
    val total = words.size.coerceAtLeast(1)

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Learning Progress?") },
            text = {
                Text("This clears all Known, Difficult, Don't Know, review counts, and Favourite marks stored on this device.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = StatusUnknownRed)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Learning Progress",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Stored offline in local Room database",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Top Summary Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProgressHeroMetric(
                    label = "Mastered",
                    value = "$known",
                    subtitle = "of ${words.size} loaded",
                    accent = StatusKnownGreen,
                    modifier = Modifier.weight(1f)
                )
                ProgressHeroMetric(
                    label = "Reviews",
                    value = "$totalReviews",
                    subtitle = "$favs favourites",
                    accent = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Curriculum Target
        item {
            SectionCard(title = "Curriculum Milestone") {
                ProgressBarRow(
                    label = "Loaded Words (${words.size} / 2,500 Target)",
                    fraction = (words.size.toFloat() / 2500f).coerceIn(0f, 1f),
                    trailing = "${words.size} words",
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(12.dp))
                ProgressBarRow(
                    label = "Set 1 Completed (25 / 25) • Set 2 Preview (10 / 25)",
                    fraction = (known.toFloat() / total).coerceIn(0f, 1f),
                    trailing = "${((known.toFloat() / total) * 100).toInt()}% mastered",
                    color = StatusKnownGreen
                )
            }
        }

        // Status Breakdown
        item {
            SectionCard(title = "Status Breakdown") {
                ProgressBarRow("Known", known.toFloat() / total, "$known", StatusKnownGreen)
                Spacer(Modifier.height(10.dp))
                ProgressBarRow("Difficult", difficult.toFloat() / total, "$difficult", StatusDifficultAmber)
                Spacer(Modifier.height(10.dp))
                ProgressBarRow("Needs Practice", unknown.toFloat() / total, "$unknown", StatusUnknownRed)
                Spacer(Modifier.height(10.dp))
                ProgressBarRow(
                    "Unlearned",
                    unlearned.toFloat() / total,
                    "$unlearned",
                    MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Difficulty Tier Mastery
        item {
            SectionCard(title = "Mastery by Difficulty Level") {
                DifficultyLevel.entries.forEachIndexed { idx, level ->
                    val tierWords = words.filter { it.difficulty == level }
                    val tierKnown = tierWords.count { it.status == LearningStatus.KNOWN }
                    val frac = if (tierWords.isEmpty()) 0f else tierKnown.toFloat() / tierWords.size
                    ProgressBarRow(
                        label = "${level.label} (${level.bengaliLabel})",
                        fraction = frac,
                        trailing = "$tierKnown / ${tierWords.size}",
                        color = Color(level.colorHex)
                    )
                    if (idx < DifficultyLevel.entries.lastIndex) {
                        Spacer(Modifier.height(12.dp))
                    }
                }
            }
        }

        // Reset Button
        item {
            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("progress_reset_btn"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusUnknownRed)
            ) {
                Text("Reset Saved Progress")
            }
        }
    }
}

@Composable
private fun ProgressHeroMetric(
    label: String,
    value: String,
    subtitle: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.displaySmall.copy(fontFamily = JetBrainsMonoFont),
                color = accent
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ProgressBarRow(
    label: String,
    fraction: Float,
    trailing: String,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = trailing,
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFont),
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { fraction.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}
