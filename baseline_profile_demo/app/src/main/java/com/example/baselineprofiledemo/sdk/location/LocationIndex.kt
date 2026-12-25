package com.example.baselineprofiledemo.sdk.location

class LocationIndex {
    fun build(records: List<LocationRecord>): Map<String, List<LocationRecord>> {
        val index = HashMap<String, MutableList<LocationRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
