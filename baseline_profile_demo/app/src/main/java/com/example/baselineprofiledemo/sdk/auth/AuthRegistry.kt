package com.example.baselineprofiledemo.sdk.auth

class AuthRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<AuthRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
