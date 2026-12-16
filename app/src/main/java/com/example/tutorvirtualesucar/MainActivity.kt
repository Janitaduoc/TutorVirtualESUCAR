package com.example.tutorvirtualesucar

import com.example.tutorvirtualesucar.ui.theme.TutorVirtualESUCARTheme
import com.example.tutorvirtualesucar.ui.screens.InicioScreen
import com.example.tutorvirtualesucar.ui.screens.EntregasScreen
import com.example.tutorvirtualesucar.ui.screens.PreguntasScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material3.OutlinedTextField
import androidx.activity.viewModels
import com.example.tutorvirtualesucar.viewmodel.TutorViewModel
import com.example.tutorvirtualesucar.ui.screens.GuiaScreen
import androidx.activity.compose.BackHandler
import com.example.tutorvirtualesucar.ui.screens.LoginScreen

class MainActivity : ComponentActivity() {
    private val tutorViewModel: TutorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TutorVirtualESUCARTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val pantalla = rememberSaveable { mutableStateOf("inicio") }
                    val rolElegido = rememberSaveable { mutableStateOf("") }
                    val esTutor = rolElegido.value == "TUTOR"

                    BackHandler(enabled = pantalla.value != "inicio") {
                        pantalla.value = "inicio"
                    }

                    if (rolElegido.value.isEmpty()) {
                        LoginScreen(
                            mensajeError = tutorViewModel.mensajeAuth,
                            onRegistrar = { nombre, correo, contrasena, rol ->
                                tutorViewModel.registrar(nombre, correo, contrasena, rol) { rolElegido.value = it }
                            },
                            onIniciarSesion = { correo, contrasena ->
                                tutorViewModel.iniciarSesion(correo, contrasena) { rolElegido.value = it }
                            },
                            modifier = Modifier.padding(innerPadding)
                        )

                    } else {
                        if (pantalla.value == "inicio") {
                            InicioScreen(
                                entregas = tutorViewModel.entregas,
                                onVerGuia = { pantalla.value = "guia" },
                                onVerPreguntas = { pantalla.value = "preguntas" },
                                onVerEntregas = { pantalla.value = "entregas" },
                                onVerTema = { pantalla.value = "tema" },
                                modifier = Modifier.padding(innerPadding),
                                clima = tutorViewModel.clima
                            )

                        } else {
                            Column(modifier = Modifier.padding(innerPadding)) {
                                Button(onClick = { pantalla.value = "inicio" }) {
                                    Text("Volver al inicio")
                                }

                                when (pantalla.value) {
                                    "guia" -> GuiaScreen(
                                        etapas = tutorViewModel.etapasDb,
                                        entregas = tutorViewModel.entregas,
                                        onCambiarEstado = tutorViewModel::actualizarEstadoEntrega,
                                        modifier = Modifier.weight(1f)
                                    )
                                    "preguntas" -> PreguntasScreen(
                                        preguntas = tutorViewModel.preguntasFrecuentes,
                                        modifier = Modifier.weight(1f)
                                    )
                                    "entregas" -> if (esTutor) {
                                        EntregasScreen(
                                            entregas = tutorViewModel.entregas,
                                            onMarcarEnDesarrollo = tutorViewModel::marcarEnDesarrollo,
                                            modifier = Modifier.weight(1f)
                                        )
                                    } else {
                                        Text(
                                            text = "Vista de solo lectura: el tutor gestiona las entregas.",
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                    "tema" -> Greeting(name = "Tutor Virtual ESUCAR")
                                    else -> Unit
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaRol(onElegir: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¿Cómo quieres entrar?",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { onElegir("ESTUDIANTE") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Soy estudiante")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { onElegir("TUTOR") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Soy tutor")
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val mostrarGuia = rememberSaveable { mutableStateOf(false) }
    val tema = rememberSaveable { mutableStateOf("") }
    val errorTema = rememberSaveable { mutableStateOf(false) }
    val temaValidado = rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier.padding(24.dp)) {
        Text(
            text = "¡Bienvenido a $name!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Tu apoyo para desarrollar el trabajo de título.",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            mostrarGuia.value = !mostrarGuia.value
        }) {
            Text(
                text = if (mostrarGuia.value) "Ocultar guía"
                else "Ver guía metodológica"
            )
        }

        AnimatedVisibility(visible = mostrarGuia.value) {
            Column {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Planteamiento del problema",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Describe qué problema investigarás, a quién afecta y por qué es importante estudiarlo.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = tema.value,
            onValueChange = {
                tema.value = it
                errorTema.value = false
            },
            label = { Text("Tema del trabajo de título") },
            singleLine = true,
            isError = errorTema.value,
            supportingText = {
                if (errorTema.value) {
                    Text("Escribe el tema de tu trabajo de título")
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            errorTema.value = tema.value.isBlank()
        }) {
            Text("Validar tema")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TutorVirtualESUCARTheme {
        Greeting("Android")
    }
}