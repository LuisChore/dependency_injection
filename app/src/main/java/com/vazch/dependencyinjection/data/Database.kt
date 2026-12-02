package com.vazch.dependencyinjection.data

import android.util.Log
import com.vazch.dependencyinjection.domain.Item

class Database {
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "Database: exampleMethod $item")
    }
}