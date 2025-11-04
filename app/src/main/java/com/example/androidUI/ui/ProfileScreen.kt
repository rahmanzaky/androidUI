package com.example.androidUI.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material3.AlertDialog
import androidx.compose.ui.window.DialogProperties
import com.example.androidUI.R

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ProfileScreen(navController: NavController) {
    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium,


            textAlign = TextAlign.Center, fontWeight = Bold)
        Spacer(modifier = Modifier.height(90.dp))

        Image(
            painter = painterResource(id = R.drawable.foto),
            contentDescription = "Profile Picture",
            modifier = Modifier.size(300.dp)
        )
        Spacer(modifier = Modifier.height(26.dp))

        Text("Greetings!", style = MaterialTheme.typography.headlineMedium)
        Text("This is your personal information, Erza!")
        Spacer(modifier = Modifier.height(26.dp))
        Text("Full Name: Rahman Zaky")
        Text("Username: rahmanzaky")
        Text("Email: rahmanzaky@student.ub.ac.id")
        Text("NIM: 235150401111030")

        Spacer(modifier = Modifier.height(15.dp))


        Spacer(modifier = Modifier.weight(1f))

        var showDialog by remember { mutableStateOf(false) }

        Button(onClick = {
            showDialog = true
        },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Companion.DarkGray),
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text("Show Avatar Page as Dialog")

        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("This is Avatar as Dialog guys!") },
                text = { Image(
                        painter = painterResource(id = R.drawable.head),
                        contentDescription = "head",
                        modifier = Modifier.size(200.dp)
                        ); Image(
                        painter = painterResource(id = R.drawable.nose),
                        contentDescription = "nose",
                        modifier = Modifier
                            .size(30.dp)
                            .offset(x = 87.dp, y = (100).dp)
                        ); Image(
                        painter = painterResource(id = R.drawable.brow),
                        contentDescription = "brow",
                        modifier = Modifier
                            .size(90.dp)
                            .offset(x = 57.dp, y = (40).dp)
                        ); Image(
                        painter = painterResource(id = R.drawable.eyes),
                        contentDescription = "eyes",
                        modifier = Modifier
                            .size(90.dp)
                            .offset(x = 57.dp, y = (55).dp)
                        ); Image(
                        painter = painterResource(id = R.drawable.lips),
                        contentDescription = "lips",
                        modifier = Modifier
                            .size(37.dp)
                            .offset(x = 85.dp, y = (120).dp)
                        )
                },
                confirmButton = {
                    Button(onClick = { showDialog = false }) { Text("Close") }
                },
                properties = DialogProperties(usePlatformDefaultWidth = false))
        }

        Button(onClick = {
            navController.navigate("avatar")
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Customize Avatar Page")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(onClick = {
            navController.navigate("login") {
                popUpTo("login") { inclusive = true }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Logout")
        }
    }
}