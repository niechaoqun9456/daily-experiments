package com.example.baselineprofiledemo.sdk.session

class SessionCache {
    private val store = LinkedHashMap<Int, SessionRecord>()

    fun putAll(records: List<SessionRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<SessionRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
