package com.personal.billarista.domain.model

data class PoolPlayer(
    val id: Int,
    val name: String,
    var score: Int = 0,
    val balls: ArrayList<Ball> = ArrayList<Ball>(),
    var haveTurn: Boolean = false) {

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
        this.balls.add(ball)
    }
}