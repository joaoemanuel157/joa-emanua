package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.catalog.AssessmentsCatalog
import com.example.catalog.CoursesRepository
import com.example.catalog.EnglishLessonsRepository
import com.example.catalog.ExercisesRepository
import com.example.catalog.PositionsCatalog
import com.example.catalog.SessionsRepository
import com.example.data.AthleteRepository
import com.example.firebase.authStateFlow
import com.example.firebase.configureAppCheck
import com.example.firebase.signOutUser
import com.example.model.AthleteProfile
import com.example.model.EquipmentMode
import com.example.ui.components.ErrorRetryCard
import com.example.ui.components.ExerciseDetailScreen
import com.example.ui.screens.AssessmentDetailScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CoachAiScreen
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.EnglishLessonDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.PositionDetailScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RoutineScreen
import com.example.ui.screens.SessionDetailScreen
import com.example.ui.theme.FootballEliteTheme
import com.example.viewmodel.AthleteViewModel
import com.example.viewmodel.CoachAiViewModel
import com.example.viewmodel.UiState
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

private object AppRoutes {
    const val HOME = "home"
    const val LIBRARY = "library"
    const val ROUTINE = "routine"
    const val COACH_AI = "coach_ai"
    const val PROFILE = "profile"
    const val EXERCISE_DETAIL = "exercise/{exerciseId}"
    const val SESSION_DETAIL = "session/{sessionId}"
    const val COURSE_DETAIL = "course/{courseId}"
    const val POSITION_DETAIL = "position/{positionCode}"
    const val ASSESSMENT_DETAIL = "assessment/{assessmentId}"
    const val ENGLISH_DETAIL = "english/{lessonId}"

    fun exercise(id: String) = "exercise/$id"
    fun session(id: String) = "session/$id"
    fun course(id: String) = "course/$id"
    fun position(code: String) = "position/$code"
    fun assessment(id: String) = "assessment/$id"
    fun english(id: String) = "english/$id"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val tag: String
)

private val mainTabs = listOf(
    BottomNavTab(AppRoutes.HOME, "Início", Icons.Filled.Home, "nav_home"),
    BottomNavTab(AppRoutes.LIBRARY, "Biblioteca", Icons.Filled.MenuBook, "nav_library"),
    BottomNavTab(AppRoutes.ROUTINE, "Rotina", Icons.Filled.CalendarMonth, "nav_routine"),
    BottomNavTab(AppRoutes.COACH_AI, "Coach AI", Icons.Filled.AutoAwesome, "nav_coach_ai"),
    BottomNavTab(AppRoutes.PROFILE, "Perfil", Icons.Filled.Person, "nav_profile")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Must execute before setContent, ViewModels, or Firebase API calls
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            FootballEliteTheme {
                val currentUser by Firebase.auth.authStateFlow()
                    .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)

                val user = currentUser
                if (user == null) {
                    AuthScreen(onAuthenticated = {})
                } else {
                    key(user.uid) {
                        MainAppScaffold(userId = user.uid)
                    }
                }
            }
        }
    }
}

