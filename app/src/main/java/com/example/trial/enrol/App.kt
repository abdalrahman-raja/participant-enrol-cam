package com.example.trial.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("participant-enrol-cam", "engine ready=$ok ($message)") }
    }
}
