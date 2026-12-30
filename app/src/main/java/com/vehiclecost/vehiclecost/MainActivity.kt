package com.vehiclecost.vehiclecost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vehiclecost.vehiclecost.ui.VehicleCostScreen
import com.vehiclecost.vehiclecost.ui.theme.VehicleCostTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VehicleCostTheme {
                VehicleCostScreen()
            }
        }
    }
}
