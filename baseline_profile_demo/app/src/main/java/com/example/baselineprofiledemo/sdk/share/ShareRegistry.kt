package com.example.baselineprofiledemo.sdk.share

class ShareRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ShareRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
