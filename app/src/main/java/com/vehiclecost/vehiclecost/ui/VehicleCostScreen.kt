package com.vehiclecost.vehiclecost.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vehiclecost.vehiclecost.ui.theme.VehicleCostTheme
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehicleCostScreen(viewModel: VehicleCostViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Vehicle Cost Estimator") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Select a brand, segment and model to estimate the vehicle cost. " +
                    "Prices shown are local sample data.",
                style = MaterialTheme.typography.bodyMedium
            )

            SelectionDropdown(
                label = "Select the Brand",
                options = state.brands,
                selected = state.selectedBrand,
                enabled = true,
                onSelected = viewModel::onBrandSelected
            )
            SelectionDropdown(
                label = "Select the Segment",
                options = state.segments,
                selected = state.selectedSegment,
                enabled = state.selectedBrand != null,
                onSelected = viewModel::onSegmentSelected
            )
            SelectionDropdown(
                label = "Select the Model",
                options = state.models.map { it.modelName },
                selected = state.selectedModel?.modelName,
                enabled = state.selectedSegment != null,
                onSelected = { name ->
                    state.models.firstOrNull { it.modelName == name }
                        ?.let(viewModel::onModelSelected)
                }
            )

            Button(
                onClick = viewModel::onCalculateClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Cost")
            }

            state.message?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            val model = state.selectedModel
            val estimate = state.estimate
            if (model != null && estimate != null) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "${model.brand} ${model.modelName}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("Vehicle cost: ${formatInr(estimate.exShowroomInr)} /-")
                        Text("Registration (sample 10%): ${formatInr(estimate.registrationInr)}")
                        Text("Insurance (sample 4%): ${formatInr(estimate.insuranceInr)}")
                        Text(
                            "Estimated on-road total: ${formatInr(estimate.totalInr)}",
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }

                // Detail groups, replacing the original ExpandableListView.
                model.details.forEach { (group, children) ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(group, style = MaterialTheme.typography.titleSmall)
                            children.forEach { Text(it) }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectionDropdown(
    label: String,
    options: List<String>,
    selected: String?,
    enabled: Boolean,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = it }
    ) {
        OutlinedTextField(
            value = selected ?: "",
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

private fun formatInr(amount: Long): String =
    NumberFormat.getCurrencyInstance(Locale.Builder().setLanguage("en").setRegion("IN").build())
        .apply { maximumFractionDigits = 0 }
        .format(amount)

@Preview(showBackground = true)
@Composable
private fun VehicleCostScreenPreview() {
    VehicleCostTheme {
        VehicleCostScreen()
    }
}
