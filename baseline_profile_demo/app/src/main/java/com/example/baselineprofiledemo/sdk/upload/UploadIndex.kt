package com.example.baselineprofiledemo.sdk.upload

class UploadIndex {
    fun build(records: List<UploadRecord>): Map<String, List<UploadRecord>> {
        val index = HashMap<String, MutableList<UploadRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
