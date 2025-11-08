package com.example.hello

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.example.hello.databinding.ActivityMainBinding
import com.example.hello.databinding.FragmentNormalCalculatorBinding
import java.text.DecimalFormat


class NormalCalculatorFragment : Fragment() {

    private var _binding: FragmentNormalCalculatorBinding? = null
    private val binding get() = _binding!!

    private var firstOperand: Double = 0.0
    private var operator: String = ""
    private var isNewInput = true

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNormalCalculatorBinding.inflate(inflater, container, false)
        val view = binding.root

        setupButtonListeners()

        return view
    }

    private fun setupButtonListeners() {
        val numberButtons = listOf(binding.button0, binding.button1, binding.button2, binding.button3,
            binding.button4, binding.button5, binding.button6, binding.button7, binding.button8, binding.button9)
        numberButtons.forEach { it.setOnClickListener { onNumberClick(it) }}

        val operatorButtons = listOf(binding.buttonAdd, binding.buttonSubtract, binding.buttonMultiply, binding.buttonDivide)
        operatorButtons.forEach { it.setOnClickListener { onOperatorClick(it) }}

        binding.buttonClear.setOnClickListener { onClearClick(it) }
        binding.buttonEquals.setOnClickListener { onEqualsClick(it) }
        binding.buttonBackspace.setOnClickListener { onBackspaceClick(it) }
    }


    fun onNumberClick(view: View) {
        if(isNewInput) {
            binding.textViewResult.text = ""
            isNewInput = false
        }
        val button = view as Button
        var currentText = binding.textViewResult.text.toString()
        if(currentText == "0") {
            currentText = ""
        }
        binding.textViewResult.text = currentText + button.text.toString()
    }

    fun onOperatorClick(view: View){
        val button = view as Button
        firstOperand = binding.textViewResult.text.toString().toDouble()
        operator = button.text.toString()
        isNewInput = true
    }

    fun onClearClick(view: View){
        binding.textViewResult.text = "0"
        firstOperand = 0.0
        operator = ""
        isNewInput = true
    }

    fun onEqualsClick(view: View){
        val secondOperand = binding.textViewResult.text.toString().toDouble()
        val result = when (operator) {
            "+" -> firstOperand + secondOperand
            "-" -> firstOperand - secondOperand
            "*" -> firstOperand * secondOperand
            "/" -> firstOperand / secondOperand
            else -> 0.0
        }
        val decimalFormat = DecimalFormat("#.########")
        binding.textViewResult.text = decimalFormat.format(result)
        isNewInput = true
    }

    fun onBackspaceClick(view: View) {
        val length = binding.textViewResult.text.length
        if (length > 1){
            binding.textViewResult.text = binding.textViewResult.text.subSequence(0, length - 1)
        } else {
            binding.textViewResult.text = "0"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}