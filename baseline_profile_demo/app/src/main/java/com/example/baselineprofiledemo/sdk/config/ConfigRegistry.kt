package com.example.baselineprofiledemo.sdk.config

class ConfigRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ConfigRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
