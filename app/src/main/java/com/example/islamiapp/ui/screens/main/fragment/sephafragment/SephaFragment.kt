package com.example.islamiapp.ui.screens.main.fragment.sephafragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.islamiapp.R


class SephaFragment : Fragment() {
    lateinit var alzeker: TextView
    lateinit var NUmberOfAlzakr: TextView
    lateinit var body_sepha: ImageView
    var Counter=33
    var AzkarList=listOf("الحمد لله","سبحان الله","الله اكبر","لا اله الا الله")
    var indexOfAlzekr: Int=0
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sepha, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        alzeker=view.findViewById(R.id.alziker)
        NUmberOfAlzakr=view.findViewById(R.id.numberOfAlziker)
        Counter
        body_sepha=view.findViewById(R.id.mask_body)
        NUmberOfAlzakr.text=Counter.toString()
        alzeker.text=AzkarList[indexOfAlzekr]
        body_sepha.setOnClickListener {
            body_sepha.animate().rotationBy(33f).start()
            Counter--
            NUmberOfAlzakr.text=Counter.toString()
            alzeker.text=AzkarList[indexOfAlzekr]

            if(Counter==0)
            {
                indexOfAlzekr++;
                Counter=34
            }
            if(indexOfAlzekr==4)
            {
                indexOfAlzekr=0
            }
        }
    }

}
