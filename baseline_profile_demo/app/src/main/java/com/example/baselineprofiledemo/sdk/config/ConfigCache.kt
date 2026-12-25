package com.example.baselineprofiledemo.sdk.config

class ConfigCache {
    private val store = LinkedHashMap<Int, ConfigRecord>()

    fun putAll(records: List<ConfigRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ConfigRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
