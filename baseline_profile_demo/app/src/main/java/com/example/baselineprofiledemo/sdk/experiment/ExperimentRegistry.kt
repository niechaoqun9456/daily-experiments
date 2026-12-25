package com.example.baselineprofiledemo.sdk.experiment

class ExperimentRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ExperimentRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
