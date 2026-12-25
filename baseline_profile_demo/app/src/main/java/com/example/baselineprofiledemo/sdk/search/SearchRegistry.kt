package com.example.baselineprofiledemo.sdk.search

class SearchRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<SearchRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
