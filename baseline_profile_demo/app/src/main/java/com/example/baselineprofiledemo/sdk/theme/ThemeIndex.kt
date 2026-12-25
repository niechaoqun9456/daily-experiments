package com.example.baselineprofiledemo.sdk.theme

class ThemeIndex {
    fun build(records: List<ThemeRecord>): Map<String, List<ThemeRecord>> {
        val index = HashMap<String, MutableList<ThemeRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
