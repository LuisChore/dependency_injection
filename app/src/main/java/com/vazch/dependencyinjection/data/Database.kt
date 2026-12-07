package com.vazch.dependencyinjection.data

import android.content.Context
import android.util.Log
import com.vazch.dependencyinjection.domain.Item
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class Database @Inject constructor(
    @ApplicationContext private val context: Context
) {
    init {
        // to track how many times the Database is created, and to see if the context is correct
        Log.d("ExampleTest", "Database: init $context")
    }
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "Database: exampleMethod $item $context")
    }
}