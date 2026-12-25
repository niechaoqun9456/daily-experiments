package com.example.baselineprofiledemo.sdk.chat

class ChatIndex {
    fun build(records: List<ChatRecord>): Map<String, List<ChatRecord>> {
        val index = HashMap<String, MutableList<ChatRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
