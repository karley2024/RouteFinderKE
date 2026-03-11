package com.example.routefinderke

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // This connects to your XML

        val recyclerView = findViewById<RecyclerView>(R.id.routeRecyclerView)

        // 1. Data Catalogue from your exam paper
        val routeList = arrayListOf(
            Route("7C", "CBD", "Pipeline", "Imara Daima, Cabanas", "Ksh 50-80"),
            Route("23", "CBD", "Ngong", "Adams, Karen", "Ksh 60-100"),
            Route("105", "CBD", "Thika", "Githurai, Juja", "Ksh 80-120"),
            Route("4W", "CBD", "Westlands", "Museum, Mpaka road", "Ksh 40-50"),
            Route("33B", "CBD", "Embakasi", "Fedha, Nyayo Estate", "Ksh 50-70")
        )

        // 2. Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = RouteAdapter(routeList)
    }
}