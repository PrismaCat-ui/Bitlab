package com.example.bitlab.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.bitlab.domain.BitMath

/** Мозг второго уровня: число, шаг сдвига и состояние поля ввода. */
class Level2Controller {
    var value by mutableStateOf(0)
        private set

    var shift by mutableIntStateOf(1)
        private set

    val input = NumberInputController(
        getValue = { value },
        onValueChange = { value = it }
    )

    fun onBitClick(index: Int) = updateValue(BitMath.toggle(value, index))

    fun updateValue(newValue: Int) {
        value = newValue
        input.sync()
    }

    fun changeShift(delta: Int) {
        shift = (shift + delta).coerceIn(0, 31)
    }

    fun updateShift(step: Int) {
        shift = step.coerceIn(0, 31)
    }

    fun shiftLeft() = updateValue(BitMath.shl(value, shift))

    fun shiftArithmeticRight() = updateValue(BitMath.shr(value, shift))

    fun shiftLogicalRight() = updateValue(BitMath.ushr(value, shift))

    fun applyPreset(text: String) {
        BitMath.parse(text)?.let(::updateValue)
    }
}
