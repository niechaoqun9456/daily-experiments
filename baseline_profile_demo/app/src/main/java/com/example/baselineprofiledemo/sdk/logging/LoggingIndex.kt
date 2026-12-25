package com.example.baselineprofiledemo.sdk.logging

class LoggingIndex {
    fun build(records: List<LoggingRecord>): Map<String, List<LoggingRecord>> {
        val index = HashMap<String, MutableList<LoggingRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
