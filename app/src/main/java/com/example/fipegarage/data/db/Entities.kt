package com.example.fipegarage.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_cars")
data class SavedCarEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val brandName: String,
    val modelName: String,
    val yearLabel: String,
    val fuel: String,
    val fipeCode: String,
    val fipePrice: String,
    val quotedAt: Long,
    val notes: String = ""
)

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val query: String,
    val timestamp: Long
)
