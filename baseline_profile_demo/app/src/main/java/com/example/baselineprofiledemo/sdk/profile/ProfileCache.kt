package com.example.baselineprofiledemo.sdk.profile

class ProfileCache {
    private val store = LinkedHashMap<Int, ProfileRecord>()

    fun putAll(records: List<ProfileRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<ProfileRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
