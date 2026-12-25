package com.example.baselineprofiledemo.sdk.profile

class ProfileIndex {
    fun build(records: List<ProfileRecord>): Map<String, List<ProfileRecord>> {
        val index = HashMap<String, MutableList<ProfileRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
