package com.example.baselineprofiledemo.sdk.logging

class LoggingRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<LoggingRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
