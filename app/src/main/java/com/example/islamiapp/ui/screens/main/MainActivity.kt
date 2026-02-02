package com.example.islamiapp.ui.screens.main

import android.app.Fragment
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.islamiapp.R
import com.example.islamiapp.ui.screens.main.fragment.hadethfragment.HadethFragment
import com.example.islamiapp.ui.screens.main.fragment.quranfragment.QuranFragment
import com.example.islamiapp.ui.screens.main.fragment.sephafragment.SephaFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    lateinit var bottomNavigationView: BottomNavigationView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNavigationView=findViewById<BottomNavigationView>(R.id.BottomNavigation)
        containtFragment(QuranFragment())
        bottomNavigationView.setOnItemSelectedListener {
            view->
            when (view.itemId)
            {
                R.id.Quran_tab->{containtFragment(QuranFragment())}
                R.id.hadeth_tab->{
                    containtFragment(HadethFragment())
                }
                R.id.radio_tab->{
                    Toast.makeText(this,"not implemented yet", Toast.LENGTH_LONG).show()
                    return@setOnItemSelectedListener false
                }
                R.id.sebha_tab->{
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, SephaFragment())
                        .addToBackStack(null).commit()
                }

            }
            return@setOnItemSelectedListener true
        }

    }
    fun containtFragment(fragment: androidx.fragment.app.Fragment)
    {
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer,
            fragment).addToBackStack(null).commit()
    }
}