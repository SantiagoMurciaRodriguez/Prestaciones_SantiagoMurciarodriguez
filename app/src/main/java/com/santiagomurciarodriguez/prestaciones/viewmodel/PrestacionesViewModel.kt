package com.santiagomurciarodriguez.prestaciones.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.santiagomurciarodriguez.prestaciones.model.PrestacionesResult
import java.text.NumberFormat
import java.util.*
import kotlin.math.round

class PrestacionesViewModel : ViewModel() {

    var salario by mutableStateOf("")
        private set

    var dias by mutableStateOf("")
        private set

    var recibeAuxilio by mutableStateOf(true)
        private set

    var errorSalario by mutableStateOf<String?>(null)
        private set

    var errorDias by mutableStateOf<String?>(null)
        private set

    var resultado by mutableStateOf<PrestacionesResult?>(null)
        private set

    // Constantes (ajusta SMLMV/AUXILIO si cambia)
    private val SMLMV = 1_300_000.0
    private val AUXILIO_TRANSPORTE = 162_000.0
    private val DIAS_ANIO = 360.0

    fun onSalarioChange(value: String) {
        salario = value
        if (value.isNotBlank()) errorSalario = null
    }

    fun onDiasChange(value: String) {
        dias = value
        if (value.isNotBlank()) errorDias = null
    }

    fun onRecibeAuxilioChange(value: Boolean) {
        recibeAuxilio = value
    }

    fun limpiarCampos() {
        salario = ""
        dias = ""
        recibeAuxilio = true
        errorSalario = null
        errorDias = null
        resultado = null
    }

    fun calcularPrestaciones() {
        val salarioVal = salario.replace(",", ".").toDoubleOrNull()
        val diasVal = dias.toDoubleOrNull()

        errorSalario = if (salarioVal == null || salarioVal <= 0.0) "Ingrese un salario válido (> 0)" else null
        errorDias = if (diasVal == null || diasVal <= 0.0 || diasVal > DIAS_ANIO) "Ingrese días entre 1 y 360" else null

        if (errorSalario != null || errorDias != null) {
            resultado = null
            return
        }

        val aplicaAuxilioPorSalario = salarioVal!! <= 2 * SMLMV
        val auxilioMensual = if (recibeAuxilio && aplicaAuxilioPorSalario) AUXILIO_TRANSPORTE else 0.0

        val factor = diasVal!! / DIAS_ANIO

        val auxilioProporcional = auxilioMensual * factor
        val prima = (salarioVal + auxilioMensual) * factor
        val cesantias = salarioVal * factor
        val interesesCesantias = salarioVal * 0.12 * factor
        val vacaciones = salarioVal * (15.0 / 30.0) * factor

        val total = auxilioProporcional + prima + cesantias + interesesCesantias + vacaciones

        resultado = PrestacionesResult(
            auxilioTransporte = roundTwo(auxilioProporcional),
            prima = roundTwo(prima),
            cesantias = roundTwo(cesantias),
            interesesCesantias = roundTwo(interesesCesantias),
            vacaciones = roundTwo(vacaciones),
            total = roundTwo(total)
        )
    }

    private fun roundTwo(value: Double): Double {
        return round(value * 100.0) / 100.0
    }

    // Formato COP (UI)
    fun formatCurrency(value: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        return format.format(value)
    }
}