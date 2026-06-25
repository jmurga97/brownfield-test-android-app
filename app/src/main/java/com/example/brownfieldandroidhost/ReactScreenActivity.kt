package com.example.brownfieldandroidhost

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.callstack.reactnativebrownfield.ReactNativeBrownfield

/**
 * Reusable host Activity that mounts a React Native surface chosen by the
 * `EXTRA_MODULE_NAME` intent extra ("ScreenA" or "ScreenB"). Both surfaces run
 * on the same brownfield ReactHost (initialized once in [App]).
 *
 * Must be a FragmentActivity/AppCompatActivity — `createView` requires it.
 */
class ReactScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val moduleName = intent.getStringExtra(EXTRA_MODULE_NAME) ?: "BrownfieldApp"
        val rnView = ReactNativeBrownfield.shared.createView(this, moduleName)
        setContentView(rnView)
    }

    companion object {
        private const val EXTRA_MODULE_NAME = "moduleName"

        fun intent(context: Context, moduleName: String): Intent =
            Intent(context, ReactScreenActivity::class.java)
                .putExtra(EXTRA_MODULE_NAME, moduleName)
    }
}
