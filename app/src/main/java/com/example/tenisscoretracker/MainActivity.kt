package com.example.tenisscoretracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.tenisscoretracker.ui.scoreboard.ScoreboardContent
import com.example.tenisscoretracker.ui.theme.TenisScoreTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TenisScoreTrackerTheme {
                // For demonstration of Compose local state before wiring up ViewModel:
                var p1Points by remember { mutableStateOf("0") }
                var p2Points by remember { mutableStateOf("0") }
                var p1Sets by remember { mutableIntStateOf(0) }
                var p2Sets by remember { mutableIntStateOf(0) }

                ScoreboardContent(
                    player1Name = "Player 1",
                    player1Points = p1Points,
                    player1Sets = p1Sets,
                    player2Name = "Player 2",
                    player2Points = p2Points,
                    player2Sets = p2Sets,
                    matchStatus = "Match in progress",
                    onPlayer1Point = {
                        // Mutating Compose State automatically triggers Recomposition!
                        p1Points = when (p1Points) {
                            "0" -> "15"
                            "15" -> "30"
                            "30" -> "40"
                            "40" -> {
                                p1Sets++
                                "0"
                            }
                            else -> "0"
                        }
                    },
                    onPlayer2Point = {
                        p2Points = when (p2Points) {
                            "0" -> "15"
                            "15" -> "30"
                            "30" -> "40"
                            "40" -> {
                                p2Sets++
                                "0"
                            }
                            else -> "0"
                        }
                    },
                    onReset = {
                        p1Points = "0"
                        p2Points = "0"
                        p1Sets = 0
                        p2Sets = 0
                    }
                )
            }
        }
    }
}
