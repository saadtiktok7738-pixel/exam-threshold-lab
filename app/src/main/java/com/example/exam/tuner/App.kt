package com.example.exam.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("exam-threshold-lab", "engine ready=$ok ($message)") }
    }
}
