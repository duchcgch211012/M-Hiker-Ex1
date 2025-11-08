package com.example.lab1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.lab1.databinding.ActivityMainBinding
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- DI CHUYỂN CÁC DÒNG CODE CÀI ĐẶT RA ĐÂY ---
        // 1. Kích hoạt Toolbar
        val toolbar = binding.toolbar
        setSupportActionBar(toolbar)

        // 2. Đặt giá trị ban đầu cho TextView kết quả
        binding.tvResult.text = getString(R.string.result_label_formatted, "0")
        // ---------------------------------------------

        // Gán sự kiện OnClick cho các nút
        binding.btnAdd.setOnClickListener { performCalculation("+") }
        binding.btnSubtract.setOnClickListener { performCalculation("-") }
        binding.btnMultiply.setOnClickListener { performCalculation("*") }
        binding.btnDivide.setOnClickListener { performCalculation("/") }
    }

    private fun performCalculation(operator: String) {
        // Hàm này bây giờ chỉ chứa logic tính toán, rất sạch sẽ
        val numAStr = binding.inputA.text.toString()
        val numBStr = binding.inputB.text.toString()

        if (numAStr.isEmpty() || numBStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_empty_input), Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val numA = numAStr.toDouble()
            val numB = numBStr.toDouble()
            var resultValue: Double? = null

            if (operator == "/" && numB == 0.0) {
                Toast.makeText(this, getString(R.string.error_division_by_zero), Toast.LENGTH_SHORT).show()
                return
            }

            when (operator) {
                "+" -> resultValue = numA + numB
                "-" -> resultValue = numA - numB
                "*" -> resultValue = numA * numB
                "/" -> resultValue = numA / numB
            }

            binding.tvResult.text = getString(R.string.result_label_formatted, resultValue.toString())

        } catch (e: NumberFormatException) {
            Toast.makeText(this, getString(R.string.error_invalid_number), Toast.LENGTH_SHORT).show()
        }
    }
}
