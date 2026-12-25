package com.example.baselineprofiledemo.sdk.trace

class TraceRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<TraceRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
