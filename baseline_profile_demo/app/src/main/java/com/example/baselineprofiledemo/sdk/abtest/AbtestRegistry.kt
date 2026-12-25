package com.example.baselineprofiledemo.sdk.abtest

class AbtestRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<AbtestRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
