package com.example.baselineprofiledemo.sdk.analytics

class AnalyticsIndex {
    fun build(records: List<AnalyticsRecord>): Map<String, List<AnalyticsRecord>> {
        val index = HashMap<String, MutableList<AnalyticsRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
