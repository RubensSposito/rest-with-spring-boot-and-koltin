package br.com.rubens.rest_with_spring_boot_and_kotlin.exceptions

import java.util.Date

class ExceptionResponse (
    val timestamp: Date,
    val message: String?,
    val details: String
)

