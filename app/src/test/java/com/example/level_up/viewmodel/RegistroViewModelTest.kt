package com.example.level_up.viewmodel

import com.example.level_up.data.repository.AuthRepository
import com.example.level_up.ui.login.RegistroViewModel
import org.junit.jupiter.api.Test
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertNull

class   RegistroViewModelTest {

    @Test
    fun `submit falla si usuario vacio`() {
        val repo = mockk<AuthRepository>()
        val vm = RegistroViewModel(repo)

        vm.onUsernameChange("")
        vm.onPasswordChange("123456")
        vm.onConfirmPasswordChange("123456")

        vm.submit {}

        assertFalse(vm.uiState.isLoading)
        assertNotNull(vm.uiState.error)
    }

    @Test
    fun `submit ok cuando repo crea usuario`() {
        val repo = mockk<AuthRepository>()
        every { repo.register("nico", "123456") } returns true

        val vm = RegistroViewModel(repo)

        vm.onUsernameChange("nico")
        vm.onPasswordChange("123456")
        vm.onConfirmPasswordChange("123456")

        vm.submit {}

        assertNull(vm.uiState.error)
        assertNotNull(vm.uiState.success)
    }
}
