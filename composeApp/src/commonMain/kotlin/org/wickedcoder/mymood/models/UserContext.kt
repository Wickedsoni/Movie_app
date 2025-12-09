package org.wickedcoder.mymood.models

enum class Environment(val label: String, val distractionLevel: Float) {
    AIRPORT("Airport Waiting", 0.8f),      // High distraction, needs engaging/loud content
    TRAIN("Train Travel", 0.6f),           // Medium distraction
    HOME_BEDROOM("Bedroom / Bored", 0.1f), // Low distraction, focused
    PARTY("Party Background", 0.9f),       // High distraction, needs visuals/music
    STUDY("Education / Motivation", 0.0f)  // Zero distraction, high focus
}

data class UserContext(
    val environment: Environment,
    val moodScore: Float, // 0.0 (Sad/Dark) to 1.0 (Happy/Light)
    val energyLevel: Float, // 0.0 (Tired) to 1.0 (Hyper)
    val timeOfDay: Int // 0 to 23 (Hour)
)