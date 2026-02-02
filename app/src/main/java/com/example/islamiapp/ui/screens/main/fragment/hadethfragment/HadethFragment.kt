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

class HadethFragment : Fragment() {

lateinit var  contantRecycleView: RecyclerView
lateinit var hadethAdapter: HadethAdapter
 var  arrayHadeth: MutableList<HadethModel> =emptyList<HadethModel>().toMutableList()
    companion object{
        var SEND_DADA="sendData"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        readcontantHadeth()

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
        contantRecycleView=view.findViewById(R.id.contantRecycleView)
        hadethAdapter= HadethAdapter(arrayHadeth){
            var intent= Intent(activity, HadethContantActivity::class.java)
            intent.putExtra(SEND_DADA,it)
            startActivity(intent)
        }
        contantRecycleView.adapter=hadethAdapter
    }

    private fun readcontantHadeth() {
        var title=""
        var contant=""
       var filename="hadeeth.txt"
        var inputStream=activity?.assets?.open("${filename}")
        inputStream?.reader()?.forEachLine {
            line->
            if(title.isEmpty())
            {
                title=line
            }
            else{
                if(line.equals("#"))
                {
                    arrayHadeth.add(HadethModel(title,contant))
                    title=""
                    contant=""
                    return@forEachLine
                }
                contant+=line
            }

        }
        println(arrayHadeth)

    }

}