package com.example.tugas1_hitungluas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tugas1_hitungluas.ui.theme.Tugas1hitungluasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tugas1hitungluasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HitungLuasScreen()
                }
            }
        }
    }
}

@Composable
fun HitungLuasScreen() {
    var panjang by remember {mutableStateOf("")}
    var lebar by remember {mutableStateOf("")}
    var hasil by remember {mutableStateOf("")}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = panjang,
            onValueChange = { panjang = it },
            label = { Text("Masukkan Panjang") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = lebar,
            onValueChange = { lebar = it },
            label = { Text("Masukkan Lebar") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val p = panjang.toDoubleOrNull()
                val l = lebar.toDoubleOrNull()
                hasil = if (p != null && l != null) {
                    "Luas = ${p * l}"
                } else {
                    "Input tidak valid"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Hitung Luas")
        }
        Text(
            text = hasil,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HitungLuasScreenPreview() {
    Tugas1hitungluasTheme {
        HitungLuasScreen()
    }
}
