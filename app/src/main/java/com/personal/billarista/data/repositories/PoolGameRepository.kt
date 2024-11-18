package com.personal.billarista.data.repositories

import com.personal.billarista.domain.model.Ball
import com.personal.billarista.domain.model.PoolPlayer
import com.personal.billarista.domain.usecases.IPoolGameRepository

class PoolGameRepository : IPoolGameRepository {
    private val players = listOf(
        PoolPlayer(id = 1, name = "Jugador 1", haveTurn = true ),
        PoolPlayer(id = 2, name = "Jugador 2"),
        PoolPlayer(id = 2, name = "Jugador 3"),
        PoolPlayer(id = 2, name = "Jugador 4")
    )

    private val balls = (1..15).map {
        Ball(it, it, false)
    }

    override fun getPlayers() = players

    override fun getBalls() = balls

    override fun switchTurn() {
        players.forEach { it.haveTurn = !it.haveTurn }
    }

    override fun getActivePlayer() : PoolPlayer? = players.firstOrNull { it.haveTurn }

}
