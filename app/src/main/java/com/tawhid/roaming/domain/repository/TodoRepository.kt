package com.tawhid.roaming.domain.repository

import com.tawhid.roaming.domain.model.TodoModel
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getTodos(): Flow<List<TodoModel>>
    suspend fun addTodo(title: String)
    suspend fun deleteTodo(id: Int)
}