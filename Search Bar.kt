package com.sam.vocabuilder

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.text.style.TextAlign
import kotlinx.coroutines.delay
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.traversalIndex
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedSearchBar(
    textFieldState: TextFieldState,
    leadingIcon: @Composable (() -> Unit)? = { Icon(Icons.Default.Search, contentDescription = "Search") },
    leadingContent: (@Composable () -> Unit)? = { Icon(Icons.Default.Add, contentDescription = "Add") }
) {

    var query by rememberSaveable { mutableStateOf("") }
    var suggestions by remember { mutableStateOf<List<String>>(emptyList()) }
    var selectedResult by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var expanded by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(query) {

        if (query.isBlank()) {
            suggestions = emptyList()
            expanded = false
            selectedResult = null
            return@LaunchedEffect
        }

        isLoading = true
        delay(500)
        suggestions = filteredResult(query)
        isLoading = false
    }

    Column (modifier = Modifier
        .width(340.dp)
        .heightIn(max = 280.dp)
        .background((Color(0xFF80DEEA)), RoundedCornerShape(12.dp))
        .padding( top = 1.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        SearchBar(modifier = Modifier.onFocusChanged{ focusState ->
                if (focusState.isFocused && query == "")  {
                    expanded = false
                }
        },
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = {
                        query = it
                        textFieldState.setTextAndPlaceCursorAtEnd(it)
                        expanded = true
                    },
                    onSearch = {
                        selectedResult = query
                        expanded = false
                    },
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    placeholder = { Text("Search saved vocabulary") },
                    leadingIcon = leadingIcon
                )
            },
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            when {
                isLoading -> {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .padding(2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                suggestions.isEmpty() -> {
                    Text(
                        text = "No results",
                        modifier = Modifier.fillMaxWidth().padding(2.dp),
                        textAlign = TextAlign.Center
                    )
                }
                else -> {
                    LazyColumn {
                        items (count = suggestions.size) { index ->
                        val result = suggestions[index]
                            ListItem(
                                headlineContent = { Text(text = result, color = Color.Black, fontSize = 14.sp) },
                                colors = ListItemDefaults.colors(containerColor = Color(0xFF673AB7)),
                                leadingContent = leadingContent,
                                modifier = Modifier
                                    .width(337.dp)
                                    .padding(horizontal = 2.dp, vertical = 2.dp)
                                    .clickable {
                                        query = result
                                        textFieldState.setTextAndPlaceCursorAtEnd(result)
                                        selectedResult = result
                                        expanded = false
                                    }
                            )
                        }
                    }
                }
                }
            }
        }

        // Result Panel
        selectedResult?.let {
            Box(
                modifier = Modifier
                    .padding(top = 10.dp, bottom = 20.dp)
                    .width(280.dp)
                    .height(120.dp)
                    .background(Color.Green, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("Result for: $it")
            }
        }
    }

