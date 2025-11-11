package com.example.amplitudesessionreplayuiissues

import android.app.Application
import com.amplitude.android.sessionreplay.SessionReplay
import java.util.Date

class MainApplication : Application() {

    private lateinit var sessionReplay: SessionReplay

    override fun onCreate() {
        super.onCreate()
        //Remove this initialization to fix UI issues
        sessionReplay = SessionReplay(
            apiKey = "dummy",
            context = this,
            deviceId = "dummy",
            sessionId = Date().time,
            sampleRate = 1.0f,
        )
    }

}