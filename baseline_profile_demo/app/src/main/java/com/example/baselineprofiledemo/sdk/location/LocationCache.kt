package com.example.baselineprofiledemo.sdk.location

class LocationCache {
    private val store = LinkedHashMap<Int, LocationRecord>()

    fun putAll(records: List<LocationRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<LocationRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
