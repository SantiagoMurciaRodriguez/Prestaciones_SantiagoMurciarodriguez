package com.santiagomurciarodriguez.prestaciones.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.santiagomurciarodriguez.prestaciones.viewmodel.PrestacionesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel) {
    val salario = viewModel.salario
    val dias = viewModel.dias
    val recibeAux = viewModel.recibeAuxilio
    val resultado = viewModel.resultado
    val errorSalario = viewModel.errorSalario
    val errorDias = viewModel.errorDias

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Calculadora de Prestaciones", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = salario,
                onValueChange = { viewModel.onSalarioChange(it) },
                label = { Text("Salario mensual (COP)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = errorSalario != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (errorSalario != null) {
                Text(errorSalario, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            OutlinedTextField(
                value = dias,
                onValueChange = { viewModel.onDiasChange(it) },
                label = { Text("Días trabajados (máx 360)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = errorDias != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (errorDias != null) {
                Text(errorDias, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Recibe auxilio de transporte")
                Spacer(modifier = Modifier.width(8.dp))
                Switch(checked = recibeAux, onCheckedChange = { viewModel.onRecibeAuxilioChange(it) })
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { viewModel.calcularPrestaciones() }, modifier = Modifier.weight(1f)) {
                    Text("Calcular")
                }
                OutlinedButton(onClick = { viewModel.limpiarCampos() }, modifier = Modifier.weight(1f)) {
                    Text("Limpiar")
                }
            }

            resultado?.let { r ->
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFEFEFEF), shape = RoundedCornerShape(8.dp))
                    .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Auxilio de transporte: ${viewModel.formatCurrency(r.auxilioTransporte)}")
                    Text("Prima: ${viewModel.formatCurrency(r.prima)}")
                    Text("Cesantías: ${viewModel.formatCurrency(r.cesantias)}")
                    Text("Intereses sobre cesantías: ${viewModel.formatCurrency(r.interesesCesantias)}")
                    Text("Vacaciones: ${viewModel.formatCurrency(r.vacaciones)}")
                    Divider()
                    Text(text = "Total prestaciones: ${viewModel.formatCurrency(r.total)}", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}