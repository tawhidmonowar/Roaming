package com.tawhid.roaming.di

import androidx.room.Room
import com.tawhid.roaming.TodoViewModel
import com.tawhid.roaming.data.database.TodoDatabase
import com.tawhid.roaming.data.repository.TodoRepositoryImpl
import com.tawhid.roaming.domain.repository.TodoRepository
import com.tawhid.roaming.domain.usecase.AddTodoUseCase
import com.tawhid.roaming.domain.usecase.DeleteTodoUseCase
import com.tawhid.roaming.domain.usecase.GetTodosUseCase
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val AndroidKoinModules = module {

    // Database
    single {
        Room.databaseBuilder(
            androidApplication(),
            TodoDatabase::class.java,
            TodoDatabase.NAME
        ).build()
    }

    // DAO
    single { get<TodoDatabase>().getTodoDao() }

    // Repository
    single<TodoRepository> { TodoRepositoryImpl(get()) }

    // UseCases
    factory { GetTodosUseCase(get()) }
    factory { AddTodoUseCase(get()) }
    factory { DeleteTodoUseCase(get()) }

    viewModel { TodoViewModel(get(), get(), get()) }
}