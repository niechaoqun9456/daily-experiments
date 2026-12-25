package com.example.baselineprofiledemo.sdk.push

class PushCache {
    private val store = LinkedHashMap<Int, PushRecord>()

    fun putAll(records: List<PushRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<PushRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
