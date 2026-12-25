package com.example.baselineprofiledemo.sdk.abtest

class AbtestIndex {
    fun build(records: List<AbtestRecord>): Map<String, List<AbtestRecord>> {
        val index = HashMap<String, MutableList<AbtestRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
