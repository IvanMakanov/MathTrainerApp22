package com.example.completetask.ui

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.completetask.databinding.ActivityMainBinding
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm: MathViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // первое отображение
        renderState()

        // Кнопка СТАРТ
        binding.btnStart.setOnClickListener {
            vm.generateExample()
            renderState()
        }

        // Кнопка ПРОВЕРКА
        binding.btnCheck.setOnClickListener {
            val input = binding.etAnswer.text.toString().trim()
            vm.checkAnswer(input)
            renderState()
        }

        // Нажатие Done
        binding.etAnswer.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE && vm.isCheckEnabled) {
                binding.btnCheck.performClick()
                true
            } else false
        }

        // Отслеживание текста
        binding.etAnswer.doAfterTextChanged {
            updateCheckEnabledVisual()
        }
    }

    private fun renderState() {
        // Пример + фон
        binding.tvExample.text = vm.currentExampleText
        binding.tvExample.setBackgroundColor(vm.exampleBgColor)

        // Кнопки
        binding.btnStart.isEnabled = vm.isStartEnabled
        binding.btnCheck.isEnabled = vm.isCheckEnabled

        // Поле ввода
        binding.etAnswer.isEnabled = vm.isInputEnabled
        if (!vm.isInputEnabled) binding.etAnswer.clearFocus()

        // Результат
        binding.tvResult.text = vm.resultMessage

        // Статистика
        binding.tvCorrectCount.text = "Верных: ${vm.correctCount}"
        binding.tvWrongCount.text = "Неверных: ${vm.wrongCount}"
        val percentStr = DecimalFormat("#0.00").format(vm.percentCorrect)
        binding.tvPercent.text = "Процент: $percentStr%"

        updateCheckEnabledVisual()
    }

    private fun updateCheckEnabledVisual() {
        // Визуальная подсказка: делаем кнопку проверка активной/неактивной (можно расширить)
        binding.btnCheck.alpha = if (vm.isCheckEnabled) 1.0f else 0.5f
    }
}
