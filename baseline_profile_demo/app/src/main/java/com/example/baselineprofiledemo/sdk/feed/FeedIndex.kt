package com.example.baselineprofiledemo.sdk.feed

class FeedIndex {
    fun build(records: List<FeedRecord>): Map<String, List<FeedRecord>> {
        val index = HashMap<String, MutableList<FeedRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
