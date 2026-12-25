package com.example.baselineprofiledemo.sdk.update

class UpdateIndex {
    fun build(records: List<UpdateRecord>): Map<String, List<UpdateRecord>> {
        val index = HashMap<String, MutableList<UpdateRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
