package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImageWithText()
        }
    }
}

data class Items (
    val imgRes: Int,
    val text: String
)

@Composable
fun ImageWithText() {
    val items = listOf<Items>(
        Items(R.drawable.ic_launcher_foreground, "text for image 1"),
        Items(R.drawable.ic_launcher_background, "text for image 2")
    )

    var currentIndex by remember { mutableStateOf((0)) }
    val currentItem = items[currentIndex]

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(currentItem.imgRes),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )

        Text(
            text = currentItem.text,
        )

        Row() {
            Button(onClick = {
                currentIndex =
                    if (currentIndex > 0) currentIndex - 1
                    else items.lastIndex
            }) {
                Text(
                    text = "Previous"
                )
            }
            Button(onClick = {
                currentIndex =
                    if (currentIndex < items.lastIndex) currentIndex + 1
                    else 0
            }) {
                Text(
                    text = "Next"
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewImgWithText() {
    ImageWithText()
}