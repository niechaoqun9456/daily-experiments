package com.example.baselineprofiledemo.sdk.badge

class BadgeIndex {
    fun build(records: List<BadgeRecord>): Map<String, List<BadgeRecord>> {
        val index = HashMap<String, MutableList<BadgeRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
