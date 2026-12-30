package com.vehiclecost.vehiclecost

import com.vehiclecost.vehiclecost.ui.VehicleCostViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class VehicleCostViewModelTest {

    @Test
    fun `calculate without selections asks for brand first`() {
        val viewModel = VehicleCostViewModel()
        viewModel.onCalculateClicked()
        assertEquals("Please choose a brand", viewModel.uiState.value.message)
        assertNull(viewModel.uiState.value.estimate)
    }

    @Test
    fun `full selection flow produces estimate`() {
        val viewModel = VehicleCostViewModel()
        val brand = viewModel.uiState.value.brands.first()
        viewModel.onBrandSelected(brand)
        val segment = viewModel.uiState.value.segments.first()
        viewModel.onSegmentSelected(segment)
        val model = viewModel.uiState.value.models.first()
        viewModel.onModelSelected(model)
        viewModel.onCalculateClicked()
        assertNotNull(viewModel.uiState.value.estimate)
        assertEquals(model.exShowroomCostInr, viewModel.uiState.value.estimate!!.exShowroomInr)
    }

    @Test
    fun `changing brand clears downstream selections`() {
        val viewModel = VehicleCostViewModel()
        viewModel.onBrandSelected(viewModel.uiState.value.brands.first())
        viewModel.onSegmentSelected(viewModel.uiState.value.segments.first())
        viewModel.onBrandSelected(viewModel.uiState.value.brands.last())
        assertNull(viewModel.uiState.value.selectedSegment)
        assertNull(viewModel.uiState.value.selectedModel)
    }
}
