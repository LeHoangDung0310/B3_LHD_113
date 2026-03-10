package com.example.bai3maytinh

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai3)

        // Khởi tạo các view với hậu tố 113
        val edtA113 = findViewById<EditText>(R.id.edtA113)
        val edtB113 = findViewById<EditText>(R.id.edtB113)
        val btnCong113 = findViewById<Button>(R.id.btnCong113)
        val tvKetQua113 = findViewById<TextView>(R.id.tvKetQua113)

        btnCong113.setOnClickListener {
            val strA = edtA113.text.toString()
            val strB = edtB113.text.toString()

            if (strA.isNotEmpty() && strB.isNotEmpty()) {
                val numA = strA.toDouble()
                val numB = strB.toDouble()
                val sum = numA + numB

                // Hiển thị kết quả
                tvKetQua113.text = "Kết quả: $sum"
            } else {
                tvKetQua113.text = "Vui lòng nhập đầy đủ số A và B"
            }
        }
    }
}