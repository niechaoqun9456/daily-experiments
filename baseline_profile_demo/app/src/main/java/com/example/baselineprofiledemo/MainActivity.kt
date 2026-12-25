package com.example.baselineprofiledemo

import android.os.Bundle
import android.view.Choreographer
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.profileinstaller.ProfileInstaller
import androidx.profileinstaller.ProfileVerifier
import com.example.baselineprofiledemo.sdk.FakeSdkBootstrap
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class MainActivity : AppCompatActivity() {

    private lateinit var breakdownView: TextView
    private lateinit var profileView: TextView
    private lateinit var sdkView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        StartupTrace.markActivityOnCreateStart()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        breakdownView = findViewById(R.id.breakdown)
        profileView = findViewById(R.id.profileStatus)
        sdkView = findViewById(R.id.sdkSummary)

        inflateStartupCards()
        bindSdkSummary()
        bindBreakdown()
        bindProfileStatus()

        StartupTrace.markActivityOnCreateEnd()

        Choreographer.getInstance().postFrameCallback {
            StartupTrace.markFirstFrame()
            reportFullyDrawn()
            bindBreakdown()
            // Sideloaded builds do not get Play's cloud profile. Write ours after
            // the first frame so the timed cold-start path stays clean.
            Thread({
                ProfileInstaller.writeProfile(applicationContext)
            }, "ProfileInstall").start()
        }
    }

    private fun inflateStartupCards() {
        val container = findViewById<LinearLayout>(R.id.cardContainer)
        val inflater = LayoutInflater.from(this)
        val report = FakeSdkBootstrap.lastReport
        repeat(StartupWorkConfig.CARD_COUNT) { index ->
            val card = inflater.inflate(R.layout.item_sdk_card, container, false)
            val module = report?.modules?.getOrNull(index % (report.moduleCount.coerceAtLeast(1)))
            card.findViewById<TextView>(R.id.cardTitle).text =
                module?.name ?: "module-$index"
            card.findViewById<TextView>(R.id.cardBody).text =
                "items=${module?.itemCount ?: 0}  checksum=${module?.checksum ?: 0}"
            container.addView(card)
        }
    }

    private fun bindSdkSummary() {
        val report = FakeSdkBootstrap.lastReport
        sdkView.text = if (report == null) {
            getString(R.string.sdk_missing)
        } else {
            getString(
                R.string.sdk_summary,
                report.moduleCount,
                report.elapsedMs,
                report.totalChecksum,
            )
        }
    }

    private fun bindBreakdown() {
        val snap = StartupTrace.snapshot()
        breakdownView.text = buildString {
            appendLine("process → App.onCreate     ${fmt(snap.processToAppMs)}")
            appendLine("Application.onCreate       ${fmt(snap.appOnCreateMs)}")
            appendLine("App end → Activity         ${fmt(snap.appToActivityMs)}")
            appendLine("MainActivity.onCreate      ${fmt(snap.activityOnCreateMs)}")
            appendLine("Activity end → first frame ${fmt(snap.activityToFirstFrameMs)}")
            append("Total to first frame       ${fmt(snap.totalToFirstFrameMs)}")
        }
    }

    private fun bindProfileStatus() {
        profileView.text = getString(R.string.profile_checking)
        val future = ProfileVerifier.getCompilationStatusAsync()
        future.addListener(
            {
                val status = future.get()
                val compiled = status.isCompiledWithProfile
                val installed = status.profileInstallResultCode
                runOnUiThread {
                    profileView.text = getString(
                        R.string.profile_status,
                        compiled.toString(),
                        installed,
                    )
                }
            },
            ContextCompat.getMainExecutor(this),
        )
    }

    private fun fmt(value: Long): String = if (value < 0L) "…" else "${value} ms"
}
