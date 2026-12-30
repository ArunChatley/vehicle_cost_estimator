package com.vehiclecost.vehiclecost.domain

import kotlin.math.roundToLong

/** Breakdown of an estimated on-road price, all values in Indian rupees. */
data class CostEstimate(
    val exShowroomInr: Long,
    val registrationInr: Long,
    val insuranceInr: Long,
    val totalInr: Long
)

/**
 * Pure calculation logic, kept free of Android dependencies so it can be
 * unit-tested on the JVM.
 *
 * The original app only displayed the cost returned by its API. This
 * estimator adds a transparent, sample on-road breakdown on top of the
 * ex-showroom cost: registration and insurance as configurable percentages.
 * These percentages are illustrative, not official RTO/insurer rates.
 */
object CostCalculator {

    const val DEFAULT_REGISTRATION_PERCENT = 10.0
    const val DEFAULT_INSURANCE_PERCENT = 4.0

    fun estimate(
        exShowroomInr: Long,
        registrationPercent: Double = DEFAULT_REGISTRATION_PERCENT,
        insurancePercent: Double = DEFAULT_INSURANCE_PERCENT
    ): CostEstimate {
        require(exShowroomInr >= 0) { "Ex-showroom cost cannot be negative" }
        require(registrationPercent >= 0) { "Registration percent cannot be negative" }
        require(insurancePercent >= 0) { "Insurance percent cannot be negative" }

        val registration = (exShowroomInr * registrationPercent / 100.0).roundToLong()
        val insurance = (exShowroomInr * insurancePercent / 100.0).roundToLong()
        return CostEstimate(
            exShowroomInr = exShowroomInr,
            registrationInr = registration,
            insuranceInr = insurance,
            totalInr = exShowroomInr + registration + insurance
        )
    }
}
