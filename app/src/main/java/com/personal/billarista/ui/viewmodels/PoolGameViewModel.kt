package com.personal.billarista.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.personal.billarista.domain.model.Ball
import com.personal.billarista.domain.model.PoolPlayer
import com.personal.billarista.domain.usecases.IPoolGameRepository

class PoolGameViewModel(private val repository: IPoolGameRepository): ViewModel()  {

    private val _players = MutableLiveData(repository.getPlayers())
    val players: LiveData<List<PoolPlayer>> = _players

    private val _balls = MutableLiveData(repository.getBalls())
    val balls: LiveData<List<Ball>> = _balls

    fun selectBall(ballId: Int) {
        val activePlayer = repository.getActivePlayer()
        val ball = _balls.value?.find { it.number == ballId }

        if (ball != null && activePlayer != null && !ball.isScored) {
            ball.isScored = true
            activePlayer.score += ball.number
            _balls.value = _balls.value // Notificar cambio
            _players.value = _players.value // Notificar cambio
        }
    }

    fun switchTurn() {
        repository.switchTurn()
        _players.value = _players.value // Notificar cambio
    }
}