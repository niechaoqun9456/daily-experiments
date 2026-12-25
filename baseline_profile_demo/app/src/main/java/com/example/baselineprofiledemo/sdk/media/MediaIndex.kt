package com.example.baselineprofiledemo.sdk.media

class MediaIndex {
    fun build(records: List<MediaRecord>): Map<String, List<MediaRecord>> {
        val index = HashMap<String, MutableList<MediaRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
