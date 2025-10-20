package com.example.keuanganku.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.keuanganku.data.Transaction
import com.example.keuanganku.data.TransactionType
import com.example.keuanganku.ui.theme.PemasukanColor
import com.example.keuanganku.ui.theme.PengeluaranColor
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val sampleTransactions = mutableStateOf(listOf<Transaction>())

fun formatRupiah(amount: Double): String {
    val localeID = Locale("in", "ID")
    val format = NumberFormat.getCurrencyInstance(localeID)
    format.maximumFractionDigits = 0
    return format.format(amount)
}

@Composable
fun HomeScreen(
    onItemClick: (Transaction) -> Unit
) {
    val transactions = sampleTransactions.value
    val totalBalance = transactions.sumOf { it.amount }
    val dateFormatter = remember { SimpleDateFormat("dd MMMM yyyy", Locale("in", "ID")) }
    val sortedTransactions = remember(transactions) {
        transactions.sortedByDescending { transaction ->
            dateFormatter.parse(transaction.date) ?: Date(0)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TotalBalanceCard(balance = totalBalance)
        Spacer(modifier = Modifier.height(24.dp))
        Text("Riwayat Transaksi", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(sortedTransactions, key = { it.id }) { transaction ->
                TransactionItem(transaction = transaction, onClick = { onItemClick(transaction) })
            }
        }
    }
}

@Composable
fun TotalBalanceCard(balance: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Total Saldo Anda", style = MaterialTheme.typography.bodyLarge)
            Text(
                text = formatRupiah(balance),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = if (balance >= 0) PemasukanColor else PengeluaranColor
            )
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction, onClick: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 })
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = transaction.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = transaction.date,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = formatRupiah(transaction.amount),
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (transaction.type == TransactionType.PEMASUKAN) PemasukanColor else PengeluaranColor,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}