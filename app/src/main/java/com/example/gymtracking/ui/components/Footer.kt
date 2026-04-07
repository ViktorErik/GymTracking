package com.example.gymtracking.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.example.gymtracking.ui.screens.Stats
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Footer(navController: NavController) {

    Box(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomStart),
        )
        {
            Button(onClick = {
                navController.navigate("exercisesScreen")
            },
                modifier = Modifier.weight(1f).height(80.dp),
                shape = RectangleShape,
                border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.White
                )
            )
            {
                Text("Exercises", fontSize = 20.sp)
            }

            Button(onClick = {
                navController.navigate("stats")
            },
                modifier = Modifier.weight(1f).height(80.dp),
                shape = RectangleShape,
                border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.White
                )

            )
            {
                Text("Stats", fontSize = 20.sp)
            }

            Button(onClick = {
                navController.navigate("chat")
            },
                modifier = Modifier.weight(1f).height(80.dp),
                shape = RectangleShape,
                border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.White
                )

            )
            {
                Text("Chat", fontSize = 20.sp)
            }
        }
    }
}