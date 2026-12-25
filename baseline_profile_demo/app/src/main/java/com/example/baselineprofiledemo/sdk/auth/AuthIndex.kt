package com.example.baselineprofiledemo.sdk.auth

class AuthIndex {
    fun build(records: List<AuthRecord>): Map<String, List<AuthRecord>> {
        val index = HashMap<String, MutableList<AuthRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
