package com.example.baselineprofiledemo.sdk.download

class DownloadIndex {
    fun build(records: List<DownloadRecord>): Map<String, List<DownloadRecord>> {
        val index = HashMap<String, MutableList<DownloadRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
