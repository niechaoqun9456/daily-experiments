package com.example.baselineprofiledemo.sdk.crash

class CrashIndex {
    fun build(records: List<CrashRecord>): Map<String, List<CrashRecord>> {
        val index = HashMap<String, MutableList<CrashRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
