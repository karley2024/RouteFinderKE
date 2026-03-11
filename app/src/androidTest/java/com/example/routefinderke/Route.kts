package com.example.routefinderke 

// This is your data model class
data class Route(
    val number: String,
    val start: String,
    val destination: String,
    val stops: String,
    val fare: String
) : Serializable