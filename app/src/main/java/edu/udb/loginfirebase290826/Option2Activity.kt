package edu.udb.loginfirebase290826

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Option2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this).apply {
            text = "Esta es la Opción 2"
            textSize = 22f
            setPadding(48, 48, 48, 48)
        }
        setContentView(textView)
        supportActionBar?.title = "Opción 2"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}