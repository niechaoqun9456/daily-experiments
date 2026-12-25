package com.example.baselineprofiledemo.sdk.sync

class SyncCache {
    private val store = LinkedHashMap<Int, SyncRecord>()

    fun putAll(records: List<SyncRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<SyncRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
