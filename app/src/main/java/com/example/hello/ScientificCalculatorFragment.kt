package com.example.hello


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.hello.databinding.FragmentScientificCalculatorBinding
import java.text.DecimalFormat
import kotlin.math.*

class ScientificCalculatorFragment : Fragment() {
    private var _binding: FragmentScientificCalculatorBinding? = null
    private val binding get() = _binding!!
    private var isNewInput = true

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScientificCalculatorBinding.inflate(inflater, container, false)
        setupButtonListeners()
        return binding.root
    }


    private fun setupButtonListeners() {
        val numberButtons = listOf(binding.button0, binding.button1, binding.button2, binding.button3,
            binding.button4, binding.button5, binding.button6, binding.button7, binding.button8, binding.button9)
        numberButtons.forEach { it.setOnClickListener { onNumberClick(it) }}

        val scientificButtons = listOf(binding.buttonSin, binding.buttonCos, binding.buttonTan,
            binding.buttonLog, binding.buttonLn, binding.buttonSqrt)
        scientificButtons.forEach { it.setOnClickListener { onScientificFunctionClick(it)} }

        val constantButtons = listOf(binding.buttonPi, binding.buttonE)
        constantButtons.forEach {  it.setOnClickListener { onConstantClick(it) }}

    }


    fun onNumberClick(view: View){
        if (isNewInput) {
            binding.textViewResult.text = ""
            isNewInput = false
        }
        val button = view as Button
        var currentText = binding.textViewResult.text.toString()
        if(currentText == "0") currentText = ""
        binding.textViewResult.text = currentText + button.text.toString()
    }

    fun onScientificFunctionClick(view: View) {
        try{
            val button = view as Button
            val currentNumber = binding.textViewResult.text.toString().toDouble()
            val result = when(button.id) {
                R.id.buttonSin -> sin(Math.toRadians(currentNumber))
                R.id.buttonCos -> cos(Math.toRadians(currentNumber))
                R.id.buttonTan -> tan(Math.toRadians(currentNumber))
                R.id.buttonLog -> log10(currentNumber)
                R.id.buttonLn -> ln(currentNumber)
                R.id.buttonSqrt -> sqrt(currentNumber)
                else -> currentNumber
            }
            displayResult(result)

        } catch (e: Exception){
            binding.textViewResult.text = "Error"
        }
        isNewInput = true
    }

    fun onConstantClick(view: View){
        val button = view as Button
        val constantValue = when (button.id){
            R.id.buttonPi -> PI
            R.id.buttonE -> E
            else -> 0.0
        }
        displayResult(constantValue)
        isNewInput = true
    }


    private fun displayResult(result: Double){
        val decimalFormat = DecimalFormat("#.########")
        binding.textViewResult.text = decimalFormat.format(result)
    }

    override fun onDestroyView(){
        super.onDestroyView()
        _binding = null
    }



}