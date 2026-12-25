package com.example.baselineprofiledemo.sdk.badge

class BadgeRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<BadgeRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
