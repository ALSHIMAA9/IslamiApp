package com.example.islamiapp.ui.screens.main.fragment.quranfragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.islamiapp.R
import com.example.islamiapp.ui.Model.SuraModel

class SurasAdapter(var surasList: List<SuraModel>,var onclick:(sura:SuraModel)->Unit): RecyclerView.Adapter<SurasAdapter.surasViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): surasViewHolder {
        var view= LayoutInflater.from(parent.context).inflate(R.layout.sura_item,parent,false)
        return surasViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: surasViewHolder,
        position: Int
    ) {
        var surasList=surasList[position]
        holder.suraEn.text=surasList.nameEn
        holder.suraAr.text=surasList.nameAr
        holder.suraVerses.text="${surasList.numberVerses} Verses"
        holder.suraNumber.text=surasList.suraNumber.toString()
        holder.itemView.setOnClickListener {
            onclick(surasList)
        }

    }

    override fun getItemCount(): Int {
       return surasList.size
    }

    class  surasViewHolder(view: View): RecyclerView.ViewHolder(view)
    {
        var suraAr=view.findViewById<TextView>(R.id.suraAn)
        var suraEn=view.findViewById<TextView>(R.id.suraEn)
        var suraVerses=view.findViewById<TextView>(R.id.numberVerses)
        var suraNumber=view.findViewById<TextView>(R.id.suraNumber)
    }
}