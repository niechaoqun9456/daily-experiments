package com.example.baselineprofiledemo.sdk.logging

class LoggingCache {
    private val store = LinkedHashMap<Int, LoggingRecord>()

    fun putAll(records: List<LoggingRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<LoggingRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
