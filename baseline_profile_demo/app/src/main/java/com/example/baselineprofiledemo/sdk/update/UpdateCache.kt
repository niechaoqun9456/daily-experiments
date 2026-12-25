package com.example.baselineprofiledemo.sdk.update

class UpdateCache {
    private val store = LinkedHashMap<Int, UpdateRecord>()

    fun putAll(records: List<UpdateRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<UpdateRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
