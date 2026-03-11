package com.example.routefinderke
import java.io.Serializable

data class Route(
    val number: String,
    val start: String,
    val destination: String,
    val stops: String,
    val fare: String
) : Serializable