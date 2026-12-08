package com.vazch.dependencyinjection.data

import android.content.Context
import android.util.Log
import com.vazch.dependencyinjection.domain.Item
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class Database private constructor(
    private val context: Context
) {
    init {
        // to track how many times the Database is created, and to see if the context is correct
        Log.d("ExampleTest", "Database: init $context")
    }
    fun exampleMethod(item: Item) {
        Log.d("ExampleTest", "Database: exampleMethod $item $context")
    }

    companion object{
        private var instance: Database? = null
        private val LOCK = Any()

        fun getInstance(context: Context): Database {
            instance?.let{ return it}
            synchronized(LOCK){
                instance?.let { return it }
                val newInstance = Database(context)
                instance = newInstance
                return newInstance
            }
        }

    }
}