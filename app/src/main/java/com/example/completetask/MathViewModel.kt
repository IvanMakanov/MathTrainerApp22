package com.example.completetask.ui

import android.graphics.Color
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class MathViewModel : ViewModel() {

    var operandA: Int? = null
        private set
    var operandB: Int? = null
        private set
    var operator: Char? = null
        private set

    var isStartEnabled: Boolean = true
        private set
    var isCheckEnabled: Boolean = false
        private set
    var isInputEnabled: Boolean = false
        private set

    var resultMessage: String = ""
        private set

    var exampleBgColor: Int = Color.WHITE
        private set

    var correctCount: Int = 0
        private set
    var wrongCount: Int = 0
        private set

    val currentExampleText: String
        get() {
            return if (operandA != null && operandB != null && operator != null) {
                "${operandA} $operator ${operandB} = ?"
            } else ""
        }

    val percentCorrect: Double
        get() {
            val total = correctCount + wrongCount
            return if (total > 0) correctCount.toDouble() * 100.0 / total else 0.0
        }

    private var correctAnswer: Int = 0

    fun generateExample() {
        // числа 10..99 по заданию — возьми 10..99
        val a = Random.nextInt(10, 100)
        val b = Random.nextInt(10, 100)
        // случайный оператор из + - * /
        val ops = listOf('+', '-', '*', '/')
        val op = ops.random()

        // если деление — обеспечим целое частное
        if (op == '/') {
            // сделаем a = b * q
            val q = Random.nextInt(1, 10)
            val divisor = Random.nextInt(10, 100)
            operandB = divisor
            operandA = divisor * q
            correctAnswer = q
        } else {
            operandA = a
            operandB = b
            correctAnswer = when (op) {
                '+' -> a + b
                '-' -> a - b
                '*' -> a * b
                else -> 0
            }
        }
        operator = op

        exampleBgColor = Color.WHITE
        resultMessage = ""
        isStartEnabled = false
        isCheckEnabled = true
        isInputEnabled = true
    }

    fun checkAnswer(input: String) {
        val ans = input.toIntOrNull()
        if (ans == null) {
            resultMessage = "Введите число"
            exampleBgColor = Color.YELLOW
            return
        }

        if (ans == correctAnswer) {
            correctCount++
            resultMessage = "Верно!"
            exampleBgColor = Color.GREEN
        } else {
            wrongCount++
            resultMessage = "Неверно. Правильно: $correctAnswer"
            exampleBgColor = Color.RED
        }

        // обновление состояния кнопок
        isStartEnabled = true
        isCheckEnabled = false
        isInputEnabled = false
    }
}
