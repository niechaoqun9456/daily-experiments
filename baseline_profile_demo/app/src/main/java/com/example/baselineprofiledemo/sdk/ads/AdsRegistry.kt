package com.example.baselineprofiledemo.sdk.ads

class AdsRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<AdsRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
