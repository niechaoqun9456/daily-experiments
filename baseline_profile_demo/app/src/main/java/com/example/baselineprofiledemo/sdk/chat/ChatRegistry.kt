package com.example.baselineprofiledemo.sdk.chat

class ChatRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<ChatRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
