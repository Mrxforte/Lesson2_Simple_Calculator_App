package com.example.lesson2_simplecalculatorapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewbinding.ViewBinding
import com.example.lesson2_simplecalculatorapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loadLigic()
    }

    private fun loadLigic() {
        binding.actionButton.setOnClickListener {
            var text = binding.userInput.text.toString()
            var num = text.toInt()
            if (num == 15) {
                binding.rightAnswer.visibility = View.VISIBLE
                binding.wrongAnswer.visibility = View.GONE
            } else {
                binding.wrongAnswer.visibility = View.VISIBLE
                binding.rightAnswer.visibility = View.GONE
            }
        }

    }

}