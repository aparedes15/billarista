package com.personal.billarista.domain.model

class PoolPlayer(
    id: Int,
    name: String,
    score: Int = 0,
    balls: ArrayList<Ball> = ArrayList<Ball>(),
    haveTurn: Boolean = false) {
    private var _id: Int
    private var _name: String
    private var _score: Int
    private var _balls: ArrayList<Ball>
    private var _haveTurn: Boolean;

    var balls : ArrayList<Ball>
        get() = this._balls
        set(value) {
            this._balls = value
        }

    var score: Int
        get() = _score
        set(value) {
            this._score = value
        }

    var haveTurn: Boolean
        get() = _haveTurn
        set(value) {
            this._haveTurn = value
        }

    var name: String
        get() = _name
        set(value) {
            this._name = value
        }

    val id: Int
        get() = _id

    init {
        _id = id
        _name = name
        _score = score
        _balls = balls
        _haveTurn = haveTurn
    }

    fun scoreBall(ballIndex: Int) {
        val ball = balls[ballIndex]
        if (!ball.isScored) {
            score = score.plus(ball.points)
            Ball(ball.number, ball.points, true)
                .let { balls.set(ballIndex, it) }
            balls[ballIndex].let { balls.add(it) }
        }
    }

    fun setBall(ball: Ball) {
        this._balls.add(ball)
    }
}