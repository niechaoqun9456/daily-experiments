package com.example.baselineprofiledemo.sdk.notify

class NotifyRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<NotifyRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
