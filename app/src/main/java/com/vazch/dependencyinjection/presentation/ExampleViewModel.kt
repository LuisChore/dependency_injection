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

@HiltViewModel(assistedFactory = ExampleViewModel.Factory::class)
class ExampleViewModel @AssistedInject constructor(
    private val useCase: ExampleUseCase,
    @Assisted("item") private val item: Item,
): ViewModel() {
    fun exampleMethod() {
        Log.d("ExampleTest", "ExampleViewModel: exampleMethod $item")
        useCase(item)
    }

    @AssistedFactory
    interface Factory {
        fun create(@Assisted("item") item: Item): ExampleViewModel
    }
}

// Manual Assisted Injection
class ExampleViewModelFactory @Inject constructor(
    private val useCase: ExampleUseCase,
) {
    fun create(item: Item): ExampleViewModel {
        return ExampleViewModel(useCase, item)
    }
}