package com.example.baselineprofiledemo.sdk.media

class MediaRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<MediaRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
