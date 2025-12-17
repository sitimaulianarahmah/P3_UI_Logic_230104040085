package com.example.p3mp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Pastikan nama file XML adalah activity_main.xml

        // Inisialisasi view berdasarkan ID di XML
        val edtName = findViewById<EditText>(R.id.edtName)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        // Aksi ketika tombol submit diklik
        btnSubmit.setOnClickListener {
            val name = edtName.text.toString().trim()

            if (name.isEmpty()) {
                edtName.error = "Nama tidak boleh kosong!"
                edtName.requestFocus()
                return@setOnClickListener
            }

            // Tampilkan hasil pada TextView
            txtResult.text = "Halo, $name! Selamat datang di Praktikum 3"

            // Tampilkan pesan Toast
            Toast.makeText(this, "Input diterima", Toast.LENGTH_SHORT).show()
        }
    }
}