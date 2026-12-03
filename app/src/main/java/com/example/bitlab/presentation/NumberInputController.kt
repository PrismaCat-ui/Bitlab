package com.example.bitlab.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.bitlab.domain.BitMath

/**
 * Логика текстового поля ввода. Визуал (NumberField) только показывает
 * text и parsed и пересылает события onTextChange / onFocusChange.
 */
class NumberInputController(
    private val getValue: () -> Int,
    private val onValueChange: (Int) -> Unit
) {
    var text by mutableStateOf("0")
        private set

    var focused by mutableStateOf(false)
        private set

    /** null, если строку нельзя превратить в 32-битное слово. */
    val parsed: Int?
        get() = BitMath.parse(text)

    fun onTextChange(newText: String) {
        text = newText
        BitMath.parse(newText)?.let(onValueChange)
    }

    fun onFocusChange(hasFocus: Boolean) {
        focused = hasFocus
        if (!hasFocus) sync()
    }

    /** Перезаписать текст числом, если пользователь сейчас не печатает. */
    fun sync() {
        if (!focused) text = getValue().toString()
    }
}
