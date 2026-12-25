package com.example.baselineprofiledemo.sdk.crash

class CrashRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<CrashRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
