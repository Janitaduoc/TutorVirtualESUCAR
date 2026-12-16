package com.example.tutorvirtualesucar.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    mensajeError: String,
    onRegistrar: (String, String, String, String) -> Unit,
    onIniciarSesion: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val modoRegistro = rememberSaveable { mutableStateOf(false) }
    val nombre = rememberSaveable { mutableStateOf("") }
    val correo = rememberSaveable { mutableStateOf("") }
    val contrasena = rememberSaveable { mutableStateOf("") }
    val rol = rememberSaveable { mutableStateOf("") }
    val errorValidacion = rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (modoRegistro.value) "Crear cuenta" else "Iniciar sesión",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(Modifier.height(16.dp))

        if (modoRegistro.value) {
            OutlinedTextField(
                value = nombre.value,
                onValueChange = { nombre.value = it; errorValidacion.value = "" },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
        }

        OutlinedTextField(
            value = correo.value,
            onValueChange = { correo.value = it; errorValidacion.value = "" },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = contrasena.value,
            onValueChange = { contrasena.value = it; errorValidacion.value = "" },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        if (modoRegistro.value) {
            Spacer(Modifier.height(12.dp))
            Text("Elige tu rol")
            Row {
                Button(onClick = { rol.value = "ESTUDIANTE" }) { Text("Estudiante") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { rol.value = "TUTOR" }) { Text("Tutor") }
            }
            Text("Rol elegido: ${rol.value.ifEmpty { "ninguno" }}")
        }

        val error = errorValidacion.value.ifEmpty { mensajeError }
        if (error.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(text = error, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                val validacion = when {
                    modoRegistro.value && nombre.value.isBlank() -> "Escribe tu nombre"
                    !correo.value.contains("@") -> "Correo no válido"
                    contrasena.value.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
                    modoRegistro.value && rol.value.isEmpty() -> "Elige un rol"
                    else -> ""
                }
                errorValidacion.value = validacion
                if (validacion.isEmpty()) {
                    if (modoRegistro.value) {
                        onRegistrar(nombre.value, correo.value, contrasena.value, rol.value)
                    } else {
                        onIniciarSesion(correo.value, contrasena.value)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (modoRegistro.value) "Registrarme" else "Entrar")
        }

        TextButton(onClick = { modoRegistro.value = !modoRegistro.value }) {
            Text(if (modoRegistro.value) "Ya tengo cuenta" else "No tengo cuenta, registrarme")
        }
    }
}

