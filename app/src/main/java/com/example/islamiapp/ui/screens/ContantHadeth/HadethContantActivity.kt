package com.example.islamiapp.ui.screens.ContantHadeth

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.islamiapp.R
import com.example.islamiapp.ui.Model.HadethModel
import com.example.islamiapp.ui.screens.main.fragment.hadethfragment.HadethFragment

class HadethContantActivity : AppCompatActivity() {
    lateinit var  hadeth: HadethModel
    lateinit var  titleHadeth: TextView
    lateinit var  bodyHadeth: TextView
    lateinit var backarrow: ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hadeth_contant)
        initView()
        initlistner()
    }

    private fun initlistner() {
       backarrow.setOnClickListener {
           finish()
       }
    }

    private fun initView() {
       if(Build.VERSION.SDK_INT>= Build.VERSION_CODES.TIRAMISU)
       {
           hadeth= intent.getSerializableExtra(HadethFragment.SEND_DADA, HadethModel::class.java)!!
       }
        else
       {
           hadeth=intent.getSerializableExtra(HadethFragment.SEND_DADA) as HadethModel
       }
        titleHadeth=findViewById(R.id.nameA)
        bodyHadeth=findViewById<TextView>(R.id.contantHadeth)
        backarrow=findViewById<ImageView>(R.id.backArrow)
        titleHadeth.text=hadeth.nameAn
        bodyHadeth.text=hadeth.contantfile
    }
}