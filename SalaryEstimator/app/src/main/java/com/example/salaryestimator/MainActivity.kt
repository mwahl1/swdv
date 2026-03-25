// Marshal Wahl SWDV 265

package com.example.salaryestimator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SalaryEstimatorApp()
        }
    }
}

@Composable
fun SalaryEstimatorApp() {
    var baseSalaryInput by remember { mutableStateOf("") }
    var annualSalesInput by remember { mutableStateOf("") }
    var commissionPercentInput by remember { mutableStateOf("") }
    var showAsMonthly by remember { mutableStateOf(false) }

    val estimatedSalary = calculateSalary(
        baseSalaryInput,
        annualSalesInput,
        commissionPercentInput,
        showAsMonthly
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        EditNumberField(
            label = stringResource(R.string.base_salary_label),
            value = baseSalaryInput,
            onValueChange = { baseSalaryInput = it },
            iconId = R.drawable.money
        )

        EditNumberField(
            label = stringResource(R.string.annual_sales_label),
            value = annualSalesInput,
            onValueChange = { annualSalesInput = it },
            iconId = R.drawable.money
        )

        EditNumberField(
            label = stringResource(R.string.sales_commission_label),
            value = commissionPercentInput,
            onValueChange = { commissionPercentInput = it },
            iconId = R.drawable.percent
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = stringResource(R.string.show_as_monthly_label))
            Switch(
                checked = showAsMonthly,
                onCheckedChange = { showAsMonthly = it }
            )
        }

        Text(
            text = stringResource(R.string.estimated_salary_label, estimatedSalary),
            fontSize = 20.sp
        )

        Row {
            Button(
                onClick = {
                    baseSalaryInput = "50000"
                    annualSalesInput = "250000"
                    commissionPercentInput = "12"
                    showAsMonthly = false
                }
            ) {
                Text(text = "test")
            }
        }
    }
}

@Composable
fun EditNumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    iconId: Int,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                painter = painterResource(iconId),
                contentDescription = null
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier.fillMaxWidth()
    )
}

fun calculateSalary(
    baseSalaryInput: String,
    annualSalesInput: String,
    commissionPercentInput: String,
    showAsMonthly: Boolean
): String {
    val baseSalary = baseSalaryInput.toDoubleOrNull() ?: 0.0
    val annualSales = annualSalesInput.toDoubleOrNull() ?: 0.0
    val commissionPercent = commissionPercentInput.toDoubleOrNull() ?: 0.0

    val annualSalary = baseSalary + (annualSales * commissionPercent / 100)
    val salary = if (showAsMonthly) annualSalary / 12 else annualSalary

    return NumberFormat.getCurrencyInstance().format(salary)
}
@Preview(showBackground = true)
@Composable
fun SalaryEstimatorPreview() {
    SalaryEstimatorApp()
}