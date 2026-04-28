package br.com.rubens.rest_with_spring_boot_and_kotlin.MathOperations.Operations

object NumberConvert {
    //Convert String to Double
     fun convertToDouble(strNumber: String?): Double {
        if (strNumber.isNullOrBlank()) return 0.0

        val number = strNumber.replace(",".toRegex(), ".")

        return if(isNumeric(number)) number.toDouble() else 0.0
    }

    //Valid String is Number
     fun isNumeric(strNumber: String?): Boolean {

        if (strNumber.isNullOrBlank()) return false

        val number = strNumber.replace(",".toRegex(), ".")

        return number.matches("""[-+]?[0-9]*\.?[0-9]+""".toRegex())
    }
}