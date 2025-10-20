package com.example.keuanganku.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.keuanganku.data.Transaction
import com.example.keuanganku.data.TransactionType
import com.example.keuanganku.ui.theme.PemasukanColor
import com.example.keuanganku.ui.theme.PengeluaranColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    transaction: Transaction,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Transaksi") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = transaction.name,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider()
                    InfoRow("Jumlah:", formatRupiah(transaction.amount))
                    InfoRow("Jenis:", if (transaction.type == TransactionType.PEMASUKAN) "Pemasukan" else "Pengeluaran")
                    InfoRow("Tanggal:", transaction.date)
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
        Text(
            text = value,
            fontSize = 18.sp,
            color = if (label == "Jumlah:") {
                if (value.contains("-")) PengeluaranColor else PemasukanColor
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            fontWeight = if (label == "Jumlah:") FontWeight.Bold else FontWeight.Normal
        )
    }
}