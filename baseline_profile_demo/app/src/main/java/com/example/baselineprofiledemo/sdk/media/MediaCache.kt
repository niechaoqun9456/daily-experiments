package com.example.baselineprofiledemo.sdk.media

class MediaCache {
    private val store = LinkedHashMap<Int, MediaRecord>()

    fun putAll(records: List<MediaRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<MediaRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
