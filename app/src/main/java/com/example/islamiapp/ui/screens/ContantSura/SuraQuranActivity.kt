package com.example.islamiapp.ui.screens.ContantSura

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.islamiapp.R
import com.example.islamiapp.ui.Model.SuraModel
import com.example.islamiapp.ui.screens.main.fragment.quranfragment.QuranFragment
import kotlinx.serialization.Serializable

class SuraQuranActivity : AppCompatActivity() {
    lateinit var  nameAr: TextView
    lateinit var  nameEn: TextView
    lateinit var  backarrow: ImageView
    lateinit var  contantSura: TextView
    lateinit var sura: SuraModel
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {

        setContentView(R.layout.activity_sura_quran)
        super.onCreate(savedInstanceState)
        initView()
        initlistner()
        contantFils()
        nameAr.text=sura.nameAr
        nameEn.text=sura.nameEn

    }

    private fun contantFils() {
       var fileName="Quran/Quran/Suras/${sura.suraNumber}.txt"
        var inputstream=assets.open(fileName)
        var contantfile=""
        var i=1
            inputstream.reader().forEachLine({

                line->
                if(line.isNotEmpty()){contantfile+="${line}  [${i}]  "
                    i++}

            })
        contantSura.text=contantfile



//        var contantfile=inputstream.reader().readText()
//        contantSura.text=contantfile




      //  var contantfile=inputstream.reader().readLines()
//        for (i in 0 until contantfile.size)
//        {
//            println(contantfile[i])
//        }

    }

    private fun initlistner() {
       backarrow.setOnClickListener {
           finish()
       }
    }

    private fun initView() {
        if(Build.VERSION.SDK_INT>= Build.VERSION_CODES.TIRAMISU)
        {
           sura= intent.getSerializableExtra(QuranFragment.SENT_DATA, SuraModel::class.java)!!
        }
        else{
           sura= intent.getSerializableExtra(QuranFragment.SENT_DATA ) as SuraModel
        }
        contantSura=findViewById(R.id.contantSura)
        nameAr=findViewById(R.id.nameAr)
        nameEn=findViewById(R.id.nameEn)
        backarrow=findViewById(R.id.backArrow)

    }
}