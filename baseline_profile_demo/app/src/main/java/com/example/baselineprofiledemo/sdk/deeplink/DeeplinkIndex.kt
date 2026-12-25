package com.example.baselineprofiledemo.sdk.deeplink

class DeeplinkIndex {
    fun build(records: List<DeeplinkRecord>): Map<String, List<DeeplinkRecord>> {
        val index = HashMap<String, MutableList<DeeplinkRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
