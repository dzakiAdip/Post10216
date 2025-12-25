package com.thoriqdz.post10216

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

private val HasilActivity.tampilJenisKelamin: Any
private val databinding: Any = TODO()

class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding

    class ActivityHasilBinding {

    }

    fun onCreate(savedInstanceState: Bundle?, tampilNama: Any) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val nama = intent.getStringExtra(DATA_NAMA)
        val jenisKelamin = intent.getStringExtra(DATA_KELAMIN)
        val resultSetuju = intent.getBooleanExtra(DATA_SETUJU,false)
        binding.apply {
            tampilNama.text = nama
            tampilJenisKelamin.text = jenisKelamin
            if(jenisKelamin=="Laki-laki"){
                tampilJenisKelamin.setBackgroundColor(Color.GRAY)
            }
            if(jenisKelamin=="Perempuan"){
                tampilJenisKelamin.setBackgroundColor(Color.MAGENTA)
            }
            if(resultSetuju==true){
                tampilSetuju.setText("Data yang diisikan benar")
                tampilSetuju.setBackgroundColor(Color.GREEN)
            }else{
                tampilSetuju.setText("Ada yang salah!")
                tampilSetuju.setBackgroundColor(Color.RED)
            }
        }
    }
    companion object{
        const val DATA_NAMA = "data_nama"
        const val DATA_KELAMIN = "data_kelamin"
        const val DATA_SETUJU = "data_setuju"
    }
}