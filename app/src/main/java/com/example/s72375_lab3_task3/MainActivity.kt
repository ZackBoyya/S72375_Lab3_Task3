package com.example.s72375_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar
import com.example.s72375_lab3_task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Binding object (generated from activity_main.xml)
    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShoutMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout using Data Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        // 1. Text change listener on EditText
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Not used now, but required by interface
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }

            override fun afterTextChanged(s: Editable?) {
                // Not used now
            }
        })

        // 2. Checked change listener on Switch
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        // 3. Checked change listener on CheckBox (Shout Mode)
        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
            isShoutMode = isChecked
            updateGreeting()
        }

        // 4. SeekBar change listener for text size
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                var size = progress.toFloat()
                if (size < 12) {
                    size = 12f
                }
                binding.txtGreeting.textSize = size
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Not used
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Not used
            }
        })
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        if (isGreetingEnabled && currentName.isNotEmpty()) {
            var greeting = "Hello, $currentName!"
            if (isShoutMode) {
                greeting = greeting.uppercase()
            }
            binding.txtGreeting.text = greeting
        } else if (isGreetingEnabled && currentName.isEmpty()) {
            binding.txtGreeting.text = "Please type your name."
        } else {
            binding.txtGreeting.text = ""
        }
    }
}