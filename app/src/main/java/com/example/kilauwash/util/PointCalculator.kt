package com.kilauwash.membership.util

object PointCalculator {
    const val RUPIAH_PER_POINT = 1_000L

    fun calculate(amount: Long): Int = (amount / RUPIAH_PER_POINT).toInt()
}
