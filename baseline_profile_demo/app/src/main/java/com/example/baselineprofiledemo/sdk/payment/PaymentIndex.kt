package com.example.baselineprofiledemo.sdk.payment

class PaymentIndex {
    fun build(records: List<PaymentRecord>): Map<String, List<PaymentRecord>> {
        val index = HashMap<String, MutableList<PaymentRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
