package com.example.sim.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("sim-shop-faces", "engine ready=$ok ($message)") }
    }
}
