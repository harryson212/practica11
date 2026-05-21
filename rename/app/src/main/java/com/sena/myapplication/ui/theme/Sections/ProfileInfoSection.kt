package com.sena.myapplication.ui.theme.Sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileInfoSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(20.dp)
    ) {
        InfoItem("Nombre:", "harry")
        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        InfoItem("Correo:", "harryson23@estudiante.com")
        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        InfoItem("Curso:", "pagina Android")
        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        InfoItem("Estado:", "Activo")
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column(
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color.Gray
        )

        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF081333)
        )
    }
}