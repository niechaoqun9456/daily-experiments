package com.example.baselineprofiledemo.sdk.flags

class FlagsCache {
    private val store = LinkedHashMap<Int, FlagsRecord>()

    fun putAll(records: List<FlagsRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<FlagsRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
