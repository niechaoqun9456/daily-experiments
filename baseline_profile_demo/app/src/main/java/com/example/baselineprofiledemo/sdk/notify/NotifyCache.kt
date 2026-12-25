package com.example.baselineprofiledemo.sdk.notify

class NotifyCache {
    private val store = LinkedHashMap<Int, NotifyRecord>()

    fun putAll(records: List<NotifyRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<NotifyRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
