package com.example.baselineprofiledemo.sdk.metrics

class MetricsCache {
    private val store = LinkedHashMap<Int, MetricsRecord>()

    fun putAll(records: List<MetricsRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<MetricsRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
