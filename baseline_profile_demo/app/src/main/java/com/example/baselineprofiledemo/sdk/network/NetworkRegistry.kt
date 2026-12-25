package com.example.baselineprofiledemo.sdk.network

class NetworkRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<NetworkRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
