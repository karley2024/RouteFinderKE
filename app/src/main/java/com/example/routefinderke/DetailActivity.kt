package com.example.routefinderke

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Retrieve data from intent
        val route = intent.getSerializableExtra("ROUTE_EXTRA") as? Route

        if (route != null) {
            findViewById<TextView>(R.id.detRouteNum).text = "Route ${route.number}"
            findViewById<TextView>(R.id.detStart).text = "From: ${route.start}"
            findViewById<TextView>(R.id.detDest).text = "To: ${route.destination}"
            findViewById<TextView>(R.id.detStops).text = "Stops: ${route.stops}"
            findViewById<TextView>(R.id.detFare).text = "Estimated Fare: ${route.fare}"
        }
    }
}