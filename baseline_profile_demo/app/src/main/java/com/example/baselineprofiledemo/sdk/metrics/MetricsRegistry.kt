package com.example.baselineprofiledemo.sdk.metrics

class MetricsRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<MetricsRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
