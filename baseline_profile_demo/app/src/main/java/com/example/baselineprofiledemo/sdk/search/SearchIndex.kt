package com.example.baselineprofiledemo.sdk.search

class SearchIndex {
    fun build(records: List<SearchRecord>): Map<String, List<SearchRecord>> {
        val index = HashMap<String, MutableList<SearchRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
