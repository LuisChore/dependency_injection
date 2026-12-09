package com.vazch.dependencyinjection.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vazch.dependencyinjection.domain.Item

@Composable
fun ExampleScreen(
    modifier: Modifier = Modifier,
    viewModel: ExampleViewModel = hiltViewModel(
        creationCallback = { factory: ExampleViewModel.Factory ->
            factory.create(item = Item(0))
        }
    )
) {
    Column (
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {
        Button(
            modifier = Modifier.padding(16.dp),
            onClick = {
                viewModel.exampleMethod()
            }
        ){
            Text(text = "Click me")
        }

        ExampleScreen2(
            modifier = Modifier.padding(16.dp),
        )


    }
}

