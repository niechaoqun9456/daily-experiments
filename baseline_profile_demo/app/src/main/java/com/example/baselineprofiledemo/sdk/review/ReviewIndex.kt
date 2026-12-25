package com.example.baselineprofiledemo.sdk.review

class ReviewIndex {
    fun build(records: List<ReviewRecord>): Map<String, List<ReviewRecord>> {
        val index = HashMap<String, MutableList<ReviewRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
