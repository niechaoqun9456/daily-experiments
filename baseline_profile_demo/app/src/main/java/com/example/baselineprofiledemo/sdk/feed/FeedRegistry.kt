package com.example.baselineprofiledemo.sdk.feed

class FeedRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<FeedRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
