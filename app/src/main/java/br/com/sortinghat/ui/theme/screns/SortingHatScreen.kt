package br.com.sortinghat.ui.theme.screns


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SortingHatScreen() {
    //Esqueleto da aplicação, sempre vai gerar un Inderpadding - calcula a barra de status, save area dentro da aplicação
    Scaffold(containerColor = Color(0XFF0C0C1E)) { innerPafding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPafding)
        ) {

        }
    }
}

@Preview
@Composable
private fun SortingHatScreenPreview() {
    SortingHatScreen()
}