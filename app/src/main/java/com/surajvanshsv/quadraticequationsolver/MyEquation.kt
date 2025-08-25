package com.surajvanshsv.quadraticequationsolver

import android.view.View
import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.surajvanshsv.quadraticequationsolver.databinding.ActivityMainBinding
import kotlin.math.sqrt

class MyEquation(var binding: ActivityMainBinding) : BaseObservable() {

    @Bindable
    var a: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.a)
        }

    @Bindable
    var b : String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.b)
        }

    @Bindable
    var c : String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.c)
        }

    fun solveEquation(view:View){

        // converting Strings to integers
        var a = a.toInt()
        var b = b.toInt()
        var c = c.toInt()

        // Calculating the Discriminant
        var discriminant = ((b*b) - (4*a*c))

        // Finding the Solutions (Roots)
        var x1: Double
        var x2: Double
        if (discriminant >0){
            // Two Real and Distinct Roots
            x1 = (-b + sqrt(discriminant.toDouble()))/(2*a)
            x2 = (-b - sqrt(discriminant.toDouble()))/(2*a)

            // Display the results in the textView
            binding.resultText.text = "X1 = $x1 , X2 = $x2"

        }else if(discriminant < 0){
            // no real roots
            binding.resultText.text = "No Real Roots (Complex Roots)"
        }else{
            // Discriminant = 0
            // One Real Solution (Double root)
            x1 = (-b /(2*a)).toDouble()
            binding.resultText.text = "x = $x1"
        }




    }






}