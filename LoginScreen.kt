package com.sam.vocabuilder


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import java.time.ZoneId
import java.time.Instant
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    var isAuthenticated by rememberSaveable { mutableStateOf(false) }

    if (isAuthenticated) {
        // State to toggle between Login and Signup
        var isSignUp by rememberSaveable { mutableStateOf(true) }
        var log_email by rememberSaveable { mutableStateOf("") }
        var log_pass by rememberSaveable { mutableStateOf("") }

        // Form Fields for signup
        var new_firstN by rememberSaveable { mutableStateOf("") }
        var new_lastN by rememberSaveable { mutableStateOf("") }
        var new_phone by rememberSaveable { mutableStateOf("") }
        var new_dob by rememberSaveable { mutableStateOf("") }
        var new_email by rememberSaveable { mutableStateOf("") }
        var new_pass1 by rememberSaveable { mutableStateOf("") }
        var new_pass2 by rememberSaveable { mutableStateOf("") }

        var selectedGender by rememberSaveable { mutableStateOf("Male") }
        var showDatePicker by rememberSaveable { mutableStateOf(false) }

        var expanded by rememberSaveable { mutableStateOf(false) }
        var selectedCountry by rememberSaveable { mutableStateOf("") }

        val isSignUpValid =
            new_firstN.isNotBlank() &&
            new_lastN.isNotBlank() &&
            new_phone.length >= 10 &&
            new_dob.isNotBlank() &&
            new_email.contains("@") &&
            new_email.contains(".com") &&
            new_pass1.length >= 7 &&
            new_pass2.length >= 7 &&
            selectedCountry.isNotEmpty() &&
            selectedGender.isNotEmpty()

        val isLoginValid =
            log_pass.length >= 7 &&
            log_email.contains(".com") &&
            log_email.contains("@")


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF80DEEA))
                .verticalScroll(rememberScrollState()), // Added scroll in case form gets long
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Logo Section
            Spacer(modifier = Modifier.height(48.dp))
            Text(
                text = "App Name",
                color = Color(0xFF673AB7),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Build your vocabulary one word at a time" ,
                color = Color.Black,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
                            .align(Alignment.CenterHorizontally),
            )

            Text(
                text = if (isSignUp) "Please Login " else "Create your account",
                color = Color.Black,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            if (isSignUp) {

                Spacer(modifier = Modifier.height(40.dp))

                // Conditional Form Fields
                OutlinedTextField(
                    value = log_email,
                    onValueChange = {log_email = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = log_pass,
                    onValueChange = {log_pass = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation()
                )

                // Action Button
                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {  },   // "change to a value not false after you have verification"
                    modifier = Modifier.width(360.dp).height(50.dp).background(Color(0xFF673AB7), RoundedCornerShape(7.dp)),
                    enabled = isLoginValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF673AB7),
                        disabledContentColor = Color.LightGray
                    )
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Forget Password",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    color = Color(0xFF673AB7)
                )

            } else {
                OutlinedTextField(
                    value = new_firstN,
                    onValueChange = { new_firstN = it },
                    modifier = Modifier.width(380.dp),
                    label = { Text("First Name") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = new_lastN,
                    onValueChange = { new_lastN = it },
                    modifier = Modifier.width(380.dp),
                    label = { Text("Last Name") }
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Gender Selection
                Text(
                    text = "Gender",
                    modifier = Modifier.padding(start = 12.dp).width(380.dp),
                    fontWeight = FontWeight.SemiBold
                )
                Row(
                    modifier = Modifier.width(380.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    listOf("Male", "Female", "Other").forEach { gender ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = (selectedGender == gender),
                                onClick = { selectedGender = gender
                                }
                            )
                            Text(text = gender, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Date of Birth Field
                OutlinedTextField(
                    value = new_dob,
                    onValueChange = { new_dob = it },
                    modifier = Modifier.width(380.dp),
                    label = { Text("Date of Birth") },
                    readOnly = true, // User must use the picker
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(Icons.Default.DateRange, contentDescription = "Select Date")
                        }
                    }
                )

                if (showDatePicker) {
                    MyDatePickerDialog(
                        onDateSelected = { new_dob = it },
                        onDismiss = { showDatePicker = false }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))


                OutlinedTextField(
                    value = new_phone,
                    onValueChange = {new_phone = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Phone Number") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = new_email,
                    onValueChange = {new_email = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Email") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = new_pass1,
                    onValueChange = {new_pass1 = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Password no less than 7 characters") },
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = new_pass2,
                    onValueChange = {new_pass2 = it},
                    modifier = Modifier.width(380.dp),
                    label = { Text("Retype Password") },
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(16.dp))

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded },
                    modifier = Modifier.width(380.dp),
                ) {
                    OutlinedTextField(
                        value = selectedCountry,
                        onValueChange = {selectedCountry = it},
                        readOnly = true, // Prevents typing, forces selection
                        label = { Text("Country") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                        modifier = Modifier.width(380.dp),
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        countries.forEach { country ->
                            DropdownMenuItem(
                                text = { Text(country) },
                                onClick = {
                                    selectedCountry = country
                                    expanded = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { 2 + 2 },
                    modifier = Modifier.width(360.dp).height(50.dp).background(Color(0xFF673AB7), RoundedCornerShape(7.dp)),
                    shape = RoundedCornerShape(25.dp),
                    enabled = isSignUpValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF673AB7),
                        disabledContentColor = Color.LightGray
                    )
                ) {
                    Text("Sign Up")
                }
            }

            TextButton(
                onClick = { isSignUp = !isSignUp },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                val text = if (isSignUp) "Don't have an account? Sign Up"
                else "Go back to Login Screen"
                Text(text = text, color = Color(0xFF673AB7), fontSize = 20.sp)
            }
        }
    } else {
        val navController = rememberNavController()
        BottomNavTest(navController = navController)
    }
}


@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun MyDatePickerDialog(
    onDateSelected: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState()
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                val date = datePickerState.selectedDateMillis?.let {
                    // Simple formatting logic here
                    Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate().toString()
                } ?: ""
                onDateSelected(date)
                onDismiss()
            }) { Text("OK") }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}