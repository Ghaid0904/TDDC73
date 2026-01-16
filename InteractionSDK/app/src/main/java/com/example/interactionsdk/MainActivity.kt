package com.example.interactionsdk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.interactionsdk.ui.theme.InteractionSDKTheme
import com.example.sdk.password.PasswordStrengthMeter
import com.example.sdk.password.StrengthResult
import com.example.sdk.steps.Step
import com.example.sdk.steps.StepsComponent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InteractionSDKTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        DemoRegistrationWizard()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InteractionSDKTheme {
        Greeting("Android")
    }
}

@Composable
fun DemoRegistrationWizard() {
    val steps = listOf(
        Step("username", "Username"),
        Step("password", "Password"),
        Step("summary", "Summary")
    )

    var currentStep by remember { mutableIntStateOf(0) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var strength by remember { mutableStateOf<StrengthResult?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Account Registration", style = MaterialTheme.typography.headlineSmall)

        StepsComponent(
            steps = steps,
            currentIndex = currentStep,
            onStepSelected = { currentStep = it }
        )

        when (currentStep) {
            0 -> {
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Username") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            1 -> {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth()
                )
                PasswordStrengthMeter(
                    password = password,
                    onResult = { strength = it }
                )
            }

            2 -> {
                Text("Summary", style = MaterialTheme.typography.titleMedium)
                Text("Username: $username")
                Text("Password strength: ${strength?.message ?: "-"}")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { if (currentStep > 0) currentStep-- },
                enabled = currentStep > 0
            ) { Text("Back") }

            Button(
                onClick = { if (currentStep < steps.lastIndex) currentStep++ },
                enabled = currentStep < steps.lastIndex
            ) { Text("Next") }
        }
    }
}
