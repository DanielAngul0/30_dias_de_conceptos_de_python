package com.example.a30dasdeconceptosdepython.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

// Definición de la data class Concepto
data class Concepto(
    // Cambia el tipo de dato a Int para el recurso de imagen, título y descripción
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int
)