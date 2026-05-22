package com.sam.vocabuilder

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.navigation.NavHostController

@Composable
fun ProfileScreen (modifier: Modifier, navController: NavHostController) {
    val scrollState = rememberScrollState()

    Column(
        modifier
            .fillMaxSize()
            .background(Color(0xFF80DEEA))
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Profile Data",
            color = Color.Black,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 50.dp)
        )
        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 16.dp)
                .background(Color(0xFF4DD0E1)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            // Logo Section
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "First Name:",
                    color = Color.Blue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Samuel",
                    color = Color.Blue,
                    fontWeight = FontWeight.Light,
                    fontSize = 18.sp
                )
            }

        }

        Spacer(modifier = Modifier.height(15.dp))

        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 16.dp)
                .background(Color(0xFF4DD0E1)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            // Logo Section
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Last Name:",
                    color = Color.Blue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Oluwole",
                    color = Color.Blue,
                    fontWeight = FontWeight.Light,
                    fontSize = 18.sp
                )
            }

        }

        Spacer(modifier = Modifier.height(15.dp))

        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp)
                .background(Color(0xFF4DD0E1)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            var showPopup by remember {mutableStateOf(false)}
            var changed_email by rememberSaveable { mutableStateOf("") }

            val passValid = changed_email.contains(".com") && changed_email.contains("@")
            // Logo Section
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Email:",
                    color = Color.Blue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "5646898897",
                    color = Color.Blue,
                    fontWeight = FontWeight.Light,
                    fontSize = 18.sp
                )

                Spacer(Modifier.weight(1f))

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .size(37.dp)
                        .clickable {
                            showPopup = true
                        }
                )
            }

            if (showPopup) {
                Popup (
                    alignment = Alignment.Center,
                    onDismissRequest = {},
                    content = {}
                )
                Column(
                    Modifier
                        .size(380.dp, 200.dp)
                        .background(Color(0xFFB2DFDB), RoundedCornerShape(7.dp))
                        .padding(3.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    IconButton(
                        onClick = { showPopup = false }
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                    OutlinedTextField(
                        value = changed_email,
                        onValueChange = {changed_email = it},
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("New Email") },
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = {  },   // "change to a value not false after you have verification"
                        modifier = Modifier.width(110.dp).height(50.dp),
                        shape = RoundedCornerShape(25.dp),
                        enabled = passValid,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF673AB7),
                            disabledContentColor = Color.DarkGray
                        )
                    ) {
                        Text("Update")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp)
                .background(Color(0xFF4DD0E1)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            var showPopup by remember {mutableStateOf(false)}
            var changed_phone by rememberSaveable { mutableStateOf("") }

            val passValid = changed_phone.length >= 10
            // Logo Section
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Phone:",
                    color = Color.Blue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "5646898897",
                    color = Color.Blue,
                    fontWeight = FontWeight.Light,
                    fontSize = 18.sp
                )

                Spacer(Modifier.weight(1f))

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .size(37.dp)
                        .clickable {
                            showPopup = true
                        }
                )
            }

            if (showPopup) {
                Popup (
                    alignment = Alignment.Center,
                    onDismissRequest = {},
                    content = {}
                )
                Column(
                    Modifier
                        .size(380.dp, 200.dp)
                        .background(Color(0xFFB2DFDB), RoundedCornerShape(7.dp))
                        .padding(3.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    IconButton(
                        onClick = { showPopup = false }
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                    OutlinedTextField(
                        value = changed_phone,
                        onValueChange = {changed_phone = it},
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("New Phone") },
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = {  },   // "change to a value not false after you have verification"
                        modifier = Modifier.width(110.dp).height(50.dp),
                        shape = RoundedCornerShape(25.dp),
                        enabled = passValid,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF673AB7),
                            disabledContentColor = Color.DarkGray
                        )
                    ) {
                        Text("Update")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp)
                .background(Color(0xFF4DD0E1)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            var showPopup by remember {mutableStateOf(false)}
            var changed_pass1 by rememberSaveable { mutableStateOf("") }
            var changed_pass2 by rememberSaveable { mutableStateOf("") }

            val passValid = changed_pass1.length >= 7 && changed_pass2.length >= 7
            // Logo Section
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Password:",
                    color = Color.Blue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp)
                    .background(Color(0xFF4DD0E1)),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Change Password",
                    color = Color.Blue,
                    fontWeight = FontWeight.Light,
                    fontSize = 18.sp
                )

                Spacer(Modifier.weight(1f))

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .size(37.dp)
                        .clickable {
                            showPopup = true
                        }
                )
            }

            if (showPopup) {
                Popup (
                    alignment = Alignment.Center,
                    onDismissRequest = {},
                    content = {}
                )
                Column(
                    Modifier
                        .size(420.dp, 310.dp)
                        .background(Color(0xFFB2DFDB), RoundedCornerShape(7.dp))
                        .padding(3.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    IconButton(
                        onClick = { showPopup = false }
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                    OutlinedTextField(
                        value = changed_pass1,
                        onValueChange = {changed_pass1 = it},
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("New Password") },
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = changed_pass2,
                        onValueChange = {changed_pass2 = it},
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Retype Password") },
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = {  },   // "change to a value not false after you have verification"
                        modifier = Modifier.width(110.dp).height(50.dp),
                        shape = RoundedCornerShape(25.dp),
                        enabled = passValid,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF673AB7),
                            disabledContentColor = Color.DarkGray
                        )
                    ) {
                        Text("Update")
                    }
                }
            }
        }

    }
}