package com.example.baselineprofiledemo.sdk.wallet

class WalletIndex {
    fun build(records: List<WalletRecord>): Map<String, List<WalletRecord>> {
        val index = HashMap<String, MutableList<WalletRecord>>()
        records.forEach { record ->
            record.tags.forEach { tag ->
                index.getOrPut(tag) { mutableListOf() }.add(record)
            }
        }
        return index.mapValues { (_, value) -> value.sortedBy { it.id } }
    }
}
