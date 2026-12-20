package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.audio.TtsPronunciationEngine
import com.example.ui.NavTab
import com.example.ui.VocabViewModel
import com.example.ui.screens.CompleteVocabCardScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.RevisionScreen
import com.example.ui.theme.VocabMasterTheme

private data class NavDestination(
    val tab: NavTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val appDestinations = listOf(
    NavDestination(NavTab.HOME, R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home),
    NavDestination(NavTab.LEARN, R.string.nav_learn, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    NavDestination(NavTab.QUIZ, R.string.nav_quiz, Icons.Filled.Quiz, Icons.Outlined.Quiz),
    NavDestination(NavTab.REVISION, R.string.nav_revision, Icons.Filled.Refresh, Icons.Outlined.Refresh),
    NavDestination(NavTab.DICTIONARY, R.string.nav_dictionary, Icons.Filled.Search, Icons.Outlined.Search),
    NavDestination(NavTab.PROGRESS, R.string.nav_progress, Icons.Filled.BarChart, Icons.Outlined.BarChart)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VocabMasterApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabMasterApp(viewModel: VocabViewModel = viewModel()) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val ttsEngine = remember {
        TtsPronunciationEngine(
            context = context,
            onStatusChange = { ready -> viewModel.setTtsReady(ready) },
            onSpeakingChange = { text -> viewModel.setActiveSpeakingText(text) }
        )
    }

    DisposableEffect(Unit) {
        onDispose { ttsEngine.shutdown() }
    }

    VocabMasterTheme(darkTheme = state.isDarkMode) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    TopAppBar(
                        title = {
                            Column {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 19.sp
                                )
                                Text(
                                    text = stringResource(R.string.app_subtitle),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { viewModel.toggleDarkMode() },
                                modifier = Modifier.testTag("theme_toggle_button")
                            ) {
                                Icon(
                                    imageVector = if (state.isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                    contentDescription = stringResource(R.string.cd_toggle_theme)
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                            appDestinations.forEach { dest ->
                                val selected = state.currentTab == dest.tab && state.selectedWord == null
                                val label = stringResource(dest.labelRes)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            maxLines = 1,
                                            fontSize = 10.sp
                                        )
                                    },
                                    modifier = Modifier.testTag("nav_tab_${dest.tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            appDestinations.forEach { dest ->
                                val selected = state.currentTab == dest.tab && state.selectedWord == null
                                val label = stringResource(dest.labelRes)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = { Text(label, maxLines = 1, fontSize = 10.sp) },
                                    modifier = Modifier.testTag("rail_tab_${dest.tab.name.lowercase()}")
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 760.dp)
                        ) {
                            val activeWord = state.selectedWord
                            when {
                                state.isLoading -> {
                                    Column(
                                        modifier = Modifier.fillMaxSize(),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }

                                activeWord != null -> {
                                    CompleteVocabCardScreen(
                                        word = activeWord,
                                        ttsReady = state.ttsReady,
                                        speechRate = state.speechRate,
                                        activeSpeakingText = state.activeSpeakingText,
                                        onRateChange = {
                                            viewModel.setSpeechRate(it)
                                            ttsEngine.setRate(it)
                                        },
                                        onSpeak = { ttsEngine.speak(it) },
                                        onStatusChange = { status ->
                                            viewModel.updateLearningStatus(activeWord.id, status)
                                        },
                                        onToggleFavourite = { viewModel.toggleFavourite(activeWord.id) },
                                        onPrevious = { viewModel.openAdjacentWord(-1) },
                                        onNext = { viewModel.openAdjacentWord(1) },
                                        onBack = { viewModel.closeWordDetail() }
                                    )
                                }

                                else -> when (state.currentTab) {
                                    NavTab.HOME -> HomeScreen(
                                        words = state.words,
                                        validationIssues = state.validationIssues,
                                        activeSpeakingText = state.activeSpeakingText,
                                        onOpenWord = { viewModel.openWord(it.id) },
                                        onSpeak = { ttsEngine.speak(it) },
                                        onToggleFavourite = { viewModel.toggleFavourite(it) },
                                        onGoToLearn = { viewModel.selectTab(NavTab.LEARN) },
                                        onGoToQuiz = { viewModel.selectTab(NavTab.QUIZ) },
                                        onGoToRevision = { viewModel.selectTab(NavTab.REVISION) }
                                    )

                                    NavTab.LEARN -> LearnScreen(
                                        words = state.words,
                                        selectedSet = state.selectedSetNumber,
                                        difficultyFilter = state.learnDifficultyFilter,
                                        activeSpeakingText = state.activeSpeakingText,
                                        onSelectSet = { viewModel.selectSet(it) },
                                        onSelectDifficulty = { viewModel.setLearnDifficultyFilter(it) },
                                        onOpenWord = { viewModel.openWord(it.id) },
                                        onSpeak = { ttsEngine.speak(it) },
                                        onToggleFavourite = { viewModel.toggleFavourite(it) }
                                    )

                                    NavTab.QUIZ -> QuizScreen(
                                        words = state.words,
                                        onSpeak = { ttsEngine.speak(it) },
                                        onMarkStatus = { id, status ->
                                            viewModel.updateLearningStatus(id, status)
                                        }
                                    )

                                    NavTab.REVISION -> RevisionScreen(
                                        words = state.words,
                                        selectedFilter = state.revisionFilter,
                                        activeSpeakingText = state.activeSpeakingText,
                                        onSelectFilter = { viewModel.setRevisionFilter(it) },
                                        onOpenWord = { viewModel.openWord(it.id) },
                                        onSpeak = { ttsEngine.speak(it) },
                                        onToggleFavourite = { viewModel.toggleFavourite(it) },
                                        onUpdateStatus = { id, status ->
                                            viewModel.updateLearningStatus(id, status)
                                        },
                                        onGoToLearn = { viewModel.selectTab(NavTab.LEARN) }
                                    )

                                    NavTab.DICTIONARY -> DictionaryScreen(
                                        words = state.words,
                                        query = state.dictionaryQuery,
                                        difficultyFilter = state.dictionaryDifficultyFilter,
                                        activeSpeakingText = state.activeSpeakingText,
                                        onQueryChange = { viewModel.setDictionaryQuery(it) },
                                        onDifficultyChange = { viewModel.setDictionaryDifficultyFilter(it) },
                                        onOpenWord = { viewModel.openWord(it.id) },
                                        onSpeak = { ttsEngine.speak(it) },
                                        onToggleFavourite = { viewModel.toggleFavourite(it) }
                                    )

                                    NavTab.PROGRESS -> ProgressScreen(
                                        words = state.words,
                                        onResetProgress = { viewModel.resetAllProgress() }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
