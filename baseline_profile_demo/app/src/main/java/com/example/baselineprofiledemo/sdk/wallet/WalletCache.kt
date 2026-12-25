package com.example.baselineprofiledemo.sdk.wallet

class WalletCache {
    private val store = LinkedHashMap<Int, WalletRecord>()

    fun putAll(records: List<WalletRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<WalletRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
