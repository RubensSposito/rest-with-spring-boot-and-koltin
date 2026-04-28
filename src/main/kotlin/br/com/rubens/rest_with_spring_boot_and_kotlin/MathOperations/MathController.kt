package br.com.rubens.rest_with_spring_boot_and_kotlin.MathOperations

import br.com.rubens.rest_with_spring_boot_and_kotlin.MathOperations.Operations.MathOperations
import br.com.rubens.rest_with_spring_boot_and_kotlin.MathOperations.Operations.NumberConvert
import br.com.rubens.rest_with_spring_boot_and_kotlin.exceptions.UnsupportedMathOperationException
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class MathController {

    private val math: MathOperations = MathOperations()

    //Soma
    @RequestMapping(value = ["/sum/{numberOne}/{numberTwo}"])
    fun sum(
        @PathVariable numberOne: String?,
        @PathVariable numberTwo: String?
    ): Double{
        if (!NumberConvert.isNumeric(numberOne) || !NumberConvert.isNumeric(numberTwo))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.sum(
            NumberConvert.convertToDouble(numberOne),
            NumberConvert.convertToDouble(numberTwo))
    }

    //Subtraction
    @RequestMapping(value = ["/subtraction/{numberOne}/{numberTwo}"])
    fun subtraction(
        @PathVariable numberOne: String?,
        @PathVariable numberTwo: String?
    ): Double{
        if (!NumberConvert.isNumeric(numberOne) || !NumberConvert.isNumeric(numberTwo))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.subtraction(
            NumberConvert.convertToDouble(numberOne),
            NumberConvert.convertToDouble(numberTwo))
    }

    //Division
    @RequestMapping(value = ["/division/{numberOne}/{numberTwo}"])
    fun division(
        @PathVariable numberOne: String?,
        @PathVariable numberTwo: String?
    ): Double{
        if (!NumberConvert.isNumeric(numberOne) || !NumberConvert.isNumeric(numberTwo))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.division(
            NumberConvert.convertToDouble(numberOne),
            NumberConvert.convertToDouble(numberTwo))
    }

    //Multiplication
    @RequestMapping(value = ["/multiplication/{numberOne}/{numberTwo}"])
    fun multiplication(
        @PathVariable numberOne: String?,
        @PathVariable numberTwo: String?
    ): Double{
        if (!NumberConvert.isNumeric(numberOne) || !NumberConvert.isNumeric(numberTwo))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.multiplication(
            NumberConvert.convertToDouble(numberOne),
            NumberConvert.convertToDouble(numberTwo))
    }

    //Mean
        @RequestMapping(value = ["/mean/{numberOne}/{numberTwo}"])
    fun mean(
        @PathVariable numberOne: String?,
        @PathVariable numberTwo: String?
    ): Double{
        if (!NumberConvert.isNumeric(numberOne) || !NumberConvert.isNumeric(numberTwo))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.mean(
            NumberConvert.convertToDouble(numberOne),
            NumberConvert.convertToDouble(numberTwo))
    }

    //SquareRoot
    @RequestMapping(value = ["/squareRoot/{number}"])
    fun squareRoot(
        @PathVariable number: String?
    ): Double {
        if (!NumberConvert.isNumeric(number))
            throw UnsupportedMathOperationException("Por favor insirá um valor numérico!")
        return math.squareRoot(NumberConvert.convertToDouble(number))
    }

}