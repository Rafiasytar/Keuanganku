package com.example.keuanganku.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

enum class TransactionType {
    PEMASUKAN, PENGELUARAN
}

@Parcelize
data class Transaction(
    val id: Long,
    val name: String,
    val amount: Double,
    val type: TransactionType,
    val date: String
) : Parcelable