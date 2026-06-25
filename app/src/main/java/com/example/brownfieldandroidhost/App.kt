package com.example.brownfieldandroidhost

import android.app.Application
import android.content.Intent
import com.example.brownfieldapptest.HostNavigator
import com.example.brownfieldapptest.ReactNativeHostManager

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        ReactNativeHostManager.initialize(this) {
            println("JS bundle loaded")
        }

        // Map RN navigation routes (from the HostNavigation TurboModule) to native
        // navigation. ScreenA's "Go to details" opens the ScreenB surface; ScreenB's
        // "Ir a carga de fondos" opens the native FundsLoadingActivity. Each lands on
        // top of the current activity, so the Android back stack handles "back".
        HostNavigator.handler = { activity, route ->
            when (route) {
                "ScreenA", "ScreenB" ->
                    activity.startActivity(ReactScreenActivity.intent(activity, route))
                "FundsLoading" ->
                    activity.startActivity(Intent(activity, FundsLoadingActivity::class.java))
            }
        }
    }
}
