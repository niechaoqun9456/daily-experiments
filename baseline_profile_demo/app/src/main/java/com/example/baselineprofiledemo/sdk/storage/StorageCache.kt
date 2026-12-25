package com.example.baselineprofiledemo.sdk.storage

class StorageCache {
    private val store = LinkedHashMap<Int, StorageRecord>()

    fun putAll(records: List<StorageRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<StorageRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
