package com.tawhid.roaming.domain.usecase

import com.tawhid.roaming.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke() = repository.getTodos()
}