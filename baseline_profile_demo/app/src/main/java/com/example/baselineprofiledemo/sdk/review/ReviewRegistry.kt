package com.example.baselineprofiledemo.sdk.review

class ReviewRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ReviewRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
