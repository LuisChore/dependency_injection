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
import com.vazch.dependencyinjection.DIApp
import com.vazch.dependencyinjection.data.Database
import com.vazch.dependencyinjection.data.ExampleRepositoryImpl
import com.vazch.dependencyinjection.di.Component
import com.vazch.dependencyinjection.domain.ExampleRepository
import com.vazch.dependencyinjection.domain.ExampleUseCase
import com.vazch.dependencyinjection.domain.Item
import com.vazch.dependencyinjection.presentation.ui.theme.DependencyInjectionTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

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


// Dagger-Hilt
/**
 * Dagger-Hilt is a dependency injection library for Android that is built on top of Dagger, it provides
 * a set of annotations and classes that make it easier to use Dagger in Android apps,
 * it is a fully supported library by Google, and it is the recommended way of using Dagger
 * in Android apps, it is also the recommended way of using dependency injection in Android apps.
 *
 * Constructor Injection: Dagger-Hilt uses constructor injection to provide dependencies, it generates
 * the code that creates the dependencies and injects them into the classes that need them. Those
 * classes are annotated with @Inject, and the dependencies are provided through the constructor of the class
 * during compile time, so we don't have to write any code to create the dependencies or inject them into the classes.
 *
 * Application Context: Dagger-Hilt provides a way to access the application context from any class that needs it, it is
 * done by annotating the class with @HiltAndroidApp, and then we can access the application context from any class that
 * needs it by using the @ApplicationContext annotation.
 *
 * Property Injection: Dagger-Hilt also provides a way to inject dependencies into properties of a class,
 * it is done by annotating the property with @Inject, and then we can access the property from any class that needs it.
 * In order for the component to call the property injection, the class needs to be annotated with @AndroidEntryPoint.*
 *
 * Internally a Component will be created with all the dependencies.
 *
 */

/**
 * Modules in Dependency Injection (Hilt):
 * If we cannot put the Inject in a Constructor (i.e. an interface) and still need to tell the
 * component how to create certain dependencies, we use modules. A module is a class that is annotated
 * with @Module and contains methods that are annotated with Provides to tell the component how to
 * create these dependencies
 *
 * InstallIn  annotation:
 * The annotation @InstallIn is used to specify the component in which the module will be installed, it is used to tell
 * the component which dependencies are provided by the module, and it is used to specify the scope of the dependencies
 * provided by the module
 * For example, if we want to provide a dependency that is scoped to the activity, we can use the
 * @InstallIn(ActivityComponent::class) annotation, and the dependency will be created and destroyed
 * along with the activity, if we want to provide a dependency that is scoped to the application, we
 * can use the @InstallIn(SingletonComponent::class) annotation, and the dependency will be created
 * and destroyed along with the application. There is also ViewModelComponent
 *
 *
 * @Singleton
 * Annotation used to make the dependency being created only once and live as long as the component
 * exists, for example, if we use the @Singleton annotation in a dependency that is provided by a module that is
 * installed in the SingletonComponent, the dependency will be created only once and will be shared
 * between all the activities that need it.
 *
 * @Binds
 * Annotation used to bind an interface to an implementation, for example, if we want to bind
 * the ExampleRepository interface to the ExampleRepositoryImpl class, we can use the @Binds annotation
 * Function signature must be abstract with one parameter (the implementation) and return the
 * interface that we want to bind to the implementation
 *
 * @Binds vs @Provides
 * Use @Binds to  map an interface or base type to an existing implementation.
 *
 * Use @Provides when you need custom creation logic or are wrapping external/inowned types
 * like Retrofit instance or SharedPreferences
 *
 */

/** Assisted Injection:
 * Assisted Injection is a feature of Dagger-Hilt that allows us to inject dependencies into
 * classes that are created at runtime, for example, if we want to create a class that takes a parameter,
 * and we want to inject it into the class, we can use Assisted Injection.
 *
 * The Manual Process:
 *
 * It is done creating a Factory class that has only the known dependencies that our
 * class requires, those dependencies are already in the dependency Graph, so we can annotate the
 * Factory with @Inject constructor, then the Factory will have a create method that accepts
 * the runtime parameters and returns the class. We "Property Inject" the Factory class
 * and call the create method when we have available the runtime parameters.
 *
 *
 * The Hilt Approach:
 * It is done by annotating the constructor of the class with @AssistedInject, and then
 * we can use the @Assisted annotation to inject the parameters into the class. Then we need
 * to create an interface Factory with the annotation @assistedFactory, and then we need to
 * include a method in the interface that returns the class and has the same parameters as the constructor.
 * Hilt library will generate the Factory class for us, and we can inject the dependencies into the class
 *
 *
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

//    @Inject
//    lateinit var exampleViewModelFactory: ExampleViewModelFactory

    @Inject
    lateinit var exampleViewModelFactory: ExampleViewModel.Factory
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

        // Manual DI container (Component) used as a Service Locator from MainActivity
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

        //val component = Component()


        // Phase 3: Property Injection
        /**
         * In the dependency injection pattern, we only create the variables we want to see. if
         * constructor injection is not possible, we can use property injection, which is a way of injecting
         * dependencies into a class through its properties, instead of its constructor.
         *
         * We declare the variables we want to see, and the Component assigns values to them.
         *
         *  Issues:
         *
         *  1. Weaker encapsulation. viewModel has to be a public, mutable var so that Component can set it.
         *    Any code can overwrite it, and you can't make it a val.
         *  2. After a rotation, two different ViewModels are in play. Component is still created in
         *     onCreate, so after a rotation inject gives the property a new ExampleViewModel.
         *     But viewModel { viewModel } returns the instance the ViewModelStore already holds,
         *     so the UI keeps using the original. Any Activity code that uses this.exampleViewModel
         *     directly would talk to a different, unmanaged instance than the UI does.
         *
         */

        // Phase 4: App-level Component in custom Application class
        /**
         * Dependency Graph: The Component class is responsible for creating the dependency graph,
         * which is a directed graph that shows the dependencies between the different classes in the app.
         *
         * Dependencies created at runtime: There are some dependencies that can only be created at runtime,
         * for example, the Context class, which is only available after the app has started,
         *
         * Dependency lifecycle: Everytime a Component class is created, the objects from the dependency
         * graph are created again, if we create the component in the MainActivity, it will be created again on
         * every configuration change, such as rotation,
         *
         * Context Subclasses:
         * 1. Activity: The Activity class is a subclass of the Context class, it is used to create the UI of the app
         * 2. Application: The Application class is a subclass of the Context class, it is used to create the app,
         *     it is created before any Activity is created, and it is destroyed after all Activities are destroyed.
         *
         * If we create our Component in the Application class it will have the same lifecycle as the app,
         * and it will be created only once, and it will be destroyed when the app is destroyed.
         * All the dependencies created in the Component way will be practically singletons if we use
         * the dependencies from the Component, (although they are not technically singletons, because they are not created using the Singleton pattern)
         *
         * If we want to create a different instance of one of the dependencies from the Component Class
         * everytime is called, instead of assigning a variable we can overwrite the getter
         */

        /**
         * Down casting: The Component class is created in the Application class, but we need to access
         * it from the MainActivity class, which is a subclass of the Context class, so we need to
         * downcast the Application class to the DIApp class, and then we can access the Component instance.
         */
//        val component = (application as DIApp).component
//        component.inject(this)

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


//                            component.viewModel

                            exampleViewModelFactory.create(
                                item = Item(
                                    id = 1,
                                )
                            )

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
                viewModel.exampleMethod()
            }
        ){
            Text(text = "Click me")
        }
    }
}



















