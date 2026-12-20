package com.assistant.app
package com.assistant.app

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "AI Assistant is Running!"
        text.textSize = 24f
        text.setPadding(30, 50, 30, 50)

        setContentView(text)
    }
}
