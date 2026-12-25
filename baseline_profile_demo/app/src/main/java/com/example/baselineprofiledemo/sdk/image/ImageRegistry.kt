package com.example.baselineprofiledemo.sdk.image

class ImageRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ImageRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
