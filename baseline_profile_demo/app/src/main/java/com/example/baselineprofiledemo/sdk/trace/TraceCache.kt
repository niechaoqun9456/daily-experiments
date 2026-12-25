package com.example.baselineprofiledemo.sdk.trace

class TraceCache {
    private val store = LinkedHashMap<Int, TraceRecord>()

    fun putAll(records: List<TraceRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<TraceRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
