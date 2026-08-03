package com.miguelloaiza.miformacionctma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.miguelloaiza.miformacionctma.domain.ActividadFormativa
import com.miguelloaiza.miformacionctma.domain.Prioridad
import com.miguelloaiza.miformacionctma.rules.actividadesUrgentes
import com.miguelloaiza.miformacionctma.rules.promedioProgreso
import com.miguelloaiza.miformacionctma.ui.theme.MiFormacionCTMATheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MiFormacionCTMATheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {

    val actividades = listOf(

        ActividadFormativa(
            id = 1,
            titulo = "Kotlin básico",
            descripcion = "Curso",
            progreso = 100,
            diasRestantes = -2,
            prioridad = Prioridad.ALTA
        ),

        ActividadFormativa(
            id = 2,
            titulo = "Android Studio",
            descripcion = "Instalación",
            progreso = 70,
            diasRestantes = 1,
            prioridad = Prioridad.MEDIA
        ),

        ActividadFormativa(
            id = 3,
            titulo = "Jetpack Compose",
            descripcion = null,
            progreso = 20,
            diasRestantes = 5,
            prioridad = Prioridad.BAJA
        )

    )

    val promedio = promedioProgreso(actividades)
    val urgentes = actividadesUrgentes(actividades)
    val completadas = actividades.count { it.progreso == 100 }

    Text(
        text = """
            Mi Formación CTMA
            
            Total de actividades: ${actividades.size}
            
            Promedio de progreso: ${"%.1f".format(promedio)}%
            
            Actividades urgentes: ${urgentes.size}
            
            Actividades completadas: $completadas
        """.trimIndent(),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiFormacionCTMATheme {
        Greeting()
    }
}