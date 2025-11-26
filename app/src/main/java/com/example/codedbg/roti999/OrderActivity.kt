package com.example.codedbg.roti999
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.codedbg.roti999.adapters.SharedPrefHelper
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*

class OrderActivity : AppCompatActivity() {

    private lateinit var tvPrathaName: TextView
    private lateinit var tvPrathaPrice: TextView
    private lateinit var etQuantity: EditText
    private lateinit var etAddress: EditText
    private lateinit var btnPlaceOrder: Button

    private lateinit var tvUserName: TextView
    private lateinit var tvUserMobile: TextView
    private lateinit var tvUserAddress: TextView
    private lateinit var btnEditProfile: Button
//    val  = findViewById<TextView>(R.id.tvUserMobile)
//    val tvUserAddress = findViewById<TextView>(R.id.tvUserAddress)
//    val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        tvPrathaName = findViewById(R.id.tvPrathaName)
        tvPrathaPrice = findViewById(R.id.tvPrathaPrice)
        etQuantity = findViewById(R.id.etQuantity)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        tvUserName = findViewById(R.id.tvUserName)
        tvUserMobile = findViewById(R.id.tvUserMobile)
        tvUserAddress = findViewById(R.id.tvUserAddress)
        btnEditProfile = findViewById(R.id.btnEditProfile)

        tvUserName.text = "Name: " + SharedPrefHelper.getName(this)
        tvUserMobile.text = "Mobile: " + SharedPrefHelper.getMobile(this)
        tvUserAddress.text = "Address: " + SharedPrefHelper.getAddress(this)

        val prathaName = intent.getStringExtra("prathaName")
        val prathaPrice = intent.getDoubleExtra("prathaPrice", 0.0)

        if (prathaName != null) {
            tvPrathaName.text = prathaName
            tvPrathaPrice.text = "₹%.2f".format(prathaPrice)
        } else {
            // If no pratha passed, optionally show user's orders (not implemented here) or finish
        }


        btnPlaceOrder.setOnClickListener {
            placeOrder(prathaName, prathaPrice)
        }



        btnEditProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        tvUserName = findViewById(R.id.tvUserName)
        tvUserMobile = findViewById(R.id.tvUserMobile)
        tvUserAddress = findViewById(R.id.tvUserAddress)
        btnEditProfile = findViewById(R.id.btnEditProfile)
        tvUserName.text = "Name: " + SharedPrefHelper.getName(this)
        tvUserMobile.text = "Mobile: " + SharedPrefHelper.getMobile(this)
        tvUserAddress.text = "Address: " + SharedPrefHelper.getAddress(this)
    }

    private fun placeOrder(prathaName: String?, prathaPrice: Double) {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            return
        }

        val quantityText = etQuantity.text.toString().trim()



        val   address = SharedPrefHelper.getAddress(this)

        val mobile = SharedPrefHelper.getMobile(this)
        val name =  SharedPrefHelper.getName(this)

        if (name.isEmpty() || address.isEmpty() || mobile.isEmpty()  ) {
            Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
//            return
        }

        if (quantityText.isEmpty() ) {
            Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
            return
        }

        val quantity = quantityText.toInt()
        val totalPrice = quantity * prathaPrice

        // 🔥 Auto-generate current date & time
        val now = Date()

        val dateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
        val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

        val orderDate = dateFormat.format(now)
        val orderTime = timeFormat.format(now)

        val orderData = hashMapOf(
            "userId" to userId,
            "prathaName" to prathaName,
            "prathaPrice" to prathaPrice,
            "quantity" to quantity,
            "totalPrice" to totalPrice,
            "address" to address,
            "orderDate" to orderDate,
            "orderTime" to orderTime,
            "mobile" to mobile,
            "name" to name,
            "timestamp" to Timestamp.now() // server timestamp
        )

        db.collection("orders")
            .add(orderData)
            .addOnSuccessListener {
                Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}