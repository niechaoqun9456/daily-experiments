package com.example.baselineprofiledemo.sdk.profile

class ProfileRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ProfileRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
