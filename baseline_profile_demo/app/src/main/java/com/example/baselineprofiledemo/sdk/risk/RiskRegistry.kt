package com.example.baselineprofiledemo.sdk.risk

class RiskRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<RiskRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
