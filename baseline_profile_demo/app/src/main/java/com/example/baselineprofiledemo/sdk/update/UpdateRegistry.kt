package com.example.baselineprofiledemo.sdk.update

class UpdateRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<UpdateRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
