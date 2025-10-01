package com.example.project1androidui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project1androidui.R

@Composable
fun AvatarScreen(onNavigateToProfile: () -> Unit) {
    // State untuk mengontrol visibilitas setiap komponen wajah
    var showRambut by remember { mutableStateOf(true) }
    var showAlis by remember { mutableStateOf(true) }
    var showMata by remember { mutableStateOf(true) }
    var showTelinga by remember { mutableStateOf(true) }
    var showHidung by remember { mutableStateOf(true) }
    var showMulut by remember { mutableStateOf(true) }
    var showKacamata by remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Kolom untuk Avatar
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Buat Avatarmu!", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(24.dp))

                Box(
                    modifier = Modifier.size(280.dp), // Container utama avatar
                    contentAlignment = Alignment.Center
                ) {
                    // Telinga
                    if (showTelinga) {
                        Image(
                            painter = painterResource(id = R.drawable.telinga),
                            contentDescription = "Telinga",
                            modifier = Modifier
                                .size(110.dp)
                                .offset(x = (-1).dp, y = -35.dp)
                        )
                    }

                    // Wajah
                    Image(
                        painter = painterResource(id = R.drawable.wajah),
                        contentDescription = "Wajah",
                        modifier = Modifier
                            .size(250.dp)
                    )

                    // Alis
                    if (showAlis) {
                        Image(
                            painter = painterResource(id = R.drawable.alis),
                            contentDescription = "Alis",
                            modifier = Modifier
                                .size(60.dp)
                                .offset(y = (-55).dp)
                        )
                    }

                    // Mata
                    if (showMata) {
                        Image(
                            painter = painterResource(id = R.drawable.mata),
                            contentDescription = "Mata",
                            modifier = Modifier
                                .size(55.dp)
                                .offset(y = (-45).dp)
                        )
                    }

                    // Hidung
                    if (showHidung) {
                        Image(
                            painter = painterResource(id = R.drawable.hidung),
                            contentDescription = "Hidung",
                            modifier = Modifier
                                .size(15.dp)
                                .offset(y = -31.dp)
                        )
                    }

                    // Mulut
                    if (showMulut) {
                        Image(
                            painter = painterResource(id = R.drawable.mulut),
                            contentDescription = "Mulut",
                            modifier = Modifier
                                .size(60.dp)
                                .offset(y = -15.dp)
                        )
                    }

                    // Rambut
                    if (showRambut) {
                        Image(
                            painter = painterResource(id = R.drawable.rambut),
                            contentDescription = "Rambut",
                            modifier = Modifier
                                .size(155.dp)
                                .offset(y = (-80).dp)
                        )
                    }

                    // Kacamata
                    if (showKacamata) {
                        Image(
                            painter = painterResource(id = R.drawable.kacamata),
                            contentDescription = "Kacamata",
                            modifier = Modifier
                                .size(78.dp)
                                .offset(y = (-41).dp)
                        )
                    }
                }
            }

            // Kolom untuk Checkbox
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Komponen Wajah", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                CheckboxItem("Rambut", showRambut) { showRambut = it }
                CheckboxItem("Alis", showAlis) { showAlis = it }
                CheckboxItem("Mata", showMata) { showMata = it }
                CheckboxItem("Telinga", showTelinga) { showTelinga = it }
                CheckboxItem("Hidung", showHidung) { showHidung = it }
                CheckboxItem("Mulut", showMulut) { showMulut = it }
                CheckboxItem("Kacamata", showKacamata) { showKacamata = it }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onNavigateToProfile,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Simpan & Kembali")
                }
            }
        }
    }
}

@Composable
private fun CheckboxItem(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Spacer(modifier = Modifier.width(8.dp))
        Text(label)
    }
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun AvatarScreenPreview() {
    AvatarScreen(onNavigateToProfile = {})
}
