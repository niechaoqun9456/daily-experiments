package com.example.baselineprofiledemo.sdk.ads

class AdsCache {
    private val store = LinkedHashMap<Int, AdsRecord>()

    fun putAll(records: List<AdsRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<AdsRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
