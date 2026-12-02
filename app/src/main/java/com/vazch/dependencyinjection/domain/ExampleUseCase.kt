package com.vazch.dependencyinjection.domain

import android.util.Log

class ExampleUseCase(
    private val repository: ExampleRepository
) {
    operator fun invoke(item: Item) {
        Log.d("ExampleTest", "ExampleUseCase: invoke $item")
        repository.exampleMethod(item)
    }
}