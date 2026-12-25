package com.example.baselineprofiledemo.sdk.payment

class PaymentRegistry {
    private val names = LinkedHashSet<String>()

    fun register(records: List<PaymentRecord>) {
        records.forEach { names.add(it.name) }
    }

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}
