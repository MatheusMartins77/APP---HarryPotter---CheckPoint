package br.com.sortinghat.ui.theme.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import br.com.sortinghat.R

@Composable
fun HogwardsLogo(){
    Text(
        text = "HarryPotter",
        style = TextStyle(
            fontSize = 96.sp,
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.harryp__))
        )
    )

}

@Preview
@Composable
private fun HogwardsLogoPreview (){

}