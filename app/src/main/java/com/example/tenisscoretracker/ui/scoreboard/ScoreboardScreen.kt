package com.example.tenisscoretracker.ui.scoreboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tenisscoretracker.ui.theme.TenisScoreTrackerTheme

/**
 * Pure, stateless Composable UI for the Tennis Scoreboard.
 *
 * In Compose, UI components should be stateless whenever possible.
 * Notice how this function takes raw data parameters (names, points, sets)
 * and event callbacks (onPlayer1Point, onPlayer2Point, onReset).
 *
 * This pattern is called "State Hoisting".
 */
@Composable
fun ScoreboardContent(
    player1Name: String,
    player1Points: String,
    player1Sets: Int,
    player2Name: String,
    player2Points: String,
    player2Sets: Int,
    matchStatus: String,
    onPlayer1Point: () -> Unit,
    onPlayer2Point: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header: Match Status / Title
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(
                    text = "Tennis Scoreboard",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = matchStatus,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            // Score Cards Section (Player 1 vs Player 2)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PlayerScoreCard(
                    playerName = player1Name,
                    currentPoints = player1Points,
                    setsWon = player1Sets,
                    onScorePoint = onPlayer1Point,
                    buttonColor = MaterialTheme.colorScheme.primary
                )

                PlayerScoreCard(
                    playerName = player2Name,
                    currentPoints = player2Points,
                    setsWon = player2Sets,
                    onScorePoint = onPlayer2Point,
                    buttonColor = MaterialTheme.colorScheme.tertiary
                )
            }

            // Bottom Actions (Reset Match)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                OutlinedButton(
                    onClick = onReset,
                    modifier = Modifier.fillMaxWidth(0.6f)
                ) {
                    Text(text = "Reset Match")
                }
            }
        }
    }
}

/**
 * Reusable Card component for displaying a player's current score and action button.
 */
@Composable
fun PlayerScoreCard(
    playerName: String,
    currentPoints: String,
    setsWon: Int,
    onScorePoint: () -> Unit,
    buttonColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = playerName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Sets: $setsWon",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Point display (e.g. 0, 15, 30, 40, AD)
            Text(
                text = currentPoints,
                fontSize = 54.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onScorePoint,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
            ) {
                Text(
                    text = "+ Point $playerName",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

// Android Studio Preview - allows instant rendering without running the app!
@Preview(showBackground = true)
@Composable
fun ScoreboardContentPreview() {
    TenisScoreTrackerTheme {
        ScoreboardContent(
            player1Name = "Player 1",
            player1Points = "30",
            player1Sets = 1,
            player2Name = "Player 2",
            player2Points = "15",
            player2Sets = 0,
            matchStatus = "Set 2 in progress",
            onPlayer1Point = {},
            onPlayer2Point = {},
            onReset = {}
        )
    }
}
