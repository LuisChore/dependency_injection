package com.vazch.dependencyinjection

import android.app.Application
import com.vazch.dependencyinjection.di.Component

class DIApp: Application() {
    val component = Component(this)
}