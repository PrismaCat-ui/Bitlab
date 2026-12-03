package com.example.bitlab.ui.theme

/**
 * Визуальный слой: все строки UI в одном месте.
 * Компоненты и экраны читают текст отсюда, не содержат литералов.
 */
object Strings {

    // Бренд
    const val AppName = "BITLAB"
    const val AppTagline = "конструктор битов"

    // Вкладки уровней
    val Tabs = listOf("1 · Биты", "2 · Сдвиги", "3 · Логика")

    // Общие действия
    const val Reset = "Сброс"
    const val Random = "Случайное"
    const val Not = "NOT"
    const val RandomChip = "◆ случайное"
    const val SwapChip = "⇄ поменять A и B"
    const val Swap = "⇄"

    // ValueDisplay
    const val ValueTitle = "ЗНАЧЕНИЕ"
    const val Live = "LIVE"
    const val Bin = "BIN"

    fun unsigned(hexOrDec: String) = "без знака: $hexOrDec"
    fun byteLabel(i: Int) = "B$i"

    // BitGrid / подсказки
    const val BitHint = "bit 0 — справа внизу"
    fun onesCount(count: Int) = "Единиц: $count/32"

    // NumberField
    const val NumberFieldLabel = "DEC / 0x... / 0b..."
    const val NumberFieldError = "Введите число: 13, 0xFF, 0b1101 или -1"
    fun numberFieldOk(value: String) = "✓ $value"
    fun numberFieldLabel(name: String) = "DEC / 0x / 0b для $name"

    // Level 1
    const val Level1BitsTitle = "ПОЛЕ БИТОВ"
    const val Level1BitsHint = "нажми на квадрат — бит переключится"
    const val Level1GridTitle = "32 РАЗРЯДА · 4 БАЙТА"

    // Level 2
    const val Level2BitsTitle = "ПОЛЕ БИТОВ"
    const val Level2BitsHint = "бит 0 — справа внизу"
    const val Level2GridTitle = "32 БИТА"
    const val ShiftTitle = "СДВИГ"
    const val ShiftStep = "Шаг"
    const val ShiftLeft = "влево"
    const val ShiftArithRight = "арифм."
    const val ShiftLogicRight = "логич."
    const val ShiftExplanation = ">> сохраняет знак, >>> заполняет нулями"
    const val ShiftMinus = "−"
    const val ShiftPlus = "+"
    const val InputTitle = "ВВОД ЧИСЛА"
    val Presets = listOf("13", "0xFF", "0b1010", "-1", "4294967295")

    // Level 3
    const val OperationTitle = "ОПЕРАЦИЯ"
    val Operations = listOf("AND", "OR", "XOR")
    fun operationHint(sign: String) = "A $sign B  →  результат пересчитывается автоматически"
    fun numberTitle(name: String) = "ЧИСЛО $name"
    fun resultTitle(name: String) = "РЕЗУЛЬТАТ · $name"
    fun resultDec(value: Int) = "DEC $value"
    const val ResultReadOnly = "Ряд результата доступен только для чтения"
}