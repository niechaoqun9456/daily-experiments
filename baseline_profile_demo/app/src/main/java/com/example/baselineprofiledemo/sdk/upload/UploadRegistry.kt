package com.example.baselineprofiledemo.sdk.upload

class UploadRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<UploadRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
