package com.personal.billarista.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.personal.billarista.R
import com.personal.billarista.domain.model.Ball
import com.personal.billarista.ui.viewmodels.PoolGameViewModel

@Composable
fun PoolGameScreen(viewModel: PoolGameViewModel) {
    Surface(
        Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        val players by viewModel.players.collectAsStateWithLifecycle()
        Row {
            Player(
                Modifier
                    .fillMaxSize()
                    .weight(4f),
                players[0].name,
                players[0].score,
                players[0].balls,
                players[0].haveTurn,
                onPlayerClick = {
                    if (!players[0].haveTurn) viewModel.onSwitchTurn()
                }
            )
            CentralPanel(
                Modifier
                    .fillMaxSize()
                    .weight(5f), viewModel
            )
            Player(
                Modifier
                    .fillMaxSize()
                    .weight(4f),
                players[1].name,
                players[1].score,
                players[1].balls,
                players[1].haveTurn,
                onPlayerClick = {
                    if (!players[1].haveTurn) viewModel.onSwitchTurn()
                }
            )
        }
    }
}

@Composable
fun CentralPanel(modifier: Modifier, viewModel: PoolGameViewModel) {
    Column(modifier) {
        ScoreSelection(viewModel)
        ShoppingCart()
        PrincipalCommands()
    }
}

@Composable
fun ScoreSelection(viewModel: PoolGameViewModel) {
    val balls by viewModel.balls.collectAsStateWithLifecycle()

    LazyVerticalGrid(
        modifier = Modifier.padding(top = 35.dp),
        columns = GridCells.Fixed(4),
        contentPadding = PaddingValues(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        items(balls) { ball ->
            IconButton(
                onClick = {
                    viewModel.onUpdateScore(
                        ball.number
                    )
                },
                modifier = Modifier.size(60.dp),
            ) {
                Image(
                    painter = painterResource(id = getBallImageResource(ball.number)),
                    contentDescription = "Bola ${ball.number}",
                    modifier = Modifier
                        .aspectRatio(16f / 9f)
                )
            }
        }
    }
}

@Composable
fun ShoppingCart() {
    Text("Tienda")
}

@Composable
fun PrincipalCommands() {
    Text("Controles")
}

@Composable
fun Player(
    modifier: Modifier,
    name: String,
    score: Int,
    balls: ArrayList<Ball>,
    haveTurn: Boolean,
    onPlayerClick: () -> Unit,
) {

    val selectedBoxModifier = modifier
        .fillMaxWidth()
        .fillMaxHeight()
        .padding(5.dp)
        .clip(
            RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = 20.dp,
                bottomEnd = 20.dp
            )
        )
        .border(
            5.dp,
            Color(0xFFFFA500),
            RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = 20.dp,
                bottomEnd = 20.dp
            )
        )
        .background(Color(red = 1f, green = 1f, blue = 1f, alpha = 1f))
    val unSelectedBoxModifier = modifier
        .fillMaxWidth()
        .fillMaxHeight()
        .padding(5.dp)
        .border(
        5.dp,
        Color(0xFF030303),
        RoundedCornerShape(
            topStart = 20.dp,
            topEnd = 20.dp,
            bottomStart = 20.dp,
            bottomEnd = 20.dp
        )
    )

    val currentModifier = if (haveTurn)selectedBoxModifier  else unSelectedBoxModifier

    Surface(modifier = currentModifier, onClick = onPlayerClick) {
        Column(modifier.padding(vertical = 10.dp)) {
            Text(
                modifier = Modifier
                    .weight(1f)
                    .align(Alignment.CenterHorizontally),
                fontSize = 35.sp,
                textAlign = TextAlign.Center,
                text = name
            )
            HorizontalDivider()
            Text(
                modifier = Modifier
                    .weight(2f)
                    .align(Alignment.CenterHorizontally),
                text = "$score",
                textAlign = TextAlign.Center,
                fontSize = 140.sp,
                textDecoration = TextDecoration.None,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Normal,
            )
            HorizontalDivider()
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                contentPadding = PaddingValues(2.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                items(balls) { ball ->
                    Image(
                        painter = painterResource(id = getBallImageResource(ball.number)),
                        contentDescription = "Bola ${ball.number}",
                        modifier = Modifier
                            .aspectRatio(16f / 9f)
                    )
                }
            }
        }

    }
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
