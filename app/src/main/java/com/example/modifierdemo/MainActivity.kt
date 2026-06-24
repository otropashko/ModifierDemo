package com.example.modifierdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.ui.theme.ModifierDemoTheme
import androidx.compose.foundation.clickable
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ModifierDemoTheme {
                // Просто вызовем наш компонент
                Greeting("Android")
            }
        }
    }
}

@Composable
fun Greeting(name: String) {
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