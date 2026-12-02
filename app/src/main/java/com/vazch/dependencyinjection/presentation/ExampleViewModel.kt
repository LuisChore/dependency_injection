package com.vazch.dependencyinjection.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.domain.Item

class ExampleViewModel(
    private val useCase: ExampleUseCase
): ViewModel() {
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "ExampleViewModel: exampleMethod $item")
        useCase(item)
    }
}