package org.wickedcoder.mymood

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.wickedcoder.mymood.models.Environment
import org.wickedcoder.mymood.models.Movie
import org.wickedcoder.mymood.models.RecommendationEngine
import org.wickedcoder.mymood.models.UserContext
import org.wickedcoder.mymood.models.localMovieDatabase

@Composable
fun App() {
    MaterialTheme {
        // The Main Container
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F7)) // Light Gray background
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Vibe Cinema AI",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F1F1F),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // --- STATE VARIABLES (The UI Memory) ---
            var mood by remember { mutableStateOf(0.5f) }   // 0.0 to 1.0
            var energy by remember { mutableStateOf(0.5f) } // 0.0 to 1.0
            var selectedEnv by remember { mutableStateOf(Environment.HOME_BEDROOM) }
            var results by remember { mutableStateOf<List<Movie>>(emptyList()) }

            // --- INPUT SECTION ---
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    // 1. Mood Slider
                    Text("Current Mood: ${if (mood > 0.5) "😊 Happy" else "😐 Serious"}")
                    Slider(
                        value = mood,
                        onValueChange = { mood = it },
                        valueRange = 0f..1f
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 2. Energy Slider
                    Text("Energy Level: ${if (energy > 0.5) "⚡ High" else "zzz Low"}")
                    Slider(
                        value = energy,
                        onValueChange = { energy = it },
                        valueRange = 0f..1f
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 3. Environment Selector (Simple Chips)
                    Text("Where are you?", fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Environment.values().forEach { env ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedEnv = env }
                                .padding(vertical = 4.dp)
                        ) {
                            RadioButton(
                                selected = (selectedEnv == env),
                                onClick = { selectedEnv = env }
                            )
                            Text(text = env.label, modifier = Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- ACTION BUTTON ---
            Button(
                onClick = {
                    // 1. Create the Context from UI inputs
                    val currentContext = UserContext(
                        environment = selectedEnv,
                        moodScore = mood,
                        energyLevel = energy,
                        timeOfDay = 20 // Hardcoded to 8PM for now
                    )

                    // 2. Ask the Engine for Movies
                    results = RecommendationEngine.getRecommendations(
                        userContext = currentContext,
                        allMovies = localMovieDatabase
                    )
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
            ) {
                Text("Find Perfect Movie", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- RESULTS SECTION ---
            if (results.isNotEmpty()) {
                Text("Top Picks For You:", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn {
                    items(results) { movie ->
                        MovieItem(movie)
                    }
                }
            }
        }
    }
}

// A helper component to display a single movie row
@Composable
fun MovieItem(movie: Movie) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(movie.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(movie.description, fontSize = 14.sp, color = Color.Gray, maxLines = 2)
        }
    }
}

