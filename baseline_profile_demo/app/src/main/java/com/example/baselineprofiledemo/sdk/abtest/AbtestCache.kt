package com.example.baselineprofiledemo.sdk.abtest

class AbtestCache {
    private val store = LinkedHashMap<Int, AbtestRecord>()

    fun putAll(records: List<AbtestRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<AbtestRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
