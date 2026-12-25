package com.example.baselineprofiledemo.sdk.device

class DeviceCache {
    private val store = LinkedHashMap<Int, DeviceRecord>()

    fun putAll(records: List<DeviceRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<DeviceRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
