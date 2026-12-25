package com.example.baselineprofiledemo.sdk.experiment

class ExperimentCache {
    private val store = LinkedHashMap<Int, ExperimentRecord>()

    fun putAll(records: List<ExperimentRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ExperimentRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
