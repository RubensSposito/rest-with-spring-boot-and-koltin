package br.com.rubens.rest_with_spring_boot_and_kotlin.MathOperations.Operations

import kotlin.math.sqrt

class MathOperations {

    fun sum(numberOne: Double, numberTwo: Double) : Double = numberOne + numberTwo

    fun subtraction(numberOne: Double, numberTwo: Double) : Double = numberOne - numberTwo

    fun multiplication(numberOne: Double, numberTwo: Double) : Double = numberOne * numberTwo

    fun division(numberOne: Double, numberTwo: Double) : Double = numberOne / numberTwo

    fun mean(numberOne: Double, numberTwo: Double) : Double = (numberOne + numberTwo) / 2

    fun squareRoot(number: Double) : Double = sqrt(number)

}