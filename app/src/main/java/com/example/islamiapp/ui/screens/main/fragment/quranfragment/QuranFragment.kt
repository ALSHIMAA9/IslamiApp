package com.example.islamiapp.ui.screens.main.fragment.quranfragment

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islamiapp.R
import com.example.islamiapp.ui.containdata
import com.example.islamiapp.ui.screens.ContantSura.SuraQuranActivity

class QuranFragment : Fragment() {


    lateinit var suraRecyclerView: RecyclerView
    lateinit var  surasAdapter: SurasAdapter
    companion object{
        const val SENT_DATA="send_data"
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_quran, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        suraRecyclerView=view.findViewById<RecyclerView>(R.id.suraRecycleView)
        surasAdapter= SurasAdapter(containdata.quranSurahs){
            sura->var intent= Intent(activity, SuraQuranActivity::class.java)
            intent.putExtra(SENT_DATA,sura)
            startActivity(intent)
        }
        suraRecyclerView.adapter=surasAdapter

    }


}