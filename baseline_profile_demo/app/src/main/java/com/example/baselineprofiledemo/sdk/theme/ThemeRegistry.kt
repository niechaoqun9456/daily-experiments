package com.example.baselineprofiledemo.sdk.theme

class ThemeRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ThemeRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
