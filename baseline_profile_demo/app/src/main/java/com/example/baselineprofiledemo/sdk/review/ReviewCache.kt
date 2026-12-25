package com.example.baselineprofiledemo.sdk.review

class ReviewCache {
    private val store = LinkedHashMap<Int, ReviewRecord>()

    fun putAll(records: List<ReviewRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ReviewRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
