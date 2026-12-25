package com.example.baselineprofiledemo.sdk.sync

class SyncIndex {
    fun build(records: List<SyncRecord>): Map<String, List<SyncRecord>> {
        val index = HashMap<String, MutableList<SyncRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
