package com.example.baselineprofiledemo.sdk.push

class PushIndex {
    fun build(records: List<PushRecord>): Map<String, List<PushRecord>> {
        val index = HashMap<String, MutableList<PushRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
