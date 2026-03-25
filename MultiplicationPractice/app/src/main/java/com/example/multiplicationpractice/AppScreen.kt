package com.example.multiplicationpractice.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.multiplicationpractice.ui.model.AppViewModel
import com.example.multiplicationpractice.ui.theme.MultiplicationPracticeTheme

@Composable
fun AppScreen(appViewModel: AppViewModel = viewModel()) {
    val appUiState by appViewModel.uiState.collectAsState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(top = 50.dp, bottom = 50.dp, start = 10.dp, end = 10.dp)
    ) {
        Text(
            text = "Multiplication Practice",
            style= typography.titleLarge,
            modifier = Modifier.padding(bottom = 5.dp)
        )
        Row(
            modifier = Modifier.padding(bottom = 5.dp)
        ) {
            val firstNumber = appUiState.currentFirstNumber
            val secondNumber = appUiState.currentSecondNumber
            Text(
                text = "$firstNumber X $secondNumber = ",
                style = typography.bodyLarge,
                modifier = Modifier.align(alignment = Alignment.CenterVertically)
            )
            OutlinedTextField(
                value = appViewModel.userAnswer,
                onValueChange = { appViewModel.updateUserAnswer(it) },
                singleLine = true,
                modifier = Modifier
                    .width(70.dp)
                    .padding(0.dp)
            )
        }
        Row {
            Button(
                onClick = { appViewModel.checkUserAnswer() }
            ) {
                Text(
                    text = "Check Answer"
                )
            }
            Spacer(Modifier.padding(5.dp))
            Button(
                onClick = { appViewModel.resetGame() }
            ) {
                Text(
                    text = "Reset"
                )
            }
        }
        val correctCount = appUiState.correctCount
        val totalCount = appUiState.questionCount
        Text(
            text = "$correctCount correct out of $totalCount"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppScreenPreview() {
    MultiplicationPracticeTheme {
        AppScreen()
    }
}