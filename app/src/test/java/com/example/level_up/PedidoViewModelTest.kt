package com.example.level_up

import com.example.level_up.data.model.Pedido
import com.example.level_up.data.model.Producto
import com.example.level_up.data.repository.PedidoRepository
import com.example.level_up.viewmodel.PedidoViewModel
import com.example.level_up.data.model.PedidoEstado
import com.example.level_up.data.model.PedidoConItems
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.*

@OptIn(ExperimentalCoroutinesApi::class)
class PedidoViewModelTest {

    private val dispatcher = UnconfinedTestDispatcher()

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `pedidos inicia vacio`() = runTest(dispatcher) {
        val repo = mockk<PedidoRepository>()
        every { repo.observarPedidos() } returns flowOf(emptyList<PedidoConItems>())

        val vm = PedidoViewModel(repository = repo)

        Assertions.assertTrue(vm.pedidos.value.isEmpty())
    }

    @Test
    fun `crearPedido llama al repo`() = runTest(dispatcher) {
        val repo = mockk<PedidoRepository>(relaxed = true)
        every { repo.observarPedidos() } returns MutableStateFlow(emptyList())

        val vm = PedidoViewModel(repo)
        val productos = listOf(
            Producto(1, "Juego 1", "10000", "1", "Casa", true, null)
        )

        vm.crearPedido(productos, "Direccion X")

        coVerify { repo.crearPedido(productos, "Direccion X") }
    }

    @Test
    fun `avanzarEstado delega en el repo`() = runTest(dispatcher) {
        val repo = mockk<PedidoRepository>(relaxed = true)
        every { repo.observarPedidos() } returns MutableStateFlow(emptyList())

        val vm = PedidoViewModel(repo)
        val pedido =
            Pedido(1L, 0L, 10000.0, "Casa", com.example.level_up.data.model.PedidoEstado.PENDIENTE)

        vm.avanzarEstado(pedido)

        coVerify { repo.avanzarEstado(pedido) }
    }
}
