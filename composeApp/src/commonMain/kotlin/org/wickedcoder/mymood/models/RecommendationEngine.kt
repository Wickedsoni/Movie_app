package org.wickedcoder.mymood.models

import kotlin.math.pow
import kotlin.math.sqrt

object RecommendationEngine {

    /**
     * PHASE 1: THE TRANSLATOR
     * Converts the User's "Human" context into a "Target Vector" of numbers.
     * Returns: [TargetEnergy, TargetTone, TargetComplexity]
     */
    private fun createTargetVector(context: UserContext): List<Float> {
        // 1. Determine Target Energy based on Environment & Input
        var targetEnergy = context.energyLevel

        // Environment overrides: If at a Party, force high energy
        if (context.environment == Environment.PARTY) {
            targetEnergy = 1.0f
        } else if (context.environment == Environment.STUDY) {
            targetEnergy = 0.2f // Low energy, high focus
        }

        // 2. Determine Target Tone based on Mood
        // Mood 1.0 = Happy/Comedy, Mood 0.0 = Serious/Dark
        val targetTone = context.moodScore

        // 3. Determine Target Complexity
        // Airport/Party = Low complexity (Distracted)
        // Study/Bedroom = High complexity (Focused)
        val targetComplexity = when (context.environment) {
            Environment.AIRPORT -> 0.3f // Simple plots for distracted travel
            Environment.PARTY -> 0.1f   // Visuals only
            Environment.TRAIN -> 0.5f   // Medium
            Environment.STUDY -> 1.0f   // Documentaries/Learning
            Environment.HOME_BEDROOM -> 0.7f // Can handle plot twists
        }

        return listOf(targetEnergy, targetTone, targetComplexity)
    }

    /**
     * PHASE 2: THE MATHEMATICIAN
     * Calculates the "Euclidean Distance" between two points in 3D space.
     * Smaller Distance = Better Match.
     */
    private fun calculateDistance(vectorA: List<Float>, vectorB: List<Float>): Float {
        val diffEnergy = vectorA[0] - vectorB[0]
        val diffTone = vectorA[1] - vectorB[1]
        val diffComplexity = vectorA[2] - vectorB[2]

        // Formula: sqrt(x^2 + y^2 + z^2)
        return sqrt(diffEnergy.pow(2) + diffTone.pow(2) + diffComplexity.pow(2))
    }

    /**
     * PHASE 3: THE PUBLIC API
     * The app calls this function to get the list of movies.
     */
    fun getRecommendations(
        userContext: UserContext,
        allMovies: List<Movie>
    ): List<Movie> {
        val targetVector = createTargetVector(userContext)

        return allMovies
            .map { movie ->
                // Calculate score: The closer the distance, the higher the score.
                val distance = calculateDistance(targetVector, movie.vibeVector)
                // We return a Pair of (Movie, Distance) so we can sort them
                movie to distance
            }
            .sortedBy { (_, distance) -> distance } // Smallest distance first
            .map { (movie, _) -> movie } // Unwrap the movie
            .take(3) // Return only the Top 3 matches
    }
}