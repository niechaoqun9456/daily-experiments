package com.example.baselineprofiledemo.sdk.image

class ImageIndex {
    fun build(records: List<ImageRecord>): Map<String, List<ImageRecord>> {
        val index = HashMap<String, MutableList<ImageRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
