package com.billiardlines.pro.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.billiardlines.pro.viewmodel.MainViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onRequestOverlay: () -> Unit,
    onRequestNotification: () -> Unit,
    onRequestMediaProjection: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Billiard Lines Pro",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )
        Text("Estado de permisos", color = Color.Gray)

        PermissionRow("Mostrar sobre otras apps", state.hasOverlay, onRequestOverlay)
        PermissionRow("Notificaciones", state.hasNotification, onRequestNotification)
        PermissionRow("Captura de pantalla", state.hasMediaProjection, onRequestMediaProjection)

        Spacer(Modifier.height(16.dp))
        Text("Vista 3D de la mesa", color = Color.White)
        Table3DView()

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { viewModel.startGameAndAnalysis() },
            enabled = state.allPermissionsGranted,
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Iniciar análisis + abrir juego", fontSize = 18.sp)
        }
    }
}

@Composable
fun PermissionRow(label: String, granted: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color.White)
        Text(if (granted) "Concedido" else "Pendiente", color = if (granted) Color.Green else Color.Red)
        if (!granted) {
            Button(onClick = onClick) { Text("Conceder") }
        }
    }
}
