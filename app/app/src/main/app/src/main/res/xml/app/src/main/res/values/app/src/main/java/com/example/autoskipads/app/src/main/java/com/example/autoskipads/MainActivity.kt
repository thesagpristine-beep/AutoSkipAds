package com.example.autoskipads

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(48, 96, 48, 48)

        val text = TextView(this)
        text.text = "Auto Skip Ads\n\nનીચેનું બટન દબાવો, પછી યાદીમાંથી Auto Skip Ads પસંદ કરીને ચાલુ કરો."
        text.textSize = 18f

        val button = Button(this)
        button.text = "Accessibility સેટિંગ ખોલો"
        button.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }

        layout.addView(text)
        layout.addView(button)
        setContentView(layout)
    }
}
