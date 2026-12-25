package com.example.baselineprofiledemo.sdk.cache

class CacheIndex {
    fun build(records: List<CacheRecord>): Map<String, List<CacheRecord>> {
        val index = HashMap<String, MutableList<CacheRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
