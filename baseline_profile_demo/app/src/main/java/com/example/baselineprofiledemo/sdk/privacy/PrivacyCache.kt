package com.example.baselineprofiledemo.sdk.privacy

class PrivacyCache {
    private val store = LinkedHashMap<Int, PrivacyRecord>()

    fun putAll(records: List<PrivacyRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<PrivacyRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
