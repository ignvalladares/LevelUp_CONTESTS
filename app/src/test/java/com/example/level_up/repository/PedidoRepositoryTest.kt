package com.example.level_up.repository

import com.example.level_up.data.dao.PedidoDao
import com.example.level_up.data.model.Pedido
import com.example.level_up.data.model.PedidoConItems
import com.example.level_up.data.model.PedidoEstado
import com.example.level_up.data.model.Producto
import com.example.level_up.data.repository.PedidoRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest

class PedidoRepositoryTest : StringSpec({

    "observarPedidos entrega flujo del dao" {
        val pedidosSimulados = listOf<PedidoConItems>()
        val dao = mockk<PedidoDao>()
        every { dao.getPedidosConItems() } returns flowOf(pedidosSimulados)

        val repo = PedidoRepository(dao)

        runTest {
            var recibidos: List<PedidoConItems>? = null
            repo.observarPedidos().collect { recibidos = it }
            recibidos shouldContainExactly pedidosSimulados
        }
    }

    "crearPedido inserta pedido e items" {
        val dao = mockk<PedidoDao>(relaxed = true)

        coEvery { dao.insertPedido(any()) } returns 10L

        val repo = PedidoRepository(dao)

        val productos = listOf(
            Producto(1, "Juego 1", "10000", "1", "Casa 1", true, null),
            Producto(2, "Juego 2", "5000", "2", "Casa 2", false, null)
        )

        runTest {
            repo.crearPedido(productos, "Direccion X")

            coVerify { dao.insertPedido(any()) }
            coVerify { dao.insertItems(any()) }
        }
    }

    "avanzarEstado cambia al siguiente y actualiza" {
        val dao = mockk<PedidoDao>(relaxed = true)
        val repo = PedidoRepository(dao)

        val pedido = Pedido(
            id = 1L,
            fechaMillis = 0L,
            total = 10000.0,
            direccion = "Casa",
            estado = PedidoEstado.PENDIENTE
        )

        runTest {
            repo.avanzarEstado(pedido)

            coVerify {
                dao.updatePedido(
                    pedido.copy(estado = PedidoEstado.PREPARANDO)
                )
            }
        }
    }
})