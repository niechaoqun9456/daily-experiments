package com.example.baselineprofiledemo.sdk.experiment

class ExperimentIndex {
    fun build(records: List<ExperimentRecord>): Map<String, List<ExperimentRecord>> {
        val index = HashMap<String, MutableList<ExperimentRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
