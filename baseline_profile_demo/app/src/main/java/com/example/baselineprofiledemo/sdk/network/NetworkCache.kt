package com.example.baselineprofiledemo.sdk.network

class NetworkCache {
    private val store = LinkedHashMap<Int, NetworkRecord>()

    fun putAll(records: List<NetworkRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<NetworkRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
