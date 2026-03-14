package com.example.lhd_btck_113_14_03

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lhd_btck_113_14_03.ui.theme.LHD_BTCK_113_14_03Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dangnhap_113)

        val edtUsername113 = findViewById<EditText>(R.id.EdtUsername113)
        val  edtPassword113 = findViewById<EditText>(R.id.EdtPassword113)
        val btnLogin113 = findViewById<Button>(R.id.btnLogin113)

        btnLogin113.setOnClickListener {
            val username = edtUsername113.text.toString()
            val password = edtPassword113.text.toString()

            if (username == "Admin" && password == "admin"){
                val intent = Intent(this, Profile::class.java )
                startActivity(intent)
                finish()
                Toast.makeText(this,"Dang nhap thanh cong", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this,"Sai thong tin tk mk",Toast.LENGTH_SHORT).show()
            }
        }
    }
}

