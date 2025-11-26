package com.example.codedbg.roti999

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.codedbg.roti999.adapters.SharedPrefHelper

class ProfileActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etMobile: EditText
    private lateinit var etAddress: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        etName = findViewById(R.id.etName)
        etMobile = findViewById(R.id.etMobile)
        etAddress = findViewById(R.id.etAddress)
        btnSave = findViewById(R.id.btnSave)

        // Load saved values (if exists)
        loadExistingData()

        btnSave.setOnClickListener {

        }
    }

    private fun loadExistingData() {
        etName.setText(SharedPrefHelper.getName(this))
        etMobile.setText(SharedPrefHelper.getMobile(this))
        etAddress.setText(SharedPrefHelper.getAddress(this))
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