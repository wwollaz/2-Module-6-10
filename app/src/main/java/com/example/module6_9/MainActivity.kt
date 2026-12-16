package com.example.module6_9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module6_9.ui.theme.Module69Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module69Theme {
                numberTwo()


            }
        }
    }
}

// 1
@Preview(showBackground = true)
@Composable
fun numberOne(){
    Box(modifier = Modifier
        .background(color = Color.Black)
        .size(width = 240.dp, height = 120.dp),
        contentAlignment = Alignment.TopEnd) {

        Image(painter = painterResource(R.drawable.circle),
            contentDescription = "Круг")
    }
}

// 2
@Preview(showBackground = true)
@Composable
fun numberTwo(){
    Box(modifier = Modifier
        .size(width = 240.dp, height = 120.dp)
        .background(Color.Blue),
        contentAlignment = Alignment.Center) {

        Image(painter = painterResource(R.drawable.circle),
            contentDescription = "Круг",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color.Magenta))
    }
}
