package com.example.anrdemo

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val mainHandler = Handler(Looper.getMainLooper())
    private val clockFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.US)

    private lateinit var clockView: TextView
    private lateinit var statusView: TextView

    private val tickRunnable = object : Runnable {
        override fun run() {
            clockView.text = "UI alive  ${clockFormat.format(Date())}  uptime=${SystemClock.uptimeMillis()}"
            mainHandler.postDelayed(this, TICK_MS)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        clockView = findViewById(R.id.clock)
        statusView = findViewById(R.id.status)

        findViewById<Button>(R.id.triggerAnr).setOnClickListener {
            blockMainThread()
        }
        findViewById<Button>(R.id.secondTap).setOnClickListener {
            statusView.text = "Second tap handled at ${clockFormat.format(Date())}"
        }
    }

    override fun onResume() {
        super.onResume()
        mainHandler.post(tickRunnable)
    }

    override fun onPause() {
        mainHandler.removeCallbacks(tickRunnable)
        super.onPause()
    }

    /**
     * Blocks the main thread long enough for InputDispatcher to raise an
     * Input dispatching timed out ANR once another input event arrives.
     *
     * Phone timeout is typically 5s. This Cloud emulator sets
     * ro.hw_timeout_multiplier=3, so dispatchingTimeout is 15s. Sleep past that.
     */
    private fun blockMainThread() {
        statusView.text = getString(R.string.status_blocking)
        clockView.text = "FROZEN  main thread sleeping ${BLOCK_MS / 1000}s"
        Thread.sleep(BLOCK_MS)
        statusView.text = getString(R.string.status_unblocked)
    }

    companion object {
        private const val TICK_MS = 100L
        private const val BLOCK_MS = 25_000L
    }
}
