package com.example.baselineprofiledemo.sdk

import android.content.Context
import android.os.SystemClock
import com.example.baselineprofiledemo.sdk.analytics.AnalyticsSdk
import com.example.baselineprofiledemo.sdk.crash.CrashSdk
import com.example.baselineprofiledemo.sdk.config.ConfigSdk
import com.example.baselineprofiledemo.sdk.network.NetworkSdk
import com.example.baselineprofiledemo.sdk.cache.CacheSdk
import com.example.baselineprofiledemo.sdk.flags.FlagsSdk
import com.example.baselineprofiledemo.sdk.image.ImageSdk
import com.example.baselineprofiledemo.sdk.logging.LoggingSdk
import com.example.baselineprofiledemo.sdk.auth.AuthSdk
import com.example.baselineprofiledemo.sdk.push.PushSdk
import com.example.baselineprofiledemo.sdk.ads.AdsSdk
import com.example.baselineprofiledemo.sdk.payment.PaymentSdk
import com.example.baselineprofiledemo.sdk.location.LocationSdk
import com.example.baselineprofiledemo.sdk.experiment.ExperimentSdk
import com.example.baselineprofiledemo.sdk.storage.StorageSdk
import com.example.baselineprofiledemo.sdk.metrics.MetricsSdk
import com.example.baselineprofiledemo.sdk.privacy.PrivacySdk
import com.example.baselineprofiledemo.sdk.search.SearchSdk
import com.example.baselineprofiledemo.sdk.download.DownloadSdk
import com.example.baselineprofiledemo.sdk.upload.UploadSdk
import com.example.baselineprofiledemo.sdk.sync.SyncSdk
import com.example.baselineprofiledemo.sdk.notify.NotifySdk
import com.example.baselineprofiledemo.sdk.session.SessionSdk
import com.example.baselineprofiledemo.sdk.profile.ProfileSdk
import com.example.baselineprofiledemo.sdk.feed.FeedSdk
import com.example.baselineprofiledemo.sdk.chat.ChatSdk
import com.example.baselineprofiledemo.sdk.media.MediaSdk
import com.example.baselineprofiledemo.sdk.share.ShareSdk
import com.example.baselineprofiledemo.sdk.review.ReviewSdk
import com.example.baselineprofiledemo.sdk.wallet.WalletSdk
import com.example.baselineprofiledemo.sdk.risk.RiskSdk
import com.example.baselineprofiledemo.sdk.device.DeviceSdk
import com.example.baselineprofiledemo.sdk.trace.TraceSdk
import com.example.baselineprofiledemo.sdk.abtest.AbtestSdk
import com.example.baselineprofiledemo.sdk.deeplink.DeeplinkSdk
import com.example.baselineprofiledemo.sdk.update.UpdateSdk
import com.example.baselineprofiledemo.sdk.badge.BadgeSdk
import com.example.baselineprofiledemo.sdk.theme.ThemeSdk

/**
 * Simulates a production Application.onCreate() that eagerly starts many SDKs.
 * Each initializer loads its own classes and runs parse / hash / sort work.
 */
object FakeSdkBootstrap {

    @Volatile
    var lastReport: SdkInitReport? = null
        private set

    fun initializeAll(context: Context): SdkInitReport {
        val started = SystemClock.elapsedRealtime()
        StartupClassIndex.loadAll()
        val payload = loadPayload(context)
        val modules = listOf(
            AnalyticsSdk().init(payload),
            CrashSdk().init(payload),
            ConfigSdk().init(payload),
            NetworkSdk().init(payload),
            CacheSdk().init(payload),
            FlagsSdk().init(payload),
            ImageSdk().init(payload),
            LoggingSdk().init(payload),
            AuthSdk().init(payload),
            PushSdk().init(payload),
            AdsSdk().init(payload),
            PaymentSdk().init(payload),
            LocationSdk().init(payload),
            ExperimentSdk().init(payload),
            StorageSdk().init(payload),
            MetricsSdk().init(payload),
            PrivacySdk().init(payload),
            SearchSdk().init(payload),
            DownloadSdk().init(payload),
            UploadSdk().init(payload),
            SyncSdk().init(payload),
            NotifySdk().init(payload),
            SessionSdk().init(payload),
            ProfileSdk().init(payload),
            FeedSdk().init(payload),
            ChatSdk().init(payload),
            MediaSdk().init(payload),
            ShareSdk().init(payload),
            ReviewSdk().init(payload),
            WalletSdk().init(payload),
            RiskSdk().init(payload),
            DeviceSdk().init(payload),
            TraceSdk().init(payload),
            AbtestSdk().init(payload),
            DeeplinkSdk().init(payload),
            UpdateSdk().init(payload),
            BadgeSdk().init(payload),
            ThemeSdk().init(payload),
        )
        var checksum = 0L
        modules.forEach { checksum = checksum xor it.checksum }
        val report = SdkInitReport(
            modules = modules,
            totalChecksum = checksum,
            elapsedMs = SystemClock.elapsedRealtime() - started,
        )
        lastReport = report
        return report
    }

    private fun loadPayload(context: Context): String {
        return try {
            context.assets.open("startup_payload.txt").bufferedReader().use { it.readText() }
        } catch (_: Exception) {
            PayloadEngine.buildPayload(StartupWorkConfig.PAYLOAD_ITEMS)
        }
    }
}
