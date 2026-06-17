package com.kilauwash.membership.data.model

import com.kilauwash.membership.util.PointCalculator

enum class VehicleType(val label: String) {
    MOTOR("Motor"),
    MOBIL("Mobil")
}

enum class WashType(val label: String) {
    BASIC("Cuci Biasa"),
    DETAILING("Cuci + Detailing")
}

data class WashService(
    val vehicle: VehicleType,
    val washType: WashType,
    val name: String,
    val price: Long
) {
    val points: Int get() = PointCalculator.calculate(price)
}

object WashCatalog {

    fun resolve(vehicle: VehicleType, washType: WashType): WashService {
        val price = when (vehicle) {
            VehicleType.MOTOR -> if (washType == WashType.BASIC) 18_000L else 25_000L
            VehicleType.MOBIL -> if (washType == WashType.BASIC) 35_000L else 50_000L
        }
        return WashService(vehicle, washType, buildName(vehicle, washType), price)
    }

    private fun buildName(vehicle: VehicleType, washType: WashType): String {
        val v = vehicle.label
        return if (washType == WashType.BASIC) "Cuci $v" else "Detailing $v"
    }
}
