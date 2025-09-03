package com.tawhid.roaming.domain.usecase

import com.tawhid.roaming.domain.repository.TodoRepository

class AddTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(title: String) = repository.addTodo(title)
}