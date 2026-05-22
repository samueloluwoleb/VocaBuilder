package com.sam.vocabuilder


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen (modifier: Modifier, navController: NavController) {
    val scrollState = rememberScrollState()
    var newWord by rememberSaveable { mutableStateOf("") }
    var wordDefinition by rememberSaveable { mutableStateOf("") }
    var randomWordsData by rememberSaveable { mutableStateOf(randomWordsfromDataBase()) }

    Column(
        modifier
            .fillMaxSize()
            .background(Color(0xFF80DEEA))
            .verticalScroll(scrollState)
    ) {
        Row(
            modifier
                .fillMaxWidth()
                .height(110.dp)
                .padding(top = 60.dp, start = 4.dp, end = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top

        ) {
            Text(
                modifier = Modifier
                    .padding(start = 6.dp, top = 6.dp),
                text = "Welcome, Samuel", // 1. Update to get username from Database    2. Update this later on to get date and time from API
                fontSize = 24.sp
            )

            Spacer(Modifier.weight(1f))

            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile",
                modifier = Modifier
                    .size(37.dp)
                    .clickable {
                        navController.navigate(Destination.Profile.route) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
            )
        }

        Column(
            modifier
                .fillMaxWidth()
                .padding(top = 2.dp)
                .background((Color(0xFF80DEEA)), RoundedCornerShape(12.dp)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val searchState = rememberTextFieldState()

            AdvancedSearchBar(
                searchState
            )
        }


        Column(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp)
                .background((Color(0xFF80DEEA)), RoundedCornerShape(12.dp))
                .heightIn(min = 255.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo Section
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEW WORD",
                color = Color(0xFF673AB7),
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = newWord,
                onValueChange = { newWord = it },
                modifier = Modifier.width(240.dp),
                label = { Text("Type word....") },
            )

            Spacer(modifier = Modifier.height(7.dp))

            OutlinedTextField(
                value = wordDefinition,
                onValueChange = { wordDefinition = it },
                modifier = Modifier.width(320.dp).height(150.dp),
                label = { Text("Word definition....") }

            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },   // "change to a value not false after you have verification"
                modifier = Modifier.width(150.dp).height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF673AB7),
                    disabledContentColor = Color.LightGray
                )
            ) {
                Text("Save")
            }

            Column(
                modifier
                    .width(310.dp)
                    .padding(horizontal = 12.dp, vertical = 32.dp)
                    .background(Color(0xFF673AB7), RoundedCornerShape(12.dp))
                    .height(250.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                randomWordsData.forEach { word ->
                    Text(text = word)
                }
            }
        }
    }
}
