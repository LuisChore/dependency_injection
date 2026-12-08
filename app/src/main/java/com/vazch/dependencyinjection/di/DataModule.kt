package com.vazch.dependencyinjection.di

import android.content.Context
import com.vazch.dependencyinjection.data.Database
import com.vazch.dependencyinjection.data.ExampleRepositoryImpl
import com.vazch.dependencyinjection.domain.ExampleRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Singleton
    @Binds
    fun bindExampleRepository(
        impl: ExampleRepositoryImpl
    ): ExampleRepository


    companion object{
        @Singleton
        @Provides
        fun provideDatabase(
            @ApplicationContext context: Context
        ): Database {
            return Database.getInstance(context)
        }
    }

}