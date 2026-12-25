package com.example.baselineprofiledemo.sdk.trace

class TraceIndex {
    fun build(records: List<TraceRecord>): Map<String, List<TraceRecord>> {
        val index = HashMap<String, MutableList<TraceRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
