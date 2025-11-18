package com.example.lab_3

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ActivityB : AppCompatActivity() {

    private lateinit var buttonC: Button
    private lateinit var rootLayout: LinearLayout
    private var currentBackgroundColorHex: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_b)

        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)

        buttonC = findViewById(R.id.button_open_c)
        rootLayout = findViewById(R.id.root_layout_b)

        if (savedInstanceState != null) {
            currentBackgroundColorHex = savedInstanceState.getString("BG_COLOR")
        } else {
            currentBackgroundColorHex = intent.getStringExtra("HEX_COLOR")
        }

        currentBackgroundColorHex?.let {
            val colorInt = ColorHelper.toAndroidColorInt(HexColor(it))
            rootLayout.setBackgroundColor(colorInt)
        }

        buttonC.text = "Open ActivityC"
        buttonC.setOnClickListener {
            val intent = Intent(this, ActivityC::class.java)
            startActivity(intent)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("BG_COLOR", currentBackgroundColorHex)
    }
}