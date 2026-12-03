package com.example.bitlab.domain

import kotlin.random.Random

/**
 * Вся работа с битами — только Int.
 * Ни List<Boolean>, ни массивов, ни Boolean-флагов для каждого разряда.
 */
object BitMath {

    /** Прочитать бит i: (value shr i) and 1 */
    fun bit(value: Int, index: Int): Int = (value shr index) and 1

    /** Переключить бит i: value xor (1 shl i) */
    fun toggle(value: Int, index: Int): Int = value xor (1 shl index)

    /** Все побитовые операции приложения собраны здесь. */
    fun not(value: Int): Int = value.inv()

    fun shl(value: Int, shift: Int): Int = value shl shift

    fun shr(value: Int, shift: Int): Int = value shr shift

    fun ushr(value: Int, shift: Int): Int = value ushr shift

    fun and(a: Int, b: Int): Int = a and b

    fun or(a: Int, b: Int): Int = a or b

    fun xor(a: Int, b: Int): Int = a xor b

    fun countOnes(value: Int): Int = value.countOneBits()

    /** 0x0000000D */
    fun hex(value: Int): String =
        "0x" + value.toUInt().toString(16).uppercase().padStart(8, '0')

    /** Восемь бит одного байта: byteIndex 3 = старший байт, 0 = младший. */
    fun byteBits(value: Int, byteIndex: Int): String =
        ((value ushr (byteIndex * 8)) and 0xFF).toString(2).padStart(8, '0')

    /** 00000000 00000000 00000000 00001101 */
    fun binary(value: Int): String = (3 downTo 0).joinToString(" ") { byteBits(value, it) }

    /** Значение без знака — подсказка для отрицательных чисел. */
    fun unsigned(value: Int): String = value.toUInt().toString()

    /**
     * Разбор ввода: 13, 0x0000000D, 0b1101, -1, 4294967295.
     * Возвращает null, если строку нельзя превратить в 32-битное слово.
     */
    fun parse(text: String): Int? {
        val raw = text.trim().replace("_", "")
        if (raw.isEmpty()) return null
        val lower = raw.lowercase()
        return when {
            lower.startsWith("0x") -> lower
                .removePrefix("0x")
                .trimStart('0')
                .ifEmpty { "0" }
                .toUIntOrNull(16)
                ?.toInt()

            lower.startsWith("0b") -> lower
                .removePrefix("0b")
                .trimStart('0')
                .ifEmpty { "0" }
                .toUIntOrNull(2)
                ?.toInt()

            else -> raw.toLongOrNull()?.let { n ->
                if (n in Int.MIN_VALUE.toLong()..0xFFFFFFFFL) n.toInt() else null
            }
        }
    }

    /** Случайное 32-битное слово (биты 31..0). */
    fun random(): Int = Random.nextBits(32)
}
