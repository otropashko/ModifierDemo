package com.example.modifierdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.ui.theme.ModifierDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ModifierDemoTheme {
                GreetingList()
            }
        }
    }
}

annotation class GreetingList

@Composable
fun Greeting(name: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Первый текст (уже есть)
        Greeting("Compose")
        // Второй текст с другим набором модификаторов
    Text(
        text = "Hello $name!",
        modifier = Modifier
            .padding(16.dp)
            .background(Color.Cyan)        // Цвет фона
            .size(200.dp)
            .clip(RoundedCornerShape(16.dp))   // Закругление углов
            .border(4.dp, Color.Red)            // Рамка 4dp красного цвета
            .rotate(15f)                     // Поворот на 15 градусов
            .offset(x = 20.dp, y = 10.dp)   // Смещение вправо и вниз
            .clickable {
                Log.d("ModifierDemo", "Text clicked!")
            }

    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ModifierDemoTheme {
        Greeting("Compose")
    }
}