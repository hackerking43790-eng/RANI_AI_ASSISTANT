
package com.rani.aiassistant

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)

        val title = TextView(this)
        title.text = "RANI AI ASSISTANT"
        title.textSize = 28f
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your Personal Smart Voice Assistant"
        subtitle.textSize = 18f
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "Start Voice Assistant"

        button.setOnClickListener {
            subtitle.text = "RANI is ready!"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
