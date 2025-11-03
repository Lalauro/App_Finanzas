package com.example.app_finanzas_presencial.data.model

import android.view.Display


/**
 * Enumeracion de categorias de gastos
 *
 * enum class= es un tipo de clase especial que define un conjunto FIJO
 * de valores
 * se usa cuando tenemos opciones limitadas y conocidas de antemano de valores
 *
 * @param displayName -Parámetro que recibe cada valor del enum
 *                      Es el texto que se mostrará al usuario
 */

enum class ExpenseCategory(val displayName: String) {
    FOOD("Alimentación"),
    TRANPORT("Transporte"),
    ENTERTAINMENT("Entretenimiento"),
    BILLS("Servicios"),
    SHOPPING("Compras"),
    HEALTH("Salud"),
    EDUCATION("Educación"),
    TRAVEL("Viajes"),
    OTHER("Otros")
}