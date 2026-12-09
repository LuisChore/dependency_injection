package com.vazch.dependencyinjection.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.domain.Item
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ExampleViewModel2 @Inject constructor(
    private val useCase: ExampleUseCase,
): ViewModel() {
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "ExampleViewModel2: exampleMethod $item")
        useCase(item)
    }
}
