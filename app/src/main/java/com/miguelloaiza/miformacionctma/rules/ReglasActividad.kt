package com.miguelloaiza.miformacionctma.rules

import com.miguelloaiza.miformacionctma.domain.*

fun validarActividad(
    titulo: String,
    progreso: Int
): List<String> {

    val errores = mutableListOf<String>()

    if (titulo.isBlank()) {
        errores.add("El título es obligatorio")
    }

    if (progreso !in 0..100) {
        errores.add("El progreso debe estar entre 0 y 100")
    }

    return errores
}

fun estadoActividad(
    progreso: Int,
    diasRestantes: Int
): EstadoActividad {

    return when {

        progreso == 100 ->
            EstadoActividad.COMPLETADA

        diasRestantes < 0 ->
            EstadoActividad.VENCIDA

        progreso > 0 ->
            EstadoActividad.EN_PROCESO

        else ->
            EstadoActividad.PENDIENTE
    }
}

fun actividadesUrgentes(
    lista: List<ActividadFormativa>
): List<ActividadFormativa> {

    return lista.filter {

        it.progreso < 100 &&
                it.diasRestantes <= 2

    }
}

fun promedioProgreso(
    lista: List<ActividadFormativa>
): Double {

    if (lista.isEmpty()) {
        return 0.0
    }

    return lista.map { it.progreso }.average()
}

fun buscarPorTitulo(
    lista: List<ActividadFormativa>,
    texto: String
): List<ActividadFormativa> {

    return lista.filter {

        it.titulo
            .trim()
            .contains(texto.trim(), ignoreCase = true)

    }
}