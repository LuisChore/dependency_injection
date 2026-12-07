package com.vazch.dependencyinjection.data

import android.util.Log
import com.vazch.dependencyinjection.domain.ExampleRepository
import com.vazch.dependencyinjection.domain.Item
import javax.inject.Inject

/** The repository implementation that is used in the app. */
/** It usually works with:
 *
 * Local Data Sources: Data from user's device, such as a database or file system.
 * Remote Data Sources: Data from a remote server, such as a REST API or cloud storage
 *
 */
class ExampleRepositoryImpl @Inject constructor(
    private val database: Database
) : ExampleRepository {
    override fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "Repository: exampleMethod $item")
        database.exampleMethod(item)
    }
}