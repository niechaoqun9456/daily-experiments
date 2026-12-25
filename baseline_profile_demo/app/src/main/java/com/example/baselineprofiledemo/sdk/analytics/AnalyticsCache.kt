package com.example.baselineprofiledemo.sdk.analytics

class AnalyticsCache {
    private val store = LinkedHashMap<Int, AnalyticsRecord>()

    fun putAll(records: List<AnalyticsRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<AnalyticsRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
