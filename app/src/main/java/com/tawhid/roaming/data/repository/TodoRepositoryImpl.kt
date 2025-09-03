package com.tawhid.roaming.data.repository

import com.tawhid.roaming.data.database.Todo
import com.tawhid.roaming.data.database.TodoDao
import com.tawhid.roaming.domain.model.TodoModel
import com.tawhid.roaming.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {

    override fun getTodos(): Flow<List<TodoModel>> {
        return dao.getAllTodo().map { todos ->
            todos.map { TodoModel(it.id, it.title, it.createdAt) }
        }
    }

    override suspend fun addTodo(title: String) {
        dao.addTodo(
            Todo(
                title = title,
                createdAt = Date()
            )
        )
    }

    override suspend fun deleteTodo(id: Int) {
        dao.deleteTodo(id)
    }
}