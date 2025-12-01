package com.example.level_up

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun loginScreen_muestraComponentesBasicos() {
        // Título / label de usuario
        composeRule.onNodeWithText("Nombre de usuario").assertIsDisplayed()

        // Para "Contraseña" hay más de un nodo, así que tomamos el primero
        composeRule.onAllNodesWithText("Contraseña")[0].assertIsDisplayed()

        // Botones principales
        composeRule.onNodeWithText("Iniciar sesión").assertIsDisplayed()
        composeRule.onNodeWithText("Nuevo usuario").assertIsDisplayed()
    }

    @Test
    fun login_conCredencialesInvalidas_muestraMensajeDeError() {
        // Obtiene los dos TextField (usuario y contraseña)
        val camposTexto = composeRule.onAllNodes(hasSetTextAction())

        // Usuario inválido
        camposTexto[0].performTextInput("usuario_invalido")
        // Contraseña inválida
        camposTexto[1].performTextInput("clave_invalida")

        // Clic en botón "Iniciar sesión"
        composeRule.onNodeWithText("Iniciar sesión").performClick()

        // Debe aparecer el mensaje de error
        composeRule.onNodeWithText("Credenciales Invalidas")
            .assertIsDisplayed()
    }

    @Test
    fun login_conCredencialesValidas_navegaAlMenuPrincipal() {
        // Usuario y contraseña válidos según AuthRepository (admin / admin)
        val camposTexto = composeRule.onAllNodes(hasSetTextAction())
        camposTexto[0].performTextInput("admin")
        camposTexto[1].performTextInput("admin")

        // Clic en botón "Iniciar sesión"
        composeRule.onNodeWithText("Iniciar sesión").performClick()

        // En el menú principal debe mostrarse este texto
        composeRule.onNodeWithText("Catálogo Gamer")
            .assertIsDisplayed()
    }
}