@Composable
private fun MainAppScaffold(userId: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val athleteViewModel: AthleteViewModel = viewModel(
        key = "athlete_$userId",
        factory = AthleteViewModel.Factory(
            repository = AthleteRepository(context.applicationContext),
            userId = userId
        )
    )
    val coachAiViewModel: CoachAiViewModel = viewModel(
        factory = CoachAiViewModel.Factory()
    )

    val profileState by athleteViewModel.profileState.collectAsStateWithLifecycle()
    val logsState by athleteViewModel.trainingLogsState.collectAsStateWithLifecycle()
    val bookmarksState by athleteViewModel.bookmarksState.collectAsStateWithLifecycle()
    val assessmentsState by athleteViewModel.assessmentsState.collectAsStateWithLifecycle()
    val routineDaysState by athleteViewModel.routineDaysState.collectAsStateWithLifecycle()
    val statusMessage by athleteViewModel.statusMessage.collectAsStateWithLifecycle()
    val isSaving by athleteViewModel.isSaving.collectAsStateWithLifecycle()

    val aiMessages by coachAiViewModel.messages.collectAsStateWithLifecycle()
    val aiDepth by coachAiViewModel.selectedDepth.collectAsStateWithLifecycle()
    val aiStreaming by coachAiViewModel.isStreaming.collectAsStateWithLifecycle()
    val aiError by coachAiViewModel.errorMessage.collectAsStateWithLifecycle()

    val profile: AthleteProfile? = (profileState as? UiState.Success)?.data
    val logs = (logsState as? UiState.Success)?.data.orEmpty()
    val bookmarks = (bookmarksState as? UiState.Success)?.data.orEmpty()
    val bookmarksById = remember(bookmarks) { bookmarks.associateBy { it.contentId } }
    val assessments = (assessmentsState as? UiState.Success)?.data.orEmpty()
    val routineDays = (routineDaysState as? UiState.Success)?.data.orEmpty()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusMessage) {
        statusMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            athleteViewModel.clearStatusMessage()
        }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in mainTabs.map { it.route }

    var pendingLibraryFilter by remember { mutableStateOf<EquipmentMode?>(null) }

    val openContentByType: (String, String) -> Unit = { contentId, contentType ->
        when (contentType.uppercase()) {
            "EXERCISE" -> navController.navigate(AppRoutes.exercise(contentId))
            "SESSION" -> navController.navigate(AppRoutes.session(contentId))
            "COURSE" -> navController.navigate(AppRoutes.course(contentId))
            "ENGLISH" -> navController.navigate(AppRoutes.english(contentId))
            else -> navController.navigate(AppRoutes.exercise(contentId))
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    mainTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.testTag(tab.tag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            val streamError = listOf(profileState, logsState, bookmarksState, assessmentsState, routineDaysState)
                .filterIsInstance<UiState.Error>()
                .firstOrNull()

            NavHost(
                navController = navController,
                startDestination = AppRoutes.HOME,
                modifier = Modifier.fillMaxSize()
            ) {
                composable(AppRoutes.HOME) {
                    if (profileState is UiState.Loading && logsState is UiState.Loading) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    } else if (streamError != null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = streamError.message)
                        }
                    } else {
                        HomeScreen(
                            profile = profile,
                            logs = logs,
                            onOpenExercise = { navController.navigate(AppRoutes.exercise(it)) },
                            onOpenSession = { navController.navigate(AppRoutes.session(it)) },
                            onOpenCourse = { navController.navigate(AppRoutes.course(it)) },
                            onOpenPosition = { navController.navigate(AppRoutes.position(it)) },
                            onOpenEnglishLesson = { navController.navigate(AppRoutes.english(it)) },
                            onOpenLibraryFiltered = { mode ->
                                pendingLibraryFilter = mode
                                navController.navigate(AppRoutes.LIBRARY) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onNavigateToRoutine = {
                                navController.navigate(AppRoutes.ROUTINE) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onNavigateToCoachAi = {
                                navController.navigate(AppRoutes.COACH_AI) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }

                composable(AppRoutes.LIBRARY) {
                    LibraryScreen(
                        initialEquipmentFilter = pendingLibraryFilter,
                        onConsumeInitialFilter = { pendingLibraryFilter = null },
                        onOpenExercise = { navController.navigate(AppRoutes.exercise(it)) },
                        onOpenSession = { navController.navigate(AppRoutes.session(it)) },
                        onOpenCourse = { navController.navigate(AppRoutes.course(it)) },
                        onOpenEnglishLesson = { navController.navigate(AppRoutes.english(it)) },
                        onOpenPosition = { navController.navigate(AppRoutes.position(it)) },
                        onOpenAssessment = { navController.navigate(AppRoutes.assessment(it)) }
                    )
                }

                composable(AppRoutes.ROUTINE) {
                    RoutineScreen(
                        profile = profile,
                        dayNotes = routineDays,
                        isSaving = isSaving,
                        onSaveProfile = { updated -> athleteViewModel.saveProfile(updated) },
                        onSaveDayNote = { dayKey, status, customNote, rainOrNoField ->
                            athleteViewModel.saveRoutineDayNote(dayKey, status, customNote, rainOrNoField)
                        },
                        onAskCoachForRoutine = {
                            coachAiViewModel.generateRoutineRequest(profile)
                            navController.navigate(AppRoutes.COACH_AI) {
                                popUpTo(AppRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                            }
                        }
                    )
                }

                composable(AppRoutes.COACH_AI) {
                    CoachAiScreen(
                        messages = aiMessages,
                        selectedDepth = aiDepth,
                        isStreaming = aiStreaming,
                        errorMessage = aiError,
                        profile = profile,
                        onSelectDepth = { coachAiViewModel.selectDepth(it) },
                        onSendQuestion = { q -> coachAiViewModel.sendQuestion(q, profile) },
                        onGenerateWorkout = { focus -> coachAiViewModel.generateWorkoutRequest(focus, profile) },
                        onGenerateRoutine = { coachAiViewModel.generateRoutineRequest(profile) }
                    )
                }

                composable(AppRoutes.PROFILE) {
                    ProfileScreen(
                        profile = profile,
                        logs = logs,
                        bookmarks = bookmarks,
                        assessments = assessments,
                        onOpenContentItem = openContentByType,
                        onSignOut = {
                            signOutUser(
                                credentialManager = credentialManager,
                                scope = scope
                            )
                        }
                    )
                }

                composable(
                    route = AppRoutes.EXERCISE_DETAIL,
                    arguments = listOf(navArgument("exerciseId") { type = NavType.StringType })
                ) { entry ->
                    val exId = entry.arguments?.getString("exerciseId").orEmpty()
                    val exercise = ExercisesRepository.findById(exId)
                    if (exercise == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Exercício não encontrado.")
                        }
                    } else {
                        ExerciseDetailScreen(
                            exercise = exercise,
                            bookmark = bookmarksById[exercise.id],
                            isSaving = isSaving,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = {
                                athleteViewModel.toggleBookmark(
                                    contentId = exercise.id,
                                    contentType = "EXERCISE",
                                    title = exercise.fullName,
                                    toggleFavorite = true,
                                    toggleSavedForLater = false
                                )
                            },
                            onToggleSaved = {
                                athleteViewModel.toggleBookmark(
                                    contentId = exercise.id,
                                    contentType = "EXERCISE",
                                    title = exercise.fullName,
                                    toggleFavorite = false,
                                    toggleSavedForLater = true
                                )
                            },
                            onAskAi = { ex ->
                                coachAiViewModel.askAboutExercise(ex, profile)
                                navController.navigate(AppRoutes.COACH_AI) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onSelectNextExercise = { nextId ->
                                navController.navigate(AppRoutes.exercise(nextId))
                            },
                            onLogCompletion = { duration, effort, comprehension, difficulty, notes ->
                                athleteViewModel.logTrainingCompletion(
                                    itemId = exercise.id,
                                    itemType = "EXERCISE",
                                    title = exercise.fullName,
                                    fundamental = exercise.fundamental,
                                    durationMinutes = duration,
                                    perceivedEffort = effort,
                                    comprehensionRating = comprehension,
                                    difficultyLevel = difficulty,
                                    notes = notes
                                )
                            }
                        )
                    }
                }

                composable(
                    route = AppRoutes.SESSION_DETAIL,
                    arguments = listOf(navArgument("sessionId") { type = NavType.StringType })
                ) { entry ->
                    val sessionId = entry.arguments?.getString("sessionId").orEmpty()
                    val session = SessionsRepository.findById(sessionId)
                    if (session == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Sessão de treino não encontrada.")
                        }
                    } else {
                        SessionDetailScreen(
                            session = session,
                            bookmark = bookmarksById[session.id],
                            bookmarksById = bookmarksById,
                            isSaving = isSaving,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = {
                                athleteViewModel.toggleBookmark(
                                    contentId = session.id,
                                    contentType = "SESSION",
                                    title = session.name,
                                    toggleFavorite = true,
                                    toggleSavedForLater = false
                                )
                            },
                            onToggleSaved = {
                                athleteViewModel.toggleBookmark(
                                    contentId = session.id,
                                    contentType = "SESSION",
                                    title = session.name,
                                    toggleFavorite = false,
                                    toggleSavedForLater = true
                                )
                            },
                            onToggleExerciseBookmark = { ex, fav, saved ->
                                athleteViewModel.toggleBookmark(
                                    contentId = ex.id,
                                    contentType = "EXERCISE",
                                    title = ex.fullName,
                                    toggleFavorite = fav,
                                    toggleSavedForLater = saved
                                )
                            },
                            onAskAiAboutExercise = { ex ->
                                coachAiViewModel.askAboutExercise(ex, profile)
                                navController.navigate(AppRoutes.COACH_AI) {
                                    popUpTo(AppRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onLogSessionCompletion = { duration, effort, comprehension, difficulty, notes ->
                                athleteViewModel.logTrainingCompletion(
                                    itemId = session.id,
                                    itemType = "SESSION",
                                    title = session.name,
                                    fundamental = session.primaryLearnedFundamental,
                                    durationMinutes = duration,
                                    perceivedEffort = effort,
                                    comprehensionRating = comprehension,
                                    difficultyLevel = difficulty,
                                    notes = notes
                                )
                            },
                            onLogExerciseCompletion = { ex, duration, effort, comprehension, difficulty, notes ->
                                athleteViewModel.logTrainingCompletion(
                                    itemId = ex.id,
                                    itemType = "EXERCISE",
                                    title = ex.fullName,
                                    fundamental = ex.fundamental,
                                    durationMinutes = duration,
                                    perceivedEffort = effort,
                                    comprehensionRating = comprehension,
                                    difficultyLevel = difficulty,
                                    notes = notes
                                )
                            },
                            onOpenRelatedSession = { relId ->
                                navController.navigate(AppRoutes.session(relId))
                            }
                        )
                    }
                }

                composable(
                    route = AppRoutes.COURSE_DETAIL,
                    arguments = listOf(navArgument("courseId") { type = NavType.StringType })
                ) { entry ->
                    val courseId = entry.arguments?.getString("courseId").orEmpty()
                    val course = CoursesRepository.findById(courseId)
                    if (course == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Curso não encontrado.")
                        }
                    } else {
                        CourseDetailScreen(
                            course = course,
                            bookmark = bookmarksById[course.id],
                            isSaving = isSaving,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = {
                                athleteViewModel.toggleBookmark(
                                    contentId = course.id,
                                    contentType = "COURSE",
                                    title = "Curso ${course.number}: ${course.title}",
                                    toggleFavorite = true,
                                    toggleSavedForLater = false
                                )
                            },
                            onToggleSaved = {
                                athleteViewModel.toggleBookmark(
                                    contentId = course.id,
                                    contentType = "COURSE",
                                    title = "Curso ${course.number}: ${course.title}",
                                    toggleFavorite = false,
                                    toggleSavedForLater = true
                                )
                            },
                            onOpenExercise = { exId ->
                                navController.navigate(AppRoutes.exercise(exId))
                            },
                            onLogCourseCompletion = { duration, effort, comprehension, difficulty, notes ->
                                athleteViewModel.logTrainingCompletion(
                                    itemId = course.id,
                                    itemType = "COURSE_LESSON",
                                    title = "Curso ${course.number}: ${course.title}",
                                    fundamental = course.title,
                                    durationMinutes = duration,
                                    perceivedEffort = effort,
                                    comprehensionRating = comprehension,
                                    difficultyLevel = difficulty,
                                    notes = notes
                                )
                            }
                        )
                    }
                }

                composable(
                    route = AppRoutes.POSITION_DETAIL,
                    arguments = listOf(navArgument("positionCode") { type = NavType.StringType })
                ) { entry ->
                    val code = entry.arguments?.getString("positionCode").orEmpty()
                    val plan = PositionsCatalog.allPositions.find {
                        it.position.code.equals(code, ignoreCase = true)
                    }
                    if (plan == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Plano de posição não encontrado.")
                        }
                    } else {
                        PositionDetailScreen(
                            plan = plan,
                            onBack = { navController.popBackStack() },
                            onOpenExercise = { exId ->
                                navController.navigate(AppRoutes.exercise(exId))
                            }
                        )
                    }
                }

                composable(
                    route = AppRoutes.ASSESSMENT_DETAIL,
                    arguments = listOf(navArgument("assessmentId") { type = NavType.StringType })
                ) { entry ->
                    val aId = entry.arguments?.getString("assessmentId").orEmpty()
                    val guide = AssessmentsCatalog.allAssessments.find { it.id == aId }
                    if (guide == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Avaliação não encontrada.")
                        }
                    } else {
                        AssessmentDetailScreen(
                            guide = guide,
                            isSaving = isSaving,
                            onBack = { navController.popBackStack() },
                            onSaveRecord = { mode, scoreLabel, observations, nextStep ->
                                val normalizedMode = when {
                                    mode.contains("supervisionada", ignoreCase = true) -> "SUPERVISIONADA"
                                    mode.contains("profissional", ignoreCase = true) -> "PROFISSIONAL"
                                    mode.contains("registrada", ignoreCase = true) -> "ATIVIDADE_REGISTRADA"
                                    else -> "AUTOAVALIACAO"
                                }
                                athleteViewModel.saveAssessmentRecord(
                                    assessmentId = guide.id,
                                    assessmentTitle = guide.name,
                                    evaluationMode = normalizedMode,
                                    fundamental = guide.analyzedFundamental,
                                    scoreLabel = scoreLabel,
                                    observations = observations,
                                    nextStep = nextStep
                                )
                            }
                        )
                    }
                }

                composable(
                    route = AppRoutes.ENGLISH_DETAIL,
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { entry ->
                    val lId = entry.arguments?.getString("lessonId").orEmpty()
                    val lesson = EnglishLessonsRepository.findById(lId)
                    if (lesson == null) {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            ErrorRetryCard(message = "Aula de inglês não encontrada.")
                        }
                    } else {
                        EnglishLessonDetailScreen(
                            lesson = lesson,
                            isSaving = isSaving,
                            onBack = { navController.popBackStack() },
                            onLogLessonCompletion = { duration, effort, comprehension, difficulty, notes ->
                                athleteViewModel.logTrainingCompletion(
                                    itemId = lesson.id,
                                    itemType = "COURSE_LESSON",
                                    title = "Inglês ${lesson.number}: ${lesson.titlePt}",
                                    fundamental = "Inglês do Futebol",
                                    durationMinutes = duration,
                                    perceivedEffort = effort,
                                    comprehensionRating = comprehension,
                                    difficultyLevel = difficulty,
                                    notes = notes
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
