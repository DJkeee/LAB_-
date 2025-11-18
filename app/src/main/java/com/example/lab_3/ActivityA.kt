package com.example.lab_3

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityA : AppCompatActivity() {

    private lateinit var btnOpenB: Button
    private lateinit var btnGenerate: Button
    private lateinit var etColor: EditText
    private lateinit var rootLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_a)

        //Запрет скринов
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        //Запрет на погасание экрана из 2 доп пункта
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        initViews()

        // Восстановление состояния
        if (savedInstanceState != null) {
            etColor.setText(savedInstanceState.getString("STATE_COLOR"))
        }

        btnGenerate.setOnClickListener {
            val newColor = ColorHelper.generateRandHexCode()
            etColor.setText(newColor.colorCode)
        }

        btnOpenB.setOnClickListener {
            val colorText = etColor.text.toString()
            //3 доп на валидацию ввода
            if (ColorHelper.isValidHexColor(colorText)) {
                val intent = Intent(this, ActivityB::class.java)
                intent.putExtra("HEX_COLOR", colorText)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Некорректный формат! Используйте #RRGGBB", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun initViews() {
        rootLayout = findViewById(R.id.root_layout_a)
        btnOpenB = findViewById(R.id.btn_open_b)
        btnGenerate = findViewById(R.id.btn_generate_color)
        etColor = findViewById(R.id.et_color_input)
    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("STATE_COLOR", etColor.text.toString())
    }
}