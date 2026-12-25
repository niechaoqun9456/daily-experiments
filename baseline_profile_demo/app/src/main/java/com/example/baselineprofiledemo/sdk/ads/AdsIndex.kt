package com.example.baselineprofiledemo.sdk.ads

class AdsIndex {
    fun build(records: List<AdsRecord>): Map<String, List<AdsRecord>> {
        val index = HashMap<String, MutableList<AdsRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
