package com.personal.billarista.domain.usecases

import com.personal.billarista.domain.model.Ball
import com.personal.billarista.domain.model.PoolPlayer

interface IPoolGameRepository {

    fun getPlayers(): List<PoolPlayer>
    fun getBalls(): List<Ball>
    fun switchTurn()
    fun getActivePlayer(): PoolPlayer?
}