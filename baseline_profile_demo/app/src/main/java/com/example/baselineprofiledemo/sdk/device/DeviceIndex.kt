package com.example.baselineprofiledemo.sdk.device

class DeviceIndex {
    fun build(records: List<DeviceRecord>): Map<String, List<DeviceRecord>> {
        val index = HashMap<String, MutableList<DeviceRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
