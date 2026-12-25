package com.example.baselineprofiledemo.sdk.deeplink

class DeeplinkRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<DeeplinkRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
