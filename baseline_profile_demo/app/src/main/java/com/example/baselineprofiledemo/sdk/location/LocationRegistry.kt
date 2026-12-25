package com.example.baselineprofiledemo.sdk.location

class LocationRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<LocationRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
