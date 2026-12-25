package com.example.baselineprofiledemo.sdk

data class SdkInitReport(
    val modules: List<ModuleResult>,
    val totalChecksum: Long,
    val elapsedMs: Long,
) {
    val moduleCount: Int get() = modules.size
}
