package com.docapost.demoapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private var Counter : Int? = null
    val TAG = "CycleDeVie"
    lateinit var tvCounter : TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "on create appelé sur MainActivity")
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvCounter = findViewById(R.id.tvCounter)

        Counter = savedInstanceState?.getInt("compteur")?:0
        tvCounter.setText(Counter.toString())

        findViewById<Button>(R.id.btnDecrement).setOnClickListener(){
            Counter = Counter!! - 1
            tvCounter.setText(Counter.toString())
        }

        findViewById<Button>(R.id.btnMoveToActivity2).setOnClickListener(){
            val intent = Intent(this, Activity2::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun increment(view : View){
        Counter = Counter!! + 1
        tvCounter.setText(Counter.toString())
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("compteur", Counter!!)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

    }

    override  fun onStart(){
        super.onStart()

        Log.d(TAG, "on start appelé $Counter")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "on resume appelé")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "on pause appelé")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "on stop appelé $Counter")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "on destroy appelé")
    }
}