package com.example.baselineprofiledemo.sdk.deeplink

class DeeplinkCache {
    private val store = LinkedHashMap<Int, DeeplinkRecord>()

    fun putAll(records: List<DeeplinkRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<DeeplinkRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
