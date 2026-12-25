package com.example.baselineprofiledemo.sdk.auth

class AuthCache {
    private val store = LinkedHashMap<Int, AuthRecord>()

    fun putAll(records: List<AuthRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<AuthRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
