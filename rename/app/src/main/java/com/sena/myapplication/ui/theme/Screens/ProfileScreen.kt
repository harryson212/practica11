package com.sena.myapplication.ui.theme.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sena.myapplication.ui.theme.Components.AvatarComponent
import com.sena.myapplication.ui.theme.Components.ProfileButtons
import com.sena.myapplication.ui.theme.Sections.FooterSection
import com.sena.myapplication.ui.theme.Sections.HeaderSection
import com.sena.myapplication.ui.theme.Sections.ProfileInfoSection

@Composable
fun ProfileScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF2F2F2)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F2F2))
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            HeaderSection()

            Spacer(modifier = Modifier.height(24.dp))

            AvatarComponent()

            Spacer(modifier = Modifier.height(24.dp))

            ProfileInfoSection()

            Spacer(modifier = Modifier.height(24.dp))

            ProfileButtons()

            Spacer(modifier = Modifier.height(24.dp))

            FooterSection()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewProfileScreen() {
    MaterialTheme {
        ProfileScreen()
    }
}