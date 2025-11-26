package com.example.codedbg.roti999
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth


class SplashActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// simple no-layout splash (or setContentView to a layout with logo)

        startActivity(Intent(this, MenuActivity::class.java))
//   if email authantication is required
//        val user = FirebaseAuth.getInstance().currentUser
//        if (user != null) {
//           startActivity(Intent(this, MenuActivity::class.java))
//        } else {
//            startActivity(Intent(this, AuthActivity::class.java))
//        }
        finish()


    }
}