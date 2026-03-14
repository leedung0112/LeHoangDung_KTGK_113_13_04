package com.example.lhd_btck_113_14_03

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.lhd_btck_113_14_03.R.id.btnLogout113

class Profile: AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_113)

        val btnLogout = findViewById<Button>(btnLogout113)
        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            Toast.makeText(this,"Da thoat man hinh", Toast.LENGTH_SHORT).show()
        }
    }
}
