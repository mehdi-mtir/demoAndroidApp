package com.docapost.demoapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class Activity2 : AppCompatActivity() {
    val TAG = "CycleDeVie"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_2)
        /*findViewById<Button>(R.id.btnRetour).setOnClickListener(){
            finish()
        }*/

        val countryList = Datasource(this).getCountries()

        val recyclerView : RecyclerView = findViewById<RecyclerView>(R.id.countryRV)
        recyclerView.adapter = CountryAdapter(countryList)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "on destroy appelé")
    }
}