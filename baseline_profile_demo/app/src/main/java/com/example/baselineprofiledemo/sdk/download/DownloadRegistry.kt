package com.example.baselineprofiledemo.sdk.download

class DownloadRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<DownloadRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
