package com.example.module6_9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.module6_9.ui.theme.Module69Theme
import androidx.compose.ui.res.colorResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module69Theme {
                WaterTracker()
            }
        }
    }
}



@Composable
fun WaterTracker() {

    // Количество выпитой воды
    var waterCount by rememberSaveable {
        mutableStateOf(0)
    }

    // Количество дней подряд с нормой воды
    var daysInRow by rememberSaveable {
        mutableStateOf(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.primaryColor)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Вывод количества выпитой воды
        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.secondaryColor)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка добавления воды
        Button(
            colors = ButtonDefaults.buttonColors(),
            onClick = {
                waterCount += 250
            }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.buttonTextColor)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопка завершения дня
        Button(
            colors = ButtonDefaults.buttonColors(),
            onClick = {
                if (waterCount >= 1500) {
                    daysInRow++
                } else {
                    daysInRow = 0
                }

                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.buttonTextColor)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Вывод количества дней подряд
        Text(
            text = "Дней подряд: $daysInRow",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.secondaryColor)
        )
    }
}
