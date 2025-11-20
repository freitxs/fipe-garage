package com.example.fipegarage.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedCarDao {
    @Query("SELECT * FROM saved_cars ORDER BY quotedAt DESC")
    fun observeAll(): Flow<List<SavedCarEntity>>

    @Query("SELECT * FROM saved_cars WHERE id = :id")
    suspend fun getById(id: Long): SavedCarEntity?

    @Insert
    suspend fun insert(entity: SavedCarEntity)

    @Update
    suspend fun update(entity: SavedCarEntity)

    @Query("UPDATE saved_cars SET notes = :notes WHERE id = :id")
    suspend fun updateNotes(id: Long, notes: String)

    @Delete
    suspend fun delete(entity: SavedCarEntity)
}
