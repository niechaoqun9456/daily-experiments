package com.example.baselineprofiledemo.sdk.storage

class StorageRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<StorageRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
