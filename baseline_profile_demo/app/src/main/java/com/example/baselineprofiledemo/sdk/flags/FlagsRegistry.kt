package com.example.baselineprofiledemo.sdk.flags

class FlagsRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<FlagsRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
