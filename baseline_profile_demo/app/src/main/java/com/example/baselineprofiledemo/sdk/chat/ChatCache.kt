package com.example.baselineprofiledemo.sdk.chat

class ChatCache {
    private val store = LinkedHashMap<Int, ChatRecord>()

    fun putAll(records: List<ChatRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ChatRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
