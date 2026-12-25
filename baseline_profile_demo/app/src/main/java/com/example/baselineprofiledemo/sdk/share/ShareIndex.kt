package com.example.baselineprofiledemo.sdk.share

class ShareIndex {
    fun build(records: List<ShareRecord>): Map<String, List<ShareRecord>> {
        val index = HashMap<String, MutableList<ShareRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
