package com.vazch.dependencyinjection.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vazch.dependencyinjection.data.Database
import com.vazch.dependencyinjection.data.ExampleRepositoryImpl
import com.vazch.dependencyinjection.di.Component
import com.vazch.dependencyinjection.domain.ExampleRepository
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.domain.Item
import com.vazch.dependencyinjection.presentation.ui.theme.DependencyInjectionTheme

/** Inversion of Control (IoC):
 * Inversion of Control is a design principle in which the control of objects or portions of a program
 * is transferred to a container or framework. It is used to increase the modularity of the program
 * and make it easier to test and maintain.
 *
 * Dependency Injection (DI):
 * Dependency Injection is a design pattern that implements Inversion of Control, it allows us to
 * inject dependencies into a class, instead of the class creating the dependencies itself.
 *
 *
 * Service Locator:
 * Service Locator is a design pattern that allows us to locate and retrieve dependencies from a
 * central registry, instead of injecting them into a class.
 *
 *
 * Benefits of Dependency Injection:
 * 1. It makes the code more modular and easier to test.
 * 2. It makes the code more maintainable and easier to change.
 * 3. It makes the code more reusable and easier to extend.
 *
 */

/** Dependency Injection
 *
 *
 * Rule: A component (class, module or function) should not create its own dependencies, they
 * should be supplied to it from the outside
 *
 * Constructor injections: Dependencies are provided through the constructor of the class, this is
 * the most common and recommended way of injecting dependencies, the responsibility of providing
 * the dependencies is not on the class itself, but on the code that uses the class.
 *
 *
 */

/** Component
 * In the dependency injection pattern there is a class responsible for creating and providing all
 * the dependencies, this class is called a component
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        // Phase 1: Wrong way of creating dependencies, the responsibility of providing the dependencies is on the class itself
        /**
         * Issues:
         * 1. It breaks the Clean Architecture, presentation layer should not depend on the data layer,
         *   it should depend on the domain layer
         * 2. MainActivity is the responsibility of creating the dependencies, it should not be responsible for that.
         * 3. Lifetimes don't match. onCreate runs again on every configuration change, such as rotation.
         *    It builds a fresh Database, repository and use case each time. But the ViewModel survives and keeps the first ones,
         *    so the new objects are wasted
         *
         */
//        val database = Database()
//        val repository: ExampleRepository = ExampleRepositoryImpl(database)
//        val useCase = ExampleUseCase(repository)

        // Component. Constructor Injection:

        // Phase 2: Service Locator, the responsibility of providing the dependencies is on the component, not on the class itself
        /**
         *  During this phase, in most of the layers, we only define the dependency in the constructor
         *  and someone else (Component) injects it
         *
         *  For the MainActivity is different, because we are still requesting it ourselves to the Component,
         *  this approach is called Service Locator, because the MainActivity is locating its dependencies from the Component
         *
         *  In the Dependency Injection Pattern we only create the variables we want to see, someone
         *  else assigns values to them. Requesting the dependencies ourselves is the Service Locator Pattern
         *
         *  Issues:
         *
         *   1. Hidden dependencies. If you look at any class that uses the locator, you can't tell
         *     what it needs, because its constructor doesn't show it.
         *   2. The Component still lives in the Activity, so its lifetime is wrong. On every rotation,
         *    onCreate runs again and builds a new Component, which builds a whole new ExampleViewModel.
         *    The viewModel {} factory only calls that lambda the first time, so after that the
         *    new instance is thrown away.
         */
        val component = Component()


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DependencyInjectionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ExampleScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel{
//                            ExampleViewModel(
//                                useCase = useCase
//                            )
                            component.viewModel

                        }
                    )
                }
            }
        }
    }
}


@Composable
fun ExampleScreen(
    modifier: Modifier = Modifier,
    viewModel: ExampleViewModel,
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Button(
            modifier = Modifier.padding(16.dp),
            onClick = {
                viewModel.exampleMethod(Item(id = 0))
            }
        ){
            Text(text = "Click me")
        }
    }
}



















