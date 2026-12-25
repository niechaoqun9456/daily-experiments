package com.example.baselineprofiledemo.sdk.badge

class BadgeCache {
    private val store = LinkedHashMap<Int, BadgeRecord>()

    fun putAll(records: List<BadgeRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<BadgeRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
