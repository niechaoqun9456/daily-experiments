package com.example.baselineprofiledemo.sdk.crash

class CrashCache {
    private val store = LinkedHashMap<Int, CrashRecord>()

    fun putAll(records: List<CrashRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<CrashRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
