package com.example.partypreptracker

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/**
 * Displays the PartyPrepTracker logo/title for 3 seconds (3000ms),
 * then transitions automatically to the Main Screen.
 */
class SplashActivity : AppCompatActivity() {

    private val splashDelayMillis: Long = 3000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splashscreen)

        // Navigate to MainActivity after the splash delay (screen navigation).
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // remove splash from the back stack
        }, splashDelayMillis)
    }
}
