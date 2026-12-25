package com.example.baselineprofiledemo.sdk.sync

class SyncRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<SyncRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
