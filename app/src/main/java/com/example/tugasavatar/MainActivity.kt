package com.example.tugasavatar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AvatarScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var showEyes by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }
    var showBrow by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TugasAvatar", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63)
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(100.dp)
                        .height(8.dp)
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(50)
                        )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFE4E1))
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Avatar Box
            Box(
                modifier = Modifier
                    .size(width = 372.dp, height = 436.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                // wajah dasar
                Image(
                    painter = painterResource(id = R.drawable.wajah),
                    contentDescription = "Wajah",
                    modifier = Modifier.matchParentSize()
                )

                if (showBrow) {
                    Image(
                        painter = painterResource(id = R.drawable.alis),
                        contentDescription = "Alis",
                        modifier = Modifier
                            .size(width = 200.dp, height = 30.dp)
                            .offset(y = 162.dp)
                    )
                }

                if (showEyes) {
                    Image(
                        painter = painterResource(id = R.drawable.mata),
                        contentDescription = "Mata",
                        modifier = Modifier
                            .size(width = 189.dp, height = 58.dp)
                            .offset(y = 181.dp)
                    )
                }

                if (showNose) {
                    Image(
                        painter = painterResource(id = R.drawable.hidung),
                        contentDescription = "Hidung",
                        modifier = Modifier
                            .size(width = 47.dp, height = 33.dp)
                            .offset(y = 239.dp)
                    )
                }

                if (showMouth) {
                    Image(
                        painter = painterResource(id = R.drawable.bibir),
                        contentDescription = "Mulut",
                        modifier = Modifier
                            .size(width = 136.dp, height = 52.dp)
                            .offset(y = 281.dp)
                    )
                }
            }

            // Checkbox controller
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .wrapContentWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AvatarCheckbox("Brow", showBrow) { showBrow = it }
                    AvatarCheckbox("Eye", showEyes) { showEyes = it }
                    AvatarCheckbox("Nose", showNose) { showNose = it }
                    AvatarCheckbox("Mouth", showMouth) { showMouth = it }
                }
            }
        }
    }
}

@Composable
fun AvatarCheckbox(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFFFF9800),
                checkmarkColor = Color.White
            )
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(text = label, color = Color.Black)
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun PreviewAvatar() {
    MaterialTheme {
        AvatarScreen()
    }
}
