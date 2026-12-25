package com.example.baselineprofiledemo.sdk.image

class ImageCache {
    private val store = LinkedHashMap<Int, ImageRecord>()

    fun putAll(records: List<ImageRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ImageRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
