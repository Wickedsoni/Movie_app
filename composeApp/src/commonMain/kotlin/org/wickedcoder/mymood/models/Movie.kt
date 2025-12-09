package org.wickedcoder.mymood.models

import kotlinx.serialization.Serializable

@Serializable // We will need this later for JSON
data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String, // We'll use a placeholder for now

    // THE AI BRAIN: A 3-Dimensional Vector
    // [0] = Energy (0.0 Chill -> 1.0 Explosive)
    // [1] = Tone (0.0 Dark/Serious -> 1.0 Fun/Comedy)
    // [2] = Complexity (0.0 Turn brain off -> 1.0 Educational/Mystery)
    val vibeVector: List<Float>
)

// --- MOCK DATA ---
// Let's create a fake database so we can test the app immediately
val localMovieDatabase = listOf(
    Movie(
        "1", "Mad Max: Fury Road",
        "In a post-apocalyptic wasteland, Max partners with Furiosa.",
        "https://image.tmdb.org/t/p/w500/8tZYtuWezpScKdJvypVq5pE5t5I.jpg",
        listOf(1.0f, 0.4f, 0.3f) // High Energy, Serious-ish, Low Complexity
    ),
    Movie(
        "2", "The Grand Budapest Hotel",
        "A writer encounters the owner of an aging high-class hotel.",
        "https://image.tmdb.org/t/p/w500/eWdyYQreja6JGCzqHWXpWHDrrPo.jpg",
        listOf(0.5f, 0.9f, 0.7f) // Med Energy, Fun, High Complexity
    ),
    Movie(
        "3", "Interstellar",
        "A team of explorers travel through a wormhole in space.",
        "https://image.tmdb.org/t/p/w500/gEU2QniL6E8AHtMY4kOD08WDT2q.jpg",
        listOf(0.6f, 0.3f, 1.0f) // Med Energy, Serious, MAX Complexity (Educational)
    ),
    Movie(
        "4", "Paddington 2",
        "Paddington buys a present for his aunt's birthday.",
        "https://image.tmdb.org/t/p/w500/t6Vl04t3EfaG6J0T678O8e73kHT.jpg",
        listOf(0.4f, 1.0f, 0.2f) // Low Energy, Pure Happiness, Low Complexity
    ),
    Movie(
        "5", "John Wick",
        "An ex-hitman comes out of retirement.",
        "https://image.tmdb.org/t/p/w500/fZPSd91yGE9fCcCe6OoQr6E3Bev.jpg",
        listOf(0.9f, 0.2f, 0.1f) // High Energy, Dark, Low Complexity (Party movie)
    )
)