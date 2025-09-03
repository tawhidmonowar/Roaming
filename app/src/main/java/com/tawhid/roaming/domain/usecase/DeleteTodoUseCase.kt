package com.tawhid.roaming.domain.usecase

import com.tawhid.roaming.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.deleteTodo(id)
}