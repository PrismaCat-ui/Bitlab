package com.example.bitlab.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.bitlab.domain.BitMath

/** Мозг первого уровня: ровно одно состояние — 32-битное слово. */
class Level1Controller {
    var value by mutableStateOf(0)
        private set

    fun onBitClick(index: Int) {
        value = BitMath.toggle(value, index)
    }

    fun reset() {
        value = 0
    }

    fun randomize() {
        value = BitMath.random()
    }

    fun invert() {
        value = BitMath.not(value)
    }

    fun countOnes(): Int = BitMath.countOnes(value)
}
