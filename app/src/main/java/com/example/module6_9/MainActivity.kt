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

@Preview
@Composable
fun Shoping() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "№1", 200),
                Product(1, "№2", 67),
                Product(2, "№3", 52)
            )
        )
    }
    val totalSum = products.sumOf { it.price }

    Column(modifier = Modifier.safeDrawingPadding()) {
        for (product in products) {
            Text(text = "${product.name} - ${product.price} рублей")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Товаров на сумму: $totalSum рублей")

        Add(totalSum = totalSum) {
            products = products + Product(
                id = products.size,
                name = "Товар #${products.size + 1}",
                price = Random.nextInt(0, 100)
            )
        }

        if (products.isNotEmpty()) {
            Remove {
                products = products.dropLast(1)
            }
        }
    }
}



@Composable
fun Add(totalSum: Int, onAdd: () -> Unit) {
    val context = LocalContext.current
    val isFreeDelivery = totalSum > 500

    LaunchedEffect(isFreeDelivery) {
        if (isFreeDelivery) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }

    Button(onClick = onAdd) {
        Text(text = "Добавить товар")
    }
}

@Composable
fun Remove(onRemove: () -> Unit) {
    Button(onClick = onRemove) {
        Text(text = "Удалить товар")
    }
}

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)
