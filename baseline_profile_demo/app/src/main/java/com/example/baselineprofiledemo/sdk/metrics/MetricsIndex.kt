package com.example.baselineprofiledemo.sdk.metrics

class MetricsIndex {
    fun build(records: List<MetricsRecord>): Map<String, List<MetricsRecord>> {
        val index = HashMap<String, MutableList<MetricsRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
