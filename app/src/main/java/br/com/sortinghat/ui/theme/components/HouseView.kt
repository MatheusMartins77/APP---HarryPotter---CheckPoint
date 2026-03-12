package br.com.sortinghat.ui.theme.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import br.com.sortinghat.R
import br.com.sortinghat.models.House

@Composable
fun HouseView(house: House?) {
    val imageRes = house?.imageRes ?: R.drawable.hogwarts_2
    val name = house?.name ?: "Hogwarts"
    Box(modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = name,
                modifier = Modifier.height(200.dp)
            )
            if (house != null) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = house.name,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = house.color
                )
            }
        }
    }
}
@Composable
fun HouseArea(
    house: House?,
    state: SortingState
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state == SortingState.IDLE || state ==
            SortingState.SORTING) {
            SortingHatView(state = state)
        } else {
            HouseView(house = house)
        }
    }
}