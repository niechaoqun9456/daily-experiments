package com.example.baselineprofiledemo.sdk.privacy

class PrivacyRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<PrivacyRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
