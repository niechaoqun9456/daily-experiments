package com.example.baselineprofiledemo.sdk.privacy

class PrivacyIndex {
    fun build(records: List<PrivacyRecord>): Map<String, List<PrivacyRecord>> {
        val index = HashMap<String, MutableList<PrivacyRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
