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


    lateinit var Alzker: TextView
    lateinit var numberAlzker: TextView

    lateinit var bodysepha: ImageView
    var count=33
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sepha, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view)
        initlistner()

    }

    private fun initlistner() {
        Alzker.setOnClickListener {
            count--
            numberAlzker.text=count.toString()
            if(count==0&&Alzker.text.equals("سبحان الله"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="الحمد الله"
                count=33
                numberAlzker.text=count.toString()
            }
            if(count==0&&Alzker.text.equals("الحمد الله"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="الله اكبر"
                count=33
                numberAlzker.text=count.toString()
            }
            if(count==0&&Alzker.text.equals("الله اكبر"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="سبحان الله"
                count=33
                numberAlzker.text=count.toString()
            }
            bodysepha.animate().rotationBy(10F).setDuration(1000).start()
        }
        numberAlzker.setOnClickListener {
            count--
            numberAlzker.text=count.toString()
            if(count==0&&Alzker.text.equals("سبحان الله"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="الحمد الله"
                count=33
                numberAlzker.text=count.toString()
            }
            if(count==0&&Alzker.text.equals("الحمد الله"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="الله اكبر"
                count=33
                numberAlzker.text=count.toString()
            }
            if(count==0&&Alzker.text.equals("الله اكبر"))
            {
                numberAlzker.text=count.toString()
                Alzker.text="سبحان الله"
                count=33
                numberAlzker.text=count.toString()
            }
            bodysepha.animate().rotationBy(10F).setDuration(1000).start()
        }

    }

    private fun initView(view: View) {
       Alzker=view.findViewById(R.id.Alzaker)
        numberAlzker=view.findViewById(R.id.number_Alzaker)
        bodysepha=view.findViewById(R.id.body_sepha)
    }


}

