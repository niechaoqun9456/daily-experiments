package com.example.baselineprofiledemo.sdk.device

class DeviceRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<DeviceRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
