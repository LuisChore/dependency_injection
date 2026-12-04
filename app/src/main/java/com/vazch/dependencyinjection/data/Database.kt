package com.vazch.dependencyinjection.data

import android.content.Context
import android.util.Log
import com.vazch.dependencyinjection.domain.Item

class Database(
    private val context: Context
) {
    init {
        // to track how many times the Database is created, and to see if the context is correct
        Log.d("ExampleTest", "Database: init $context")
    }
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "Database: exampleMethod $item $context")
    }
}