package com.example.islamiapp.ui.screens.main.fragment.hadethfragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.islamiapp.R
import com.example.islamiapp.ui.Model.HadethModel

class HadethAdapter(var arrayHadeth: MutableList<HadethModel>,var onclick:(Hadeth: HadethModel)->Unit): RecyclerView.Adapter<HadethAdapter.HadethViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HadethViewHolder {
        var view= LayoutInflater.from(parent.context).inflate(R.layout.hadeth_item,parent,false)
        return HadethViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: HadethViewHolder,
        position: Int
    ) {
        var arrayHadeth=arrayHadeth[position]
        holder.titleHadeth.text=arrayHadeth.nameAn
        holder.contanthadeth.text=arrayHadeth.contantfile
        holder.itemView.setOnClickListener {
            onclick(arrayHadeth)
        }

    }

    override fun getItemCount(): Int {
       return arrayHadeth.size
    }

    class HadethViewHolder(view: View): RecyclerView.ViewHolder(view)
    {

        var titleHadeth=view.findViewById<TextView>(R.id.hadethName)
        var contanthadeth=view.findViewById<TextView>(R.id.hadethContent)
    }
}