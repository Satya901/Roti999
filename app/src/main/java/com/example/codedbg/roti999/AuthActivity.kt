package com.example.codedbg.roti999

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.codedbg.roti999.adapters.SharedPrefHelper
import com.google.firebase.auth.FirebaseAuth

class AuthActivity: AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var etName: EditText
    private lateinit var etMobile: EditText
    private lateinit var etAddress: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)


        auth = FirebaseAuth.getInstance()
        etName = findViewById(R.id.etName)
        etMobile = findViewById(R.id.etMobile)
        etAddress = findViewById(R.id.etAddress)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPass = findViewById<EditText>(R.id.etPass)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val progress = findViewById<ProgressBar>(R.id.progress)


        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            if (email.isEmpty() || pass.length < 6) {
                Toast.makeText(this, "Enter valid email and password (>=6)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            progress.visibility = View.VISIBLE
            auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
                    progress.visibility = View.GONE
                    if (task.isSuccessful) {
                        btnLogin.visibility = View.VISIBLE
                        btnRegister.visibility = View.INVISIBLE

                        startActivity(Intent(this, MenuActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Login failed: ${task.exception?.localizedMessage}", Toast.LENGTH_LONG).show()
                    }
                }
        }


        btnRegister.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            saveUserProfile()
            if (email.isEmpty() || pass.length < 6) {
                Toast.makeText(this, "Enter valid email and password (>=6)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            progress.visibility = View.VISIBLE
            auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
//                    progress.visibility = View.GONE
                    if (task.isSuccessful) {


                        Toast.makeText(this, "Registered", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, MenuActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Register failed: ${task.exception?.localizedMessage}", Toast.LENGTH_LONG).show()
                    }
                }
        }


    }


    private fun saveUserProfile() {
        val name = etName.text.toString().trim()
        val mobile = etMobile.text.toString().trim()
        val address = etAddress.text.toString().trim()

        if (name.isEmpty() || mobile.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
            return
        }

        SharedPrefHelper.saveUserDetails(this, name, address, mobile)

        Toast.makeText(this, "Profile Saved Successfully", Toast.LENGTH_SHORT).show()
        finish()
    }

}