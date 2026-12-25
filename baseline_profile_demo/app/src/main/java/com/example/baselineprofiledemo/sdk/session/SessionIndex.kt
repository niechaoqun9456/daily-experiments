package com.example.baselineprofiledemo.sdk.session

class SessionIndex {
    fun build(records: List<SessionRecord>): Map<String, List<SessionRecord>> {
        val index = HashMap<String, MutableList<SessionRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
