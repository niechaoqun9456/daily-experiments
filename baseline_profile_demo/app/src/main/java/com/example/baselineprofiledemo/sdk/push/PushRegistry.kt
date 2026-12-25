package com.example.baselineprofiledemo.sdk.push

class PushRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<PushRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
