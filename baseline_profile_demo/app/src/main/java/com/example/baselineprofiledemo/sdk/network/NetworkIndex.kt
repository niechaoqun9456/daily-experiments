package com.example.baselineprofiledemo.sdk.network

class NetworkIndex {
    fun build(records: List<NetworkRecord>): Map<String, List<NetworkRecord>> {
        val index = HashMap<String, MutableList<NetworkRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
