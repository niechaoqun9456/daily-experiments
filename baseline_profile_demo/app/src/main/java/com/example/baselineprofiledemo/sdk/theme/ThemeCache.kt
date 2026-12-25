package com.example.baselineprofiledemo.sdk.theme

class ThemeCache {
    private val store = LinkedHashMap<Int, ThemeRecord>()

    fun putAll(records: List<ThemeRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ThemeRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
