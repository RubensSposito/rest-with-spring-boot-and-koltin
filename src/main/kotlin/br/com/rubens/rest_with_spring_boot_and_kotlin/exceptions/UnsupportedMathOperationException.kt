package br.com.rubens.rest_with_spring_boot_and_kotlin.exceptions

import java.lang.*

class UnsupportedMathOperationException(exception: String?): RuntimeException(exception) {
}