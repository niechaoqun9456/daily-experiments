package com.example.baselineprofiledemo.sdk.payment

class PaymentCache {
    private val store = LinkedHashMap<Int, PaymentRecord>()

    fun putAll(records: List<PaymentRecord>) {
        records.forEach { record -> store[record.id] = record }
    }

    fun snapshotSorted(): List<PaymentRecord> {
        return store.values.sortedWith(compareBy({ it.score }, { it.name }, { it.id }))
    }

    fun size(): Int = store.size
}
