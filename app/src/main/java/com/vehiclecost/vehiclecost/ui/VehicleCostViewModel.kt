package com.vehiclecost.vehiclecost.ui

import androidx.lifecycle.ViewModel
import com.vehiclecost.vehiclecost.data.LocalVehicleRepository
import com.vehiclecost.vehiclecost.data.VehicleModel
import com.vehiclecost.vehiclecost.data.VehicleRepository
import com.vehiclecost.vehiclecost.domain.CostCalculator
import com.vehiclecost.vehiclecost.domain.CostEstimate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class VehicleCostUiState(
    val brands: List<String> = emptyList(),
    val segments: List<String> = emptyList(),
    val models: List<VehicleModel> = emptyList(),
    val selectedBrand: String? = null,
    val selectedSegment: String? = null,
    val selectedModel: VehicleModel? = null,
    val estimate: CostEstimate? = null,
    val message: String? = null
)

/**
 * MVVM ViewModel: owns selection state for the original
 * Brand -> Segment -> Model flow and the Calculate action.
 */
class VehicleCostViewModel(
    private val repository: VehicleRepository = LocalVehicleRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        VehicleCostUiState(brands = repository.brands())
    )
    val uiState: StateFlow<VehicleCostUiState> = _uiState.asStateFlow()

    fun onBrandSelected(brand: String) {
        _uiState.update {
            it.copy(
                selectedBrand = brand,
                segments = repository.segmentsFor(brand),
                selectedSegment = null,
                models = emptyList(),
                selectedModel = null,
                estimate = null,
                message = null
            )
        }
    }

    fun onSegmentSelected(segment: String) {
        val brand = _uiState.value.selectedBrand ?: return
        _uiState.update {
            it.copy(
                selectedSegment = segment,
                models = repository.modelsFor(brand, segment),
                selectedModel = null,
                estimate = null,
                message = null
            )
        }
    }

    fun onModelSelected(model: VehicleModel) {
        _uiState.update {
            it.copy(selectedModel = model, estimate = null, message = null)
        }
    }

    /** Mirrors the original Calculate button validation order and messages. */
    fun onCalculateClicked() {
        val state = _uiState.value
        when {
            state.selectedBrand == null ->
                _uiState.update { it.copy(message = "Please choose a brand") }
            state.selectedSegment == null ->
                _uiState.update { it.copy(message = "Please choose a segment") }
            state.selectedModel == null ->
                _uiState.update { it.copy(message = "Please choose a model") }
            else -> _uiState.update {
                it.copy(
                    estimate = CostCalculator.estimate(state.selectedModel.exShowroomCostInr),
                    message = null
                )
            }
        }
    }
}
