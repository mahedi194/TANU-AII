
package com.tanu.ai

import android.app.Application

class TanuApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initializeApp()
    }

    private fun initializeApp() {
        // TANU AI application initialization.
        // Database, security and dependency
        // configuration will be added later.
    }
}
