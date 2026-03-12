package br.com.sortinghat.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import br.com.sortinghat.R

@Composable
fun HogwardsHeader(){
    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment =  Alignment.CenterHorizontally
    ) {
        HogwardsLogo()
        Text(
            text = "É O CHÁPEU SELETOR",
            fontSize = 18.sp,
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.cinzel_black))

        )
    }

}

@Preview
@Composable
private fun HogwardsHeaderPreview(){

}
