package com.santiagomurciarodriguez.prestaciones.model

data class PrestacionesResult(
    val auxilioTransporte: Double,
    val prima: Double,
    val cesantias: Double,
    val interesesCesantias: Double,
    val vacaciones: Double,
    val total: Double
)