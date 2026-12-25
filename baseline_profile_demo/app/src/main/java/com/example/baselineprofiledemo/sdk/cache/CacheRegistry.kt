package com.example.baselineprofiledemo.sdk.cache

class CacheRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<CacheRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
