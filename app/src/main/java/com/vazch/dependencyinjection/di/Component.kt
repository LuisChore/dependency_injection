package com.vazch.dependencyinjection.di

import android.content.Context
import com.vazch.dependencyinjection.data.Database
import com.vazch.dependencyinjection.data.ExampleRepositoryImpl
import com.vazch.dependencyinjection.domain.ExampleRepository
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.domain.Item
import com.vazch.dependencyinjection.presentation.ExampleViewModel
import com.vazch.dependencyinjection.presentation.MainActivity

class Component(
    private val context: Context,
) {
    val database = Database.getInstance(context)
    val repository = ExampleRepositoryImpl(database)
    val useCase = ExampleUseCase(repository)
    val viewModel
        get() = ExampleViewModel(useCase, Item(1))

    fun inject(activity: MainActivity) {
        //activity.exampleViewModel = viewModel
    }
}