package com.example.routefinderke

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// This class connects your data list to the RecyclerView
class RouteAdapter(private val routeList: List<Route>) :
    RecyclerView.Adapter<RouteAdapter.RouteViewHolder>() {

    class RouteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNum: TextView = itemView.findViewById(R.id.txtRouteNum)
        val txtPath: TextView = itemView.findViewById(R.id.txtPath)
        val txtFare: TextView = itemView.findViewById(R.id.txtFare)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_route, parent, false)
        return RouteViewHolder(view)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        val route = routeList[position]
        holder.txtNum.text = route.number
        holder.txtPath.text = "${route.start} to ${route.destination}"
        holder.txtFare.text = route.fare

        // This handles clicking a list item to open the Detail screen
        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, DetailActivity::class.java)
            intent.putExtra("ROUTE_EXTRA", route)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount() = routeList.size
}