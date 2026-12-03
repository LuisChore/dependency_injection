package com.vazch.dependencyinjection.di

import com.vazch.dependencyinjection.data.Database
import com.vazch.dependencyinjection.data.ExampleRepositoryImpl
import com.vazch.dependencyinjection.domain.ExampleRepository
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.presentation.ExampleViewModel
import com.vazch.dependencyinjection.presentation.MainActivity

class Component {
    val database = Database()
    val repository: ExampleRepository = ExampleRepositoryImpl(database)
    val useCase = ExampleUseCase(repository)
    val viewModel = ExampleViewModel(useCase)

    fun inject(activity: MainActivity) {
        activity.exampleViewModel = viewModel
    }
}