package com.example.baselineprofiledemo.sdk.search

class SearchCache {
    private val store = LinkedHashMap<Int, SearchRecord>()

    fun putAll(records: List<SearchRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<SearchRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
