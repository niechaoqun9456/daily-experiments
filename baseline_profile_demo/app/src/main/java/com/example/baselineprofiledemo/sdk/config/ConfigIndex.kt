package com.example.baselineprofiledemo.sdk.config

class ConfigIndex {
    fun build(records: List<ConfigRecord>): Map<String, List<ConfigRecord>> {
        val index = HashMap<String, MutableList<ConfigRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
