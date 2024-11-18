package com.personal.billarista.domain.model

class Ball(number: Int, points: Int, isScored: Boolean) {
    private var _number: Int
    private var _points: Int
    private var _isScored: Boolean

    init {
        _number = number
        _points = points
        _isScored = isScored
    }

    var isScored: Boolean
        get() = _isScored
        set(value) {
            this._isScored = value
        }

    var points: Int
        get() = _points
        set(value) {
            this._points = value
        }

    var number: Int
        get() = _number
        set(value) {
            this._number = value
        }
}