package com.example.zadanie1931compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    // Box в Compose — это прямой аналог FrameLayout.
    // Элементы накладываются друг на друга или прижимаются к краям через align.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF009688)) // Teal фон из activity_main.xml
    ) {
        // Красный квадрат — Сверху Слева
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFFF0000))
                .align(Alignment.TopStart)
        )

        // Зеленый квадрат — Сверху Справа
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF49FF23))
                .align(Alignment.TopEnd)
        )

        // Желтый квадрат — Снизу Слева
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFFFF745))
                .align(Alignment.BottomStart)
        )

        // Синий квадрат — Снизу Справа
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF6762FF))
                .align(Alignment.BottomEnd)
        )
    }
}
// Метод для предпросмотра:
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    MainScreen()
}
