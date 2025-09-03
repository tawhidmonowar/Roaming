package com.tawhid.roaming.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Query("SELECT * FROM Todo ORDER BY createdAt DESC")
    fun getAllTodo(): Flow<List<Todo>>

    @Insert
    suspend fun addTodo(todo: Todo)

    @Query("Delete FROM Todo where id = :id")
    suspend fun deleteTodo(id: Int)

}