package com.mateusz.staszek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.letsgo.cwel.ui.theme.CwelTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CwelTheme {
                DiceGameScreen()
            }
        }
    }
}

@Composable
fun DiceGameScreen() {
    var diceValues by remember { mutableStateOf(List(5) { 0 }) }
    var currentScore by remember { mutableStateOf(0) }
    var totalScore by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5DC))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = "Gra w kości. Autor 12345",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFA52A2A))
                .padding(16.dp),
        )

        Spacer(modifier = Modifier.height(10.dp))


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            for (value in diceValues) {
                DiceImage(diceValue = value)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Wynik tego losowania: $currentScore", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Wynik gry: $totalScore", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(20.dp))


        Button(
            onClick = {
                val newValues = List(5) { Random.nextInt(1, 7) }
                diceValues = newValues
                currentScore = newValues.sum()
                totalScore += currentScore
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD2691E),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("RZUĆ KOŚĆMI")
        }

        Spacer(modifier = Modifier.height(10.dp))


        Button(
            onClick = {
                diceValues = List(5) { 0 }
                currentScore = 0
                totalScore = 0
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD2691E), 
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("RESETUJ WYNIK")
        }
    }
}

@Composable
fun DiceImage(diceValue: Int) {
    val imageRes = when (diceValue) {
        1 -> R.drawable.dice1
        2 -> R.drawable.dice2
        3 -> R.drawable.dice3
        4 -> R.drawable.dice4
        5 -> R.drawable.dice5
        6 -> R.drawable.dice6
        else -> R.drawable.question
    }

    Image(
        painter = painterResource(id = imageRes),
        contentDescription = "Kość: $diceValue",
        modifier = Modifier
            .size(width = 60.dp, height = 60.dp)
            .padding(9.dp)
    )
}
