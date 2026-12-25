package com.example.baselineprofiledemo.sdk.upload

class UploadCache {
    private val store = LinkedHashMap<Int, UploadRecord>()

    fun putAll(records: List<UploadRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<UploadRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
