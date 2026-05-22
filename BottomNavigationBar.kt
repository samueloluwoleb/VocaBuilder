package com.sam.vocabuilder

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState

sealed class Destination(val route: String) {
    object Home : Destination("HomeScreen")
    object Profile : Destination("ProfileScreen")
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun BottomNavTest(navController: NavHostController) {

    var showMenu by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(modifier = Modifier.height(75.dp)) {
                val navBackStackEntry = navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry.value?.destination

                NavigationBarItem(
                    selected = currentDestination?.route == Destination.Home.route,
                    onClick = {
                        if (currentDestination?.route == Destination.Home.route) {
                            print("")
                        } else {
                            navController.navigate(Destination.Home.route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text(text = "Home") }
                )

                NavigationBarItem(
                    selected = currentDestination?.route == Destination.Profile.route,
                    onClick = {
                        showMenu = !showMenu
                    },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text(text = "Menu") } // Implement Rating, Legal and
                )
            }
        }) {
        NavigationAppHost(navController = navController, modifier = Modifier)

        if (showMenu) {
            Popup(
                onDismissRequest = { showMenu = false },
                alignment = Alignment.BottomEnd
            ) {
                // Box container for styling
                Box(
                    modifier = Modifier
                        .padding(bottom = 55.dp, end = 12.dp)
                        .width(200.dp)
                        .background(Color.Gray, RoundedCornerShape(5.dp)),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Menu Options", color = Color.White)

                        Button(
                            onClick = { /* Handle Rating click */ showMenu = false },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                        ) {
                            Text("Rating")
                        }

                        Button(
                            onClick = { /* Handle Legal click */ showMenu = false },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                        ) {
                            Text("Legal")
                        }
                    }

                }
            }
        }
    }
}
@Composable
fun NavigationAppHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home.route
    ) {
        composable(Destination.Home.route) {
            HomeScreen(
                modifier = modifier,
                navController
            )
        }
        composable(Destination.Profile.route) {
            ProfileScreen(
                modifier = modifier,
                navController
            )
        }
    }
}


