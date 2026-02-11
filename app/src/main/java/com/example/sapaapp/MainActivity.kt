package com.example.sapaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var isDarkMode by remember { mutableStateOf(false) }
            var name by remember { mutableStateOf("") }
            var greeting by remember { mutableStateOf("") }

            val backgroundColor = if (isDarkMode) Color(0xFF121212) else Color.White
            val textColor = if (isDarkMode) Color.White else Color.Black

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = backgroundColor
            ) { innerPadding ->

                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Spacer(modifier = Modifier.height(60.dp))

                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Masukkan Nama", color = textColor) },
                            textStyle = LocalTextStyle.current.copy(color = textColor),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = textColor,
                                unfocusedBorderColor = textColor
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                greeting = "Hello $name"
                            }
                        ) {
                            Text("Sapa")
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.titleMedium,
                            color = textColor
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {

                        Icon(
                            imageVector = if (isDarkMode)
                                Icons.Filled.DarkMode
                            else
                                Icons.Filled.LightMode,
                            contentDescription = null,
                            tint = textColor,
                            modifier = Modifier.size(20.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = { isDarkMode = it },
                            modifier = Modifier.scale(0.9f)
                        )
                    }
                }
            }
        }
    }
}
