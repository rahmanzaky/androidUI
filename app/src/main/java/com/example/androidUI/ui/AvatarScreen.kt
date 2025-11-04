package com.example.androidUI.ui
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.androidUI.R


@Composable
fun AvatarScreen(navController: NavController) {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Customize Your Avatar", style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(top = 50.dp), fontWeight = FontWeight.Bold
        )

        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Image(painter = painterResource(id = R.drawable.head), contentDescription = "Head")

            if (showBrow) {
                Image(painter = painterResource(id = R.drawable.brow), contentDescription = "Brow",
                    modifier = Modifier.offset(x = 0.dp, y = (-45).dp))
            }
            if (showEye) {
                Image(painter = painterResource(id = R.drawable.eyes), contentDescription = "Eye",
                    modifier = Modifier.offset(x = 0.dp, y = (-4).dp))
            }
            if (showNose) {
                Image(painter = painterResource(id = R.drawable.nose), contentDescription = "Nose",
                    modifier = Modifier.offset(x = 0.dp, y = (42).dp))
            }
            if (showMouth) {
                Image(painter = painterResource(id = R.drawable.lips), contentDescription = "Mouth",
                    modifier = Modifier.offset(x = 0.dp, y = (96).dp))
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            CheckboxWithLabel(label = "Brow", checked = showBrow, onCheckedChange = { showBrow = it })
            CheckboxWithLabel(label = "Eye", checked = showEye, onCheckedChange = { showEye = it })
            CheckboxWithLabel(label = "Nose", checked = showNose, onCheckedChange = { showNose = it })
            CheckboxWithLabel(label = "Mouth", checked = showMouth, onCheckedChange = { showMouth = it })
        }
    }
}

@Composable
fun CheckboxWithLabel(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(label)
    }
}