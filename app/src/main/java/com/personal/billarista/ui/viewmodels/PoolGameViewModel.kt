package com.personal.billarista.ui.viewmodels

import androidx.lifecycle.ViewModel

import com.personal.billarista.domain.model.Ball
import com.personal.billarista.domain.model.PoolPlayer
import com.personal.billarista.domain.usecases.IPoolGameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PoolGameViewModel(repository: IPoolGameRepository) : ViewModel() {

    private val _players = MutableStateFlow(emptyList<PoolPlayer>())
    val players = _players.asStateFlow()

    private val _balls = MutableStateFlow(emptyList<Ball>())
    val balls = _balls.asStateFlow()

    private var _activePlayer : Int = 0

    init {
        changeCounterValue(repository.getPlayers(), repository.getBalls())
    }

    private fun changeCounterValue(players: List<PoolPlayer>, balls: List<Ball>) {
        _players.value = players
        _balls.value = balls
    }

    fun onUpdateScore(points: Int) {
        _players.update { currentPlayers ->
            currentPlayers.map { player ->
                if (player.id == _activePlayer) player.copy(score = player.score + points) else player
            }
        }
    }

    fun onSwitchTurn() {
        _players.update { currentPlayers ->
            currentPlayers.map { player ->
                player.copy(haveTurn = !player.haveTurn)
            }
        }
        _activePlayer =_players.value.first { player-> player.haveTurn }.id
    }
}