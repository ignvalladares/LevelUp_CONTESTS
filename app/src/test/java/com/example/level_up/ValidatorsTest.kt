package com.example.level_up

import com.example.level_up.validacion.Validators
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ValidatorsTest {

    @Test
    fun `required falla cuando esta vacio`() {
        val result = Validators.required("", "usuario")
        assertFalse(result.isValid)
    }

    @Test
    fun `required pasa cuando tiene texto`() {
        val result = Validators.required("nico", "usuario")
        assertTrue(result.isValid)
    }

    @Test
    fun `price falla con blanco o cero`() {
        assertFalse(Validators.price("").isValid)
        assertFalse(Validators.price("0").isValid)
    }

    @Test
    fun `price pasa con numero valido`() {
        val result = Validators.price("1990")
        assertTrue(result.isValid)
    }
}
