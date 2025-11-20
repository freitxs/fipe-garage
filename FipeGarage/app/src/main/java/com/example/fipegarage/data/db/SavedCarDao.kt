package com.example.fipegarage.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedCarDao {
    @Query("SELECT * FROM saved_cars ORDER BY quotedAt DESC")
    fun observeAll(): Flow<List<SavedCarEntity>>

    @Insert
    suspend fun insert(entity: SavedCarEntity)

    @Update
    suspend fun update(entity: SavedCarEntity)

    @Delete
    suspend fun delete(entity: SavedCarEntity)
}