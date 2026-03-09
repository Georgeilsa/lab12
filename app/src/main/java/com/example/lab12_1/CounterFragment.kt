package com.example.lab12_1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class CounterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_counter, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val counterText: TextView = view.findViewById(R.id.counter_text)
        val plusButton: Button = view.findViewById(R.id.plus_button)
        val minusButton: Button = view.findViewById(R.id.minus_button)

        plusButton.setOnClickListener {
            var counterValue = counterText.text.toString().toInt()
            counterText.text = (++counterValue).toString()
        }

        minusButton.setOnClickListener {
            var counterValue = counterText.text.toString().toInt()
            if (counterValue > 0) {
                counterText.text = (--counterValue).toString()
            }
        }
    }
}