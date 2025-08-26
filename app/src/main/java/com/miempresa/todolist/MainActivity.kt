package com.miempresa.milistadetareas2

import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextTask = findViewById<EditText>(R.id.editTextTask)
        val buttonAddTask = findViewById<Button>(R.id.buttonAddTask)
        val taskListLayout = findViewById<LinearLayout>(R.id.taskListLayout)

        buttonAddTask.setOnClickListener {
            val taskText = editTextTask.text.toString().trim()
            if (taskText.isNotEmpty()) {
                val taskView = TextView(this).apply {
                    text = "• $taskText"
                    textSize = 18f
                    setPadding(8, 8, 8, 8)
                }
                taskListLayout.addView(taskView, ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ))
                editTextTask.text.clear()
            }
        }
    }
}