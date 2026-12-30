package com.vehiclecost.vehiclecost.data

/** A vehicle model with its sample ex-showroom cost in Indian rupees. */
data class VehicleModel(
    val id: Long,
    val brand: String,
    val segment: String,
    val modelName: String,
    val exShowroomCostInr: Long,
    val details: Map<String, List<String>>
)

interface VehicleRepository {
    fun brands(): List<String>
    fun segmentsFor(brand: String): List<String>
    fun modelsFor(brand: String, segment: String): List<VehicleModel>
}

/**
 * Local sample data.
 *
 * The original app loaded brands, segments, models and costs from a remote
 * API (Retrofit + AndroidNetworking). That backend is no longer available,
 * so this repository serves clearly-labelled sample data locally instead.
 * Swap this implementation for a network-backed one to restore live data.
 */
class LocalVehicleRepository : VehicleRepository {

    private val vehicles = listOf(
        VehicleModel(
            1, "Maruti Suzuki", "Hatchback", "Swift (sample)", 650_000,
            mapOf(
                "Overview" to listOf("Segment: Hatchback", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹6,50,000 (sample)")
            )
        ),
        VehicleModel(
            2, "Maruti Suzuki", "SUV", "Brezza (sample)", 850_000,
            mapOf(
                "Overview" to listOf("Segment: SUV", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹8,50,000 (sample)")
            )
        ),
        VehicleModel(
            3, "Hyundai", "Hatchback", "i20 (sample)", 700_000,
            mapOf(
                "Overview" to listOf("Segment: Hatchback", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹7,00,000 (sample)")
            )
        ),
        VehicleModel(
            4, "Hyundai", "SUV", "Creta (sample)", 1_100_000,
            mapOf(
                "Overview" to listOf("Segment: SUV", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹11,00,000 (sample)")
            )
        ),
        VehicleModel(
            5, "Tata", "SUV", "Nexon (sample)", 800_000,
            mapOf(
                "Overview" to listOf("Segment: SUV", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹8,00,000 (sample)")
            )
        ),
        VehicleModel(
            6, "Tata", "Sedan", "Tigor (sample)", 600_000,
            mapOf(
                "Overview" to listOf("Segment: Sedan", "Fuel: Petrol (sample)"),
                "Cost" to listOf("Ex-showroom: ₹6,00,000 (sample)")
            )
        ),
        VehicleModel(
            7, "Mahindra", "SUV", "Scorpio-N (sample)", 1_350_000,
            mapOf(
                "Overview" to listOf("Segment: SUV", "Fuel: Diesel (sample)"),
                "Cost" to listOf("Ex-showroom: ₹13,50,000 (sample)")
            )
        )
    )

    override fun brands(): List<String> = vehicles.map { it.brand }.distinct()

    override fun segmentsFor(brand: String): List<String> =
        vehicles.filter { it.brand == brand }.map { it.segment }.distinct()

    override fun modelsFor(brand: String, segment: String): List<VehicleModel> =
        vehicles.filter { it.brand == brand && it.segment == segment }
}
