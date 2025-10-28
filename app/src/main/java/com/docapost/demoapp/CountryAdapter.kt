package com.docapost.demoapp

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CountryAdapter(val countryList : Array<String>) :
    RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    class CountryViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView){
        private val countryTextView : TextView = itemView.findViewById<TextView>(R.id.countryItem)

        fun bind(country : String){
            countryTextView.setText(country)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.country_item, parent, false
        )

        return CountryViewHolder(view)
    }


    override fun getItemCount(): Int {
        return countryList.size
    }

    override fun onBindViewHolder(holder : CountryViewHolder, position : Int){
        holder.bind(countryList[position])
    }

}