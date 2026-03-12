package br.com.sortinghat.ui.theme.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.sortinghat.R

enum class SortingState{
    IDLE,
    SORTING,
    Result
}

@Composable
fun SortingButton(

    state : SortingState,
    onPressed: () -> Unit

){
    val text = when(state) {
        SortingState.IDLE -> "Descobrir minha casa"
        SortingState.SORTING -> "Pensando ..."
        SortingState.Result -> "Sua casa foi escolhida"
    }

    ElevatedButton(
        onClick = onPressed,
        enabled = state == SortingState.IDLE,
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 40.dp),
        //Pega as configurações desse botão e quero mudar a cor do Container, conteudo.
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color( 0xFF504037),
            contentColor = Color.White,
            disabledContainerColor =
                Color(0xFF504037).copy(alpha = 0.6F),
            disabledContentColor = Color.White.copy(alpha = 0.6F)
        )
    ) {
        Row ( verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center){
            Image(
                painter = painterResource(R.drawable.icone_chapeu_seletor),
                contentDescription = "Botão chapéu seletor",
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier.height(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(text)
        }

    }
}

@Preview
@Composable
private fun SortingButtonSortingPreview(){
    SortingButton(SortingState.SORTING) {}
}

@Preview
@Composable
private fun SortingButtonIdlePreview(){
    SortingButton(SortingState.IDLE) {}
}

@Preview
@Composable
private fun SortingButtonResultPreview(){
    SortingButton(SortingState.Result) {}
}

