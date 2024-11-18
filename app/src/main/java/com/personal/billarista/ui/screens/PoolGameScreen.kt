package com.personal.billarista.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import com.personal.billarista.R
import com.personal.billarista.ui.viewmodels.PoolGameViewModel

@Composable
fun PoolGameScreen(viewModel: PoolGameViewModel){
    val players by viewModel.players.observeAsState(emptyList())
    val balls by viewModel.balls.observeAsState(emptyList())

}

private fun getBallImageResource(ballNumber: Int): Int {
    return when (ballNumber) {
        1 -> R.drawable.bola1
        2 -> R.drawable.bola2
        3 -> R.drawable.bola3
        4 -> R.drawable.bola4
        5 -> R.drawable.bola5
        6 -> R.drawable.bola6
        7 -> R.drawable.bola7
        8 -> R.drawable.bola8
        9 -> R.drawable.bola9
        10 -> R.drawable.bola10
        11 -> R.drawable.bola11
        12 -> R.drawable.bola12
        13 -> R.drawable.bola13
        14 -> R.drawable.bola14
        15 -> R.drawable.bola15
        else -> R.drawable.bola0
    }
}
