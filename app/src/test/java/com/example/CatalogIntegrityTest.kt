package com.example

import com.example.catalog.AssessmentsCatalog
import com.example.catalog.AthleteRoutineGenerator
import com.example.catalog.CoursesRepository
import com.example.catalog.EnglishLessonsRepository
import com.example.catalog.ExercisesRepository
import com.example.catalog.PositionsCatalog
import com.example.catalog.RoutinesCatalog
import com.example.catalog.SessionsRepository
import com.example.catalog.SmartSearchEngine
import com.example.model.AthleteProfile
import com.example.model.ContentQualityAuditor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogIntegrityTest {

    @Test
    fun allExercisesMeet50PartAndQualityAuditCriteria() {
        val exercises = ExercisesRepository.allExercises
        assertTrue("Expected at least 30 exercises, got ${exercises.size}", exercises.size >= 30)
        exercises.forEach { ex ->
            val audit = ContentQualityAuditor.audit(ex)
            assertTrue("Exercise ${ex.id} failed quality audit: $audit", audit.isComplete)
            assertNotNull(
                "Missing nextRecommendedExerciseId ${ex.nextRecommendedExerciseId} for ${ex.id}",
                ExercisesRepository.findById(ex.nextRecommendedExerciseId)
            )
            assertEquals("Diagram steps count for ${ex.id}", 5, ex.diagram.steps.size)
        }
    }

    @Test
    fun allSessionsReferenceValidExercisesAndSessions() {
        val sessions = SessionsRepository.allSessions
        assertEquals(10, sessions.size)
        sessions.forEach { s ->
            assertNotNull("Session ${s.id} mainExercise1Id invalid", ExercisesRepository.findById(s.mainExercise1Id))
            assertNotNull("Session ${s.id} mainExercise2Id invalid", ExercisesRepository.findById(s.mainExercise2Id))
            assertNotNull("Session ${s.id} mainExercise3Id invalid", ExercisesRepository.findById(s.mainExercise3Id))
            if (!s.mainExercise4Id.isNullOrBlank()) {
                assertNotNull("Session ${s.id} mainExercise4Id invalid", ExercisesRepository.findById(s.mainExercise4Id))
            }
            assertNotNull("Session ${s.id} complementary invalid", ExercisesRepository.findById(s.complementaryExerciseId))
            assertNotNull("Session ${s.id} relatedSession invalid", SessionsRepository.findById(s.relatedSessionId))
        }
    }

    @Test
    fun allCoursesPositionsEnglishAndAssessmentsAreComplete() {
        assertEquals(15, CoursesRepository.allCourses.size)
        CoursesRepository.allCourses.forEach { course ->
            assertTrue(course.lessons.isNotEmpty())
            assertTrue(course.quiz.isNotEmpty())
            course.linkedExerciseIds.forEach { exId ->
                assertNotNull("Course ${course.id} invalid linked exercise $exId", ExercisesRepository.findById(exId))
            }
        }

        assertEquals(7, PositionsCatalog.allPositions.size)
        PositionsCatalog.allPositions.forEach { plan ->
            plan.recommendedExerciseIds.forEach { exId ->
                assertNotNull("Position ${plan.position.code} invalid exercise $exId", ExercisesRepository.findById(exId))
            }
        }

        assertEquals(15, EnglishLessonsRepository.allLessons.size)
        assertTrue(AssessmentsCatalog.allAssessments.size >= 5)
        assertEquals(10, RoutinesCatalog.templates.size)
    }

    @Test
    fun personalizedRoutineProtectsRestDaysAndSmartSearchWorks() {
        val overloadedProfile = AthleteProfile(
            trainingDays = listOf("SEG", "TER", "QUA", "QUI", "SEX", "SAB", "DOM"),
            hasBall = false
        )
        val plan = AthleteRoutineGenerator.buildPersonalizedSchedule(overloadedProfile, emptyMap())
        assertEquals(7, plan.days.size)
        val restDaysCount = plan.days.count { it.isRestDay }
        assertTrue("Expected at least 2 protected rest days, got $restDaysCount", restDaysCount >= 2)

        val search = SmartSearchEngine.search("melhorar passe")
        assertFalse(search.isEmpty)
        assertTrue(search.exercises.isNotEmpty())
        assertTrue(search.courses.isNotEmpty())
    }
}
