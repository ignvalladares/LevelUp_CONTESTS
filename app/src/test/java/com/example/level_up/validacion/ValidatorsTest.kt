package com.example.level_up.validacion

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class ValidatorsTest {

    @Test
    fun `required falla cuando esta vacio`() {
        val result = Validators.required("", "usuario")
        Assertions.assertFalse(result.isValid)
    }

    @Test
    fun `required pasa cuando tiene texto`() {
        val result = Validators.required("nico", "usuario")
        Assertions.assertTrue(result.isValid)
    }

    @Test
    fun `price falla con blanco o cero`() {
        Assertions.assertFalse(Validators.price("").isValid)
        Assertions.assertFalse(Validators.price("0").isValid)
    }

    @Test
    fun `price pasa con numero valido`() {
        val result = Validators.price("1990")
        Assertions.assertTrue(result.isValid)
    }
}