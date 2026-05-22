package com.sam.vocabuilder

data class SearchSampleData(val theWord: String)

fun generateSampleData() = List(30) { word -> SearchSampleData( "Word $word").theWord}

fun generateSampleData2() = List(5) { word -> SearchSampleData( "Word $word").theWord}

fun filteredResult(searchedInput: String): List<String> {
    return generateSampleData().filter { name ->
        name.contains(searchedInput, ignoreCase = true)
    }
}

fun randomWordsfromDataBase(): List<String> {
    return generateSampleData2()
}