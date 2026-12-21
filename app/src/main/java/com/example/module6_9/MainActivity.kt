package com.example.module6_9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.module6_9.ui.theme.Module69Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module69Theme {
                number7()
            }
        }
    }
}

@Composable
fun number7() {
    val arrayUser = listOf(
        User("aaa", "AAA", "aaa", "+19999999999", "sdasadad"),
        User("bbb", "BBB", "bbb", "+28888888888", "sfdsfsf"),
        User("ccc", "CCC", "ccc", "+39999999999", "fdgdfgadad")
    )

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        for (i in arrayUser) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = i.print(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

class User(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phoneNumber: String,
    val home: String
) {
    fun print(): String {
        return "Имя: $name\n" +
                "Отчество: $patronymic\n" +
                "Фамилия: $surname\n" +
                "Мобильный телефон: $phoneNumber\n" +
                "Адрес: $home"
    }
}
