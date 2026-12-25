package com.example.baselineprofiledemo.sdk.download

class DownloadCache {
    private val store = LinkedHashMap<Int, DownloadRecord>()

    fun putAll(records: List<DownloadRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<DownloadRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
