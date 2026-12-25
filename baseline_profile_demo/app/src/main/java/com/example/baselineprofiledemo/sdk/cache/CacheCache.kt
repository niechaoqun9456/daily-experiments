package com.example.baselineprofiledemo.sdk.cache

class CacheCache {
    private val store = LinkedHashMap<Int, CacheRecord>()

    fun putAll(records: List<CacheRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<CacheRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
