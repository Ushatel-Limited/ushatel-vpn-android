package com.ushatel.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF081426)
private val Gold = Color(0xFFD6AE55)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UShatelApp()
        }
    }
}

@Composable
fun UShatelApp() {
    var loggedIn by remember { mutableStateOf(false) }
    var connected by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            if (!loggedIn) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "USHATEL",
                        color = Gold,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                    Text(
                        "PREMIUM VPN",
                        color = Color.White,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(35.dp))

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") }
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") }
                    )

                    Spacer(Modifier.height(24.dp))

                    Button(
                        onClick = { loggedIn = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("LOGIN", color = Navy)
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(35.dp))

                    Text(
                        "USHATEL LIMITED",
                        color = Gold,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )

                    Text(
                        "VPN DASHBOARD",
                        color = Color.White
                    )

                    Spacer(Modifier.height(55.dp))

                    Text(
                        if (connected) "CONNECTED" else "DISCONNECTED",
                        color = if (connected) Color.Green else Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(25.dp))

                    Button(
                        onClick = { connected = !connected },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                    ) {
                        Text(
                            if (connected) "DISCONNECT" else "CONNECT",
                            color = Navy
                        )
                    }

                    Spacer(Modifier.height(25.dp))

                    Text(
                        "Server: Demo Server",
                        color = Color.White
                    )

                    Spacer(Modifier.height(20.dp))

                    TextButton(onClick = {
                        loggedIn = false
                        connected = false
                    }) {
                        Text("LOG OUT", color = Gold)
                    }
                }
            }
        }
    }
}
