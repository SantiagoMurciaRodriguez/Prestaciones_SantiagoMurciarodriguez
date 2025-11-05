package com.santiagomurciarodriguez.prestaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.santiagomurciarodriguez.prestaciones.ui.PrestacionesScreen
import com.santiagomurciarodriguez.prestaciones.ui.theme.PrestacionesTheme
import com.santiagomurciarodriguez.prestaciones.viewmodel.PrestacionesViewModel

class MainActivity : ComponentActivity() {
    private val vm: PrestacionesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrestacionesTheme {
                PrestacionesScreen(viewModel = vm)
            }
        }
    }
}