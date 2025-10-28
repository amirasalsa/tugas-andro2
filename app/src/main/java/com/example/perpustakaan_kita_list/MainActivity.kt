package com.example.perpustakaan_kita_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PerpustakaanKitaApp()
                }
            }
        }
    }
}

@Composable
fun PerpustakaanKitaApp() {
    var selectedVisitor by remember { mutableStateOf<Visitor?>(null) }

    if (selectedVisitor == null) {
        VisitorListScreen(onVisitorClick = { visitor -> selectedVisitor = visitor })
    } else {
        VisitorDetailScreen(visitor = selectedVisitor!!, onBackClick = { selectedVisitor = null })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisitorListScreen(onVisitorClick: (Visitor) -> Unit) {
    val visitors = getVisitorList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Perpustakaan Kita",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visitors) { visitor ->
                VisitorCard(visitor = visitor, onClick = { onVisitorClick(visitor) })
            }
        }
    }
}

@Composable
fun VisitorCard(visitor: Visitor, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ganti warna dengan foto dari drawable
            Image(
                painter = painterResource(id = visitor.photoResId),
                contentDescription = "Foto ${visitor.nama}",
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = visitor.nama,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = visitor.jabatan,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = visitor.gender,
                    fontSize = 12.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisitorDetailScreen(visitor: Visitor, onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Pengunjung") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Foto profil pengunjung
            Image(
                painter = painterResource(id = visitor.photoResId),
                contentDescription = "Foto ${visitor.nama}",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(32.dp))

            DetailItem(label = "Nama", value = visitor.nama)
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem(label = "Gender", value = visitor.gender)
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem(label = "Email", value = visitor.email)
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem(label = "Jabatan", value = visitor.jabatan)
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem(label = "No. Anggota", value = visitor.nomorAnggota)
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem(label = "Bergabung", value = visitor.tanggalBergabung)
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}
