package com.example.baselineprofiledemo.sdk.analytics

class AnalyticsRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<AnalyticsRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
