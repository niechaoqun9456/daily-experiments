package com.example.baselineprofiledemo.sdk.notify

class NotifyIndex {
    fun build(records: List<NotifyRecord>): Map<String, List<NotifyRecord>> {
        val index = HashMap<String, MutableList<NotifyRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
