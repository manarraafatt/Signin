package com.example.firstcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Greeting(
                modifier = Modifier.fillMaxSize()
            )

        }
    }
}


@Composable
fun Greeting(
    modifier: Modifier
) {
    var temText = rememberSaveable { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFF59481),
                    Color(0xfff4f1e9),
                    Color(0xFFF59481),
                )
            ))
            .padding(20.dp),
    ) {
        Text(
            modifier = Modifier.padding(bottom = 16.dp, top = 50.dp),
            text = "spurr.",
            style = TextStyle(
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold,
            )
        )
        Text(
            modifier = Modifier
                .padding(top = 20.dp),
            text = "Sign in",
            style = TextStyle(
                fontSize = 30.sp
            )
        )
        Text(
            modifier = Modifier.padding(top = 10.dp),
            text = "Please, Enter your email and password",
            color = Color(0xFF797979),
            style = TextStyle(
                fontSize = 14.sp
            )
        )
        OutlinedTextField(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 50.dp),

            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),

            value = temText.value,
            onValueChange = { temText.value = it },

            label = { Text("Email") },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email Icon"
                )
            }
        )
        OutlinedTextField(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 10.dp),

            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),

            value = temText.value,
            onValueChange = { temText.value = it },

            label = { Text("Password") },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Password Icon"
                )
            }
        )
        Text(
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 10.dp, end = 20.dp),
            text = "Forget password?",
            color = Color(0xFF797979),
            style = TextStyle(
                fontSize = 14.sp,
                textAlign = TextAlign.End
            )
        )
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors().copy(
                containerColor = Color(0xFFE76C63)
            ),
            modifier = Modifier
                .padding(top = 65.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = "Sign in"

            )
        }
        Text(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 80.dp),
            text = "Don't have an account? Sign up",
            style = TextStyle(
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
        )
        Text(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 10.dp),
            text = "Create an account",
            color = Color(0xFFDF5956),
            style = TextStyle(
                fontSize = 17.sp,
                textAlign = TextAlign.Center
            )
        )
    }
}