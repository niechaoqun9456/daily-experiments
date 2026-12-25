package com.example.baselineprofiledemo.sdk.session

class SessionRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<SessionRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
