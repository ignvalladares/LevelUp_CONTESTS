package com.example.level_up.repository

import com.example.level_up.data.dao.ProductoDao
import com.example.level_up.data.model.Producto
import com.example.level_up.data.repository.ProductoRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest

class ProductoRepositoryTest : StringSpec({

    "obtenerProductos devuelve lista simulada" {
        val fakeProductos = listOf(
            Producto(1, "Juego 1", "10000", "1", "Mi casa 123", true, null),
            Producto(2, "Juego 2", "20000", "2", "Casa Nicolás", false, null)
        )

        val dao = mockk<ProductoDao>()
        coEvery { dao.getProductos() } returns flowOf(fakeProductos)

        val repo = ProductoRepository(dao)

        runTest {
            var recibidos: List<Producto>? = null
            repo.obtenerProductos().collect { recibidos = it }
            recibidos shouldContainExactly fakeProductos
        }
    }

    "insertarProducto llama a dao.insert" {
        val dao = mockk<ProductoDao>(relaxed = true)
        val repo = ProductoRepository(dao)
        val producto = Producto(1, "Juego 1", "10000", "1", "Mi casa 123", true, null)

        runTest {
            repo.insertarProducto(producto)
            coVerify { dao.insert(producto) }
        }
    }

    "eliminarProducto llama a dao.delete" {
        val dao = mockk<ProductoDao>(relaxed = true)
        val repo = ProductoRepository(dao)
        val producto = Producto(1, "Juego 1", "10000", "1", "Mi casa 123", true, null)

        runTest {
            repo.eliminarProducto(producto)
            coVerify { dao.delete(producto) }
        }
    }
})