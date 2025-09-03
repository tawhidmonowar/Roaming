package com.tawhid.roaming

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tawhid.roaming.domain.usecase.AddTodoUseCase
import com.tawhid.roaming.domain.usecase.DeleteTodoUseCase
import com.tawhid.roaming.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
) : ViewModel() {

    val todoList = getTodosUseCase()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addTodo(title: String) {
        viewModelScope.launch {
            addTodoUseCase(title)
        }
    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch {
            deleteTodoUseCase(id)
        }
    }
}