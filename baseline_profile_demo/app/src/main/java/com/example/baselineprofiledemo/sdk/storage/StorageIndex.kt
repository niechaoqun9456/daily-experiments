package com.example.baselineprofiledemo.sdk.storage

class StorageIndex {
    fun build(records: List<StorageRecord>): Map<String, List<StorageRecord>> {
        val index = HashMap<String, MutableList<StorageRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
