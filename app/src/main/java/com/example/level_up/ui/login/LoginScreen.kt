package com.example.level_up.ui.login

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.level_up.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    navController: NavController,
    vm: LoginViewModel = viewModel()
) {
    val state = vm.uiState

    val colorScheme = darkColorScheme(
        primary = Color(0xFF1E90FF),
        onPrimary = Color.White,
        background = Color.Black,
        surface = Color.Black,
        onSurface = Color.White
    )

    MaterialTheme(
        colorScheme = colorScheme
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Level Up - Login", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Black
                    )
                )
            },
            containerColor = Color.Black
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(Color.Black)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // ---------- ANIMACIÓN DEL LOGO ----------
                var startAnimation by remember { mutableStateOf(false) }

                // Disparamos la animación una sola vez al entrar
                LaunchedEffect(Unit) {
                    startAnimation = true
                }

                val scale by animateFloatAsState(
                    targetValue = if (startAnimation) 1f else 0.6f,
                    animationSpec = tween(
                        durationMillis = 800,
                        easing = FastOutSlowInEasing
                    ),
                    label = ""
                )

                val alpha by animateFloatAsState(
                    targetValue = if (startAnimation) 1f else 0f,
                    animationSpec = tween(
                        durationMillis = 800,
                        easing = LinearEasing
                    ),
                    label = ""
                )

                Image(
                    painter = painterResource(id = R.drawable.level_up_gamer_logo),
                    contentDescription = "Logo Level Up",
                    modifier = Modifier
                        .size(250.dp)
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            alpha = alpha
                        )
                )

                Spacer(modifier = Modifier.height(8.dp))
                // ----------------------------------------

                Text(
                    text = "Inicia sesión",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color(0xFF1E90FF),
                    fontWeight = FontWeight.Bold
                )

                // Usuario
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Usuario",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    OutlinedTextField(
                        value = state.username,
                        onValueChange = vm::onUsernameChange,
                        label = { Text("Nombre de usuario", color = Color.White) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF1E90FF),
                            unfocusedBorderColor = Color.White,
                            cursorColor = Color.White,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        )
                    )
                }

                // Contraseña
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Contraseña",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    OutlinedTextField(
                        value = state.password,
                        onValueChange = vm::onPasswordChange,
                        label = { Text("Contraseña", color = Color.White) },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation('•'),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF1E90FF),
                            unfocusedBorderColor = Color.White,
                            cursorColor = Color.White,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        )
                    )
                }

                // Error
                state.error?.let { msg ->
                    Text(
                        text = msg,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botón login
                Button(
                    onClick = {
                        vm.submit { user ->
                            navController.navigate("DrawerMenu/$user") {
                                popUpTo("login") { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    },
                    enabled = !state.isLoading,
                    modifier = Modifier.fillMaxWidth(0.7f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E90FF),
                        contentColor = Color.White
                    )
                ) {
                    Text(if (state.isLoading) "Validando..." else "Iniciar sesión")
                }

                // Botón nuevo usuario
                TextButton(
                    onClick = { navController.navigate("register") }
                ) {
                    Text(
                        text = "Nuevo usuario",
                        color = Color(0xFF1E90FF)
                    )
                }
            }
        }
    }
}
