package com.achini.electricitycost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import com.achini.electricitycost.ui.theme.ElectricityCostTheme
import kotlin.math.ceil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ElectricityCostTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ElectricityCostScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ElectricityCostScreen(modifier: Modifier = Modifier) {

    // 🔹 STATE VARIABLES
    var consumption by remember { mutableStateOf("1000") }
    var price by remember { mutableStateOf(0.25f) }
    var reducedVat by remember { mutableStateOf(true) }

    // 🔹 CALCULATION
    val consumptionValue = consumption.toFloatOrNull() ?: 0f
    val roundedPrice = ceil(price * 100) / 100
    val baseCost = consumptionValue * roundedPrice
    val vatRate = if (reducedVat) 0.10f else 0.24f
    val totalCost = baseCost + (baseCost * vatRate)

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        // 🔹 TITLE
        Text(
            text = "Cost of electricity",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 CONSUMPTION INPUT
        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 PRICE TEXT
        Text(text = "Price/kWh ${"%.2f".format(price)}")

        // 🔹 SLIDER
        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0.05f..1.0f
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 VAT CHECKBOX
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )
            Text(text = "VAT 10%")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 RESULT
        Surface(
            tonalElevation = 4.dp,
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = "${totalCost.toInt()}€",
                modifier = Modifier.padding(24.dp),
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}
