package com.vazch.dependencyinjection

import android.app.Application
import com.vazch.dependencyinjection.di.Component
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp
class DIApp: Application() {
    // val component = Component(this)
}