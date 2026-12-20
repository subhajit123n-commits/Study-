package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.LearningStatus
import com.example.data.VocabWord
import com.example.ui.components.ConceptArtworkBanner
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.ExampleSentenceRow
import com.example.ui.components.RelatedWordRow
import com.example.ui.components.SectionCard
import com.example.ui.components.StatusPill
import com.example.ui.theme.FavouriteCoral
import com.example.ui.theme.JetBrainsMonoFont
import com.example.ui.theme.NotoSansBengaliFont
import com.example.ui.theme.StatusDifficultAmber
import com.example.ui.theme.StatusKnownGreen
import com.example.ui.theme.StatusUnknownRed

@Composable
fun CompleteVocabCardScreen(
    word: VocabWord,
    ttsReady: Boolean,
    speechRate: Float,
    activeSpeakingText: String?,
    onRateChange: (Float) -> Unit,
    onSpeak: (String) -> Unit,
    onStatusChange: (LearningStatus) -> Unit,
    onToggleFavourite: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Action Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextButton(
                onClick = onBack,
                modifier = Modifier.testTag("detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back_button)
                )
                Spacer(Modifier.width(4.dp))
                Text(stringResource(R.string.action_back))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (word.status != LearningStatus.UNLEARNED) {
                    StatusPill(word.status)
                    Spacer(Modifier.width(6.dp))
                }
                IconButton(
                    onClick = onToggleFavourite,
                    modifier = Modifier.testTag("detail_favourite_btn")
                ) {
                    Icon(
                        imageVector = if (word.isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = stringResource(R.string.cd_favourite_toggle),
                        tint = if (word.isFavourite) FavouriteCoral else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Bundled Offline Concept Artwork
        ConceptArtworkBanner(word = word)

        // Pronunciation & Audio Speed Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = word.bengaliPronunciation,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = NotoSansBengaliFont,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = word.ipa,
                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFont),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledIconButton(
                        onClick = { onSpeak(word.word) },
                        modifier = Modifier
                            .size(50.dp)
                            .testTag("detail_speak_main_btn"),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Icon(
                            imageVector = if (activeSpeakingText == word.word) Icons.Filled.GraphicEq else Icons.Filled.VolumeUp,
                            contentDescription = stringResource(R.string.cd_listen_pronunciation),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text(word.partOfSpeech) })
                    DifficultyBadge(word.difficulty)
                    if (word.reviewCount > 0) {
                        AssistChip(onClick = {}, label = { Text("${word.reviewCount} reviews") })
                    }
                }

                Spacer(Modifier.height(10.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (ttsReady) "Audio Speed: ${"%.2f".format(speechRate)}x" else "TTS Initializing…",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Slow" to 0.72f, "Normal" to 0.92f, "Fast" to 1.18f).forEach { (label, rate) ->
                            val selected = kotlin.math.abs(speechRate - rate) < 0.06f
                            FilterChip(
                                selected = selected,
                                onClick = { onRateChange(rate) },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
                Slider(
                    value = speechRate,
                    onValueChange = onRateChange,
                    valueRange = 0.5f..1.4f,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Bengali Meaning & Explanation
        SectionCard(
            title = "Meaning & Explanation",
            subtitle = "বাংলা অর্থ ও সহজ ব্যাখ্যা"
        ) {
            Text(
                text = word.bengaliMeanings,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = NotoSansBengaliFont,
                    fontSize = 18.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = word.englishDefinition,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = word.bengaliExplanation,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = NotoSansBengaliFont,
                    lineHeight = 23.sp
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Example Sentences
        SectionCard(
            title = "Example Sentences",
            subtitle = "বাস্তব জীবনের উদাহরণ বাক্য ও বাংলা অনুবাদ"
        ) {
            ExampleSentenceRow(
                number = 1,
                english = word.exampleSentence1,
                bengali = word.exampleTranslation1,
                isSpeaking = activeSpeakingText == word.exampleSentence1,
                onSpeak = { onSpeak(word.exampleSentence1) }
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
            )
            ExampleSentenceRow(
                number = 2,
                english = word.exampleSentence2,
                bengali = word.exampleTranslation2,
                isSpeaking = activeSpeakingText == word.exampleSentence2,
                onSpeak = { onSpeak(word.exampleSentence2) }
            )
        }

        // Synonyms
        SectionCard(
            title = "Synonyms",
            subtitle = "সমার্থক শব্দ (উচ্চারণ, IPA ও অডিওসহ)"
        ) {
            word.synonyms.forEachIndexed { idx, syn ->
                RelatedWordRow(
                    index = idx + 1,
                    item = syn,
                    isSpeaking = activeSpeakingText == syn.word,
                    onSpeak = { onSpeak(syn.word) }
                )
                if (idx < word.synonyms.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 6.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    )
                }
            }
        }

        // Antonyms
        SectionCard(
            title = "Antonyms",
            subtitle = "বিপরীত শব্দ (অথবা প্রাসঙ্গিক নোট)"
        ) {
            if (word.antonyms.isEmpty()) {
                Text(
                    text = word.noDirectAntonymNote ?: "No natural direct antonym available.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = NotoSansBengaliFont),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                word.antonyms.forEachIndexed { idx, ant ->
                    RelatedWordRow(
                        index = idx + 1,
                        item = ant,
                        isSpeaking = activeSpeakingText == ant.word,
                        onSpeak = { onSpeak(ant.word) }
                    )
                    if (idx < word.antonyms.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 6.dp),
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        )
                    }
                }
            }
        }

        // Learning Action Buttons (Persisted in Room)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { onStatusChange(LearningStatus.KNOWN) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("status_known_btn"),
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(horizontal = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = StatusKnownGreen,
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(stringResource(R.string.action_i_know), fontSize = 12.sp, maxLines = 1)
            }
            Button(
                onClick = { onStatusChange(LearningStatus.UNKNOWN) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("status_unknown_btn"),
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(horizontal = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = StatusUnknownRed,
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Filled.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(stringResource(R.string.action_dont_know), fontSize = 12.sp, maxLines = 1)
            }
            Button(
                onClick = { onStatusChange(LearningStatus.DIFFICULT) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("status_difficult_btn"),
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(horizontal = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = StatusDifficultAmber,
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Filled.PriorityHigh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(stringResource(R.string.action_difficult), fontSize = 12.sp, maxLines = 1)
            }
        }

        // Previous / Next Word Navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onPrevious,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("detail_prev_word_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Previous")
            }
            OutlinedButton(
                onClick = onNext,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("detail_next_word_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Next Word")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}
