package com.example.baselineprofiledemo.sdk.share

class ShareCache {
    private val store = LinkedHashMap<Int, ShareRecord>()

    fun putAll(records: List<ShareRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ShareRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
