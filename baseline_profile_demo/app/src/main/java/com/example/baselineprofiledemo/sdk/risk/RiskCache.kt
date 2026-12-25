package com.example.baselineprofiledemo.sdk.risk

class RiskCache {
    private val store = LinkedHashMap<Int, RiskRecord>()

    fun putAll(records: List<RiskRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<RiskRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
