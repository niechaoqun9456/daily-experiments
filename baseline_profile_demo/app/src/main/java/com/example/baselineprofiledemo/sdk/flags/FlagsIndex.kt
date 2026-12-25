package com.example.baselineprofiledemo.sdk.flags

class FlagsIndex {
    fun build(records: List<FlagsRecord>): Map<String, List<FlagsRecord>> {
        val index = HashMap<String, MutableList<FlagsRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
