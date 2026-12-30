package com.vehiclecost.vehiclecost

import com.vehiclecost.vehiclecost.domain.CostCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CostCalculatorTest {

    @Test
    fun `default percentages produce expected breakdown`() {
        val estimate = CostCalculator.estimate(650_000)
        assertEquals(650_000L, estimate.exShowroomInr)
        assertEquals(65_000L, estimate.registrationInr)
        assertEquals(26_000L, estimate.insuranceInr)
        assertEquals(741_000L, estimate.totalInr)
    }

    @Test
    fun `zero cost estimates zero total`() {
        assertEquals(0L, CostCalculator.estimate(0).totalInr)
    }

    @Test
    fun `custom percentages are applied and rounded`() {
        val estimate = CostCalculator.estimate(
            exShowroomInr = 999,
            registrationPercent = 7.5,
            insurancePercent = 2.5
        )
        assertEquals(75L, estimate.registrationInr)
        assertEquals(25L, estimate.insuranceInr)
        assertEquals(1_099L, estimate.totalInr)
    }

    @Test
    fun `negative cost is rejected`() {
        assertThrows(IllegalArgumentException::class.java) {
            CostCalculator.estimate(-1)
        }
    }
}
