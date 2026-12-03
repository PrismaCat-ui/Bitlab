package com.example.bitlab.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.bitlab.domain.BitMath

/** Мозг третьего уровня: A, B, выбранная операция и результат. */
class Level3Controller {
    var a by mutableStateOf(0)
        private set

    var b by mutableStateOf(0)
        private set

    var op by mutableIntStateOf(0)
        private set

    val inputA = NumberInputController(getValue = { a }, onValueChange = { a = it })
    val inputB = NumberInputController(getValue = { b }, onValueChange = { b = it })

    private val names = listOf("AND", "OR", "XOR")
    private val signs = listOf("&", "|", "^")

    val operationName: String get() = names[op]
    val operationSign: String get() = signs[op]

    /** Производное значение: не хранится, пересчитывается при каждом чтении. */
    val result: Int
        get() = when (op) {
            0 -> BitMath.and(a, b)
            1 -> BitMath.or(a, b)
            else -> BitMath.xor(a, b)
        }

    fun selectOp(index: Int) {
        op = index.coerceIn(0, 2)
    }

    fun updateA(value: Int) {
        a = value
        inputA.sync()
    }

    fun updateB(value: Int) {
        b = value
        inputB.sync()
    }

    fun toggleA(index: Int) = updateA(BitMath.toggle(a, index))

    fun toggleB(index: Int) = updateB(BitMath.toggle(b, index))

    fun randomA() = updateA(BitMath.random())

    fun randomB() = updateB(BitMath.random())

    fun swap() {
        val temp = a
        a = b
        b = temp
        inputA.sync()
        inputB.sync()
    }
}
