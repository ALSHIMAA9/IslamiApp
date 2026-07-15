package com.example.islamiapp.ui.screens.main.fragment.hadethfragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islamiapp.R
import com.example.islamiapp.ui.Model.HadethModel
import com.example.islamiapp.ui.screens.ContantHadeth.HadethContantActivity
import com.google.android.material.carousel.CarouselLayoutManager
import com.google.android.material.carousel.CarouselSnapHelper
import com.google.android.material.carousel.MultiBrowseCarouselStrategy

class HadethFragment : Fragment() {

lateinit var  contantRecycleView: RecyclerView
lateinit var hadethAdapter: HadethAdapter
 var  arrayHadeth: MutableList<HadethModel> =emptyList<HadethModel>().toMutableList()
    companion object{
        var SEND_DADA="sendData"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_hadeth, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var recyclerView = view.findViewById<RecyclerView>(R.id.carousel_recycler_view)
        recyclerView.layoutManager = CarouselLayoutManager(MultiBrowseCarouselStrategy())
        val snapHelper = CarouselSnapHelper()
        snapHelper.attachToRecyclerView(recyclerView)
        recyclerView.adapter= HadethAdapter(arrayHadeth)
        {
                it->
            var intent=Intent(activity,HadethContantActivity::class.java)
            intent.putExtra(SEND_DADA,it)
            startActivity(intent)

        }
        readContentHadeth()
    }

    private fun readContentHadeth() {
        var hadethname=""
        var hadethcontent=""
        var fileName="hadeeth.txt"
        var String=activity?.assets?.open(fileName)?.reader()?.forEachLine {
                line->
            if(hadethname.isEmpty())
            {
                hadethname=line;
            }
            else{
                if(!line.equals("#"))
                {
                    hadethcontent+="\n$line "
                }
                if(line.equals("#"))
                {
                    arrayHadeth.add(HadethModel( hadethname,hadethcontent))
                    hadethname=""
                    hadethcontent=""
                }
            }
            Log.e( "readContentHadeth: ",hadethname+"---"+hadethcontent)

        }

    }

}