package com.example.baselineprofiledemo.sdk.wallet

class WalletRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<WalletRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
