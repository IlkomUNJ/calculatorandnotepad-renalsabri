package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                MyApp(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
fun MainMenu(onCalculatorClick: () -> Unit, onNotepadClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Main Menu",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Button(
            onClick = onNotepadClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(height = 60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Notepad",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            Modifier.height(10.dp)
        )

        Button(
            onClick = onCalculatorClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF8C00),
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Calculator",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf("menu") }

    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.background
    ) {
        when (currentScreen) {
            "menu" -> MainMenu(
                onCalculatorClick = { currentScreen = "calculator" },
                onNotepadClick = { currentScreen = "notepad" }
            )
            "calculator" -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Back button
                    Button(
                        onClick = { currentScreen = "menu" },
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Gray,
                            contentColor = Color.White
                        )
                    ) {
                        Text("← Back")
                    }

                    // Calculator
                    ButtonGrid(modifier = Modifier.fillMaxSize())
                }
            }
            "notepad" -> {
                Notepad(
                    modifier = Modifier.fillMaxSize(),
                    onBackClick = { currentScreen = "menu" }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        MyApp()
    }
}