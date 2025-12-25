package com.thoriqdz.post10216

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.thoriqdz.post10216.HasilActivity.Companion.DATA_KELAMIN
import com.thoriqdz.post10216.HasilActivity.Companion.DATA_NAMA
import com.thoriqdz.post10216.HasilActivity.Companion.DATA_SETUJU
import com.thoriqdz.post10216.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    interface ActivityMainBinding {

        val root: Any
    }

    private var jenisKelamin = ""
    private var tampilSetuju = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.
        class MainActivity : AppCompatActivity() {

            // Use the auto-generated binding class
            private lateinit var binding: ActivityMainBinding

            private var jenisKelamin = ""
            private var tampilSetuju = true

            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)

                // Correctly inflate the binding
                binding = ActivityMainBinding.inflate(layoutInflater)
                setContentView(binding.root)

                binding.apply {
                    btnSubmit.setOnClickListener {
                        val nama = isinama.text.toString()

                        // Determine gender selection
                        if (rdb1.isChecked) {
                            jenisKelamin = "Laki-laki"
                        } else if (rdb2.isChecked) {
                            jenisKelamin = "Perempuan"
                        }

                        // isChecked is a property, no parentheses needed
                        tampilSetuju = checkAgree.isChecked

                        val intent = Intent(this@MainActivity, HasilActivity::class.java).apply {
                            putExtra(DATA_NAMA, nama)
                            putExtra(DATA_KELAMIN, jenisKelamin)
                            putExtra(DATA_SETUJU, tampilSetuju)
                        }
                        startActivity(intent)
                    }
                }
            }
        }inflate(layoutInflater)
        setContentView(binding.root)
        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString()
                if (rdb1.isChecked) {
                    jenisKelamin = "Laki-laki"
                }
                if (rdb2.isChecked) {
                    jenisKelamin = "Perempuan"
                }
                tampilSetuju = checkAgree.isChecked()
                val intent = Intent(this@MainActivity,HasilActivity::class.java)
                    .putExtra(DATA_NAMA,nama)
                    .putExtra(DATA_KELAMIN,jenisKelamin)
                    .putExtra(DATA_SETUJU,tampilSetuju)
                startActivity(intent)
            }
        }
    }
}