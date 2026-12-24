package com.example.anrdemo

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.CountDownLatch

class MainActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())
    private var heartbeatTicks = 0

    private val lockA = LockA()
    private val lockB = LockB()

    private lateinit var heartbeatView: TextView
    private lateinit var statusView: TextView

    private val heartbeatTick = object : Runnable {
        override fun run() {
            heartbeatTicks += 1
            heartbeatView.text = "Main-thread heartbeat: $heartbeatTicks"
            handler.postDelayed(this, HEARTBEAT_INTERVAL_MS)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        heartbeatView = findViewById(R.id.heartbeat)
        statusView = findViewById(R.id.status)

        findViewById<Button>(R.id.btnBlock).setOnClickListener {
            statusView.text = "Status: blocking main thread for ${AnrTriggers.MAIN_BLOCK_MS}ms"
            AnrTriggers.blockMainThread()
            statusView.text = "Status: main thread block finished"
        }

        findViewById<Button>(R.id.btnDeadlock).setOnClickListener {
            statusView.text = "Status: starting AB-BA deadlock on lockA / lockB"
            AnrTriggers.deadlockMainThread(
                lockA = lockA,
                lockB = lockB,
                workerReady = CountDownLatch(1),
                mainHoldsA = CountDownLatch(1),
            )
        }
    }

    override fun onResume() {
        super.onResume()
        handler.post(heartbeatTick)
    }

    override fun onPause() {
        handler.removeCallbacks(heartbeatTick)
        super.onPause()
    }

    companion object {
        private const val HEARTBEAT_INTERVAL_MS = 200L
    }
}
