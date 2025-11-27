package com.example.compose // FIXED: Package name now matches your file's location

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview // FIXED: Added import for Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.ui.theme.ComposeTheme // Assuming your theme is in this location

// In CA1.kt
class CA1Activity : ComponentActivity() { // Renamed from MainActivity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeTheme {
                Surface {
                    WorkshopEnrollmentUI()
                }
            }
        }
    }
}


@Composable
fun WorkshopEnrollmentUI() {

    var name by remember { mutableStateOf("John Doe") }
    var regNo by remember { mutableStateOf("123456789") }
    var level by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "AI Workshop",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Image(
            painter = painterResource(id = R.drawable.son),
            contentDescription = "Profile"
        )

        Text(text = "Your Name")
        OutlinedTextField(
            value = name,
            onValueChange = { name = it }
        )
        Text(text = "Registration Number")
        OutlinedTextField(
            value = regNo,
            onValueChange = { regNo = it }
        )
        Text(text = "Enter Workshop Level")
        OutlinedTextField(
            value = level,
            onValueChange = { level = it },
            placeholder = { Text("Beginner / Intermediate / Advanced") }
        )
        Text(text = "Enter Workshop Date")
        OutlinedTextField(
            value = date,
            onValueChange = { date = it }
        )
        Button(
            onClick = {},
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "Enroll Now")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkshopEnrollmentPreview() {
    ComposeTheme {
        WorkshopEnrollmentUI()
    }
}
