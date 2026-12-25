package com.example.baselineprofiledemo.sdk.feed

class FeedCache {
    private val store = LinkedHashMap<Int, FeedRecord>()

    fun putAll(records: List<FeedRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<FeedRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
