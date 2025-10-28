package com.docapost.demoapp

import android.content.Context

class Datasource(val context: Context) {
    fun getCountries() : Array<String>{
        return context.resources.getStringArray(R.array.countries)
    }
}