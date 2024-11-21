package com.personal.billarista.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

import com.personal.billarista.domain.model.Ball
import com.personal.billarista.domain.model.PoolPlayer
import com.personal.billarista.domain.usecases.IPoolGameRepository

class PoolGameViewModel(private val repository: IPoolGameRepository): ViewModel()  {

    private val _players = MutableLiveData<List<PoolPlayer>>(repository.getPlayers())
    val players: LiveData<List<PoolPlayer>> = _players

    private val _balls = MutableLiveData<List<Ball>>(repository.getBalls())
    val balls: LiveData<List<Ball>> = _balls

    private val _playerTwo = MutableLiveData<PoolPlayer>(PoolPlayer(
        id = 1,
        name = "Jugador 2",
        haveTurn = false
    ))
    val playerTwo: LiveData<PoolPlayer> = _playerTwo

    private val _playerOne = MutableLiveData<PoolPlayer?>(PoolPlayer(
        id = 0,
        name = "Jugador 1",
        haveTurn = true
    ))
    val playerOne: MutableLiveData<PoolPlayer?> = _playerOne

    private val _activePlayer = MutableLiveData(1)
    val activePlayer: LiveData<Int> = _activePlayer

    fun updateScore(ballId: Int) {
        //val activePlayer = repository.getActivePlayer()
        val ball = _balls.value?.find { it.number == ballId }

        if (ball != null && !ball.isScored) {

            ball.isScored = true

            _activePlayer.value = _activePlayer.value?.plus(1)
            val player = _playerOne.value
            player?.score = player?.score?.plus(ball.number)!!

            _playerOne.value = player

            if(_activePlayer.value == 1) {
                _playerOne.value?.score?.plus(ball.number)
            }
            else{
                _playerTwo.value?.score?.plus(ball.number)
            }

//            activePlayer.score += ball.number
//            _players.value = _players.value?.toMutableList()?.apply {
//                this[activePlayer.id].score += ball.number
//            }
//
//            _balls.value = _balls.value // Notificar cambio
//            _players.value = _players.value // Notificar cambio
        }
    }

    fun switchTurn() {
        repository.switchTurn()
        _players.value = _players.value // Notificar cambio
    }
}