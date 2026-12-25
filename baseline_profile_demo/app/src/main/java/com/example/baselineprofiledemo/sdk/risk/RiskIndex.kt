package com.example.baselineprofiledemo.sdk.risk

class RiskIndex {
    fun build(records: List<RiskRecord>): Map<String, List<RiskRecord>> {
        val index = HashMap<String, MutableList<RiskRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
