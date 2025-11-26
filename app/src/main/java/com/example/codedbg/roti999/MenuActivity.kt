package com.example.codedbg.roti999

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.codedbg.roti999.adapters.PrathaAdapter
import com.example.codedbg.roti999.adapters.SharedPrefHelper
import com.example.codedbg.roti999.models.Pratha
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MenuActivity: AppCompatActivity() {
    private val db = FirebaseFirestore.getInstance()
    private val prathaList = mutableListOf<Pratha>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)


        val rv = findViewById<RecyclerView>(R.id.rvPrathas)
        rv.layoutManager = LinearLayoutManager(this)
        val adapter = PrathaAdapter(prathaList) { pratha ->
            val i = Intent(this, OrderActivity::class.java)
            i.putExtra("prathaId", pratha.id)
            i.putExtra("prathaName", pratha.name)
            i.putExtra("prathaPrice", pratha.price)
            startActivity(i)
        }
rv.adapter = adapter


// load prathas from Firestore; if collection empty, seed sample items
db.collection("prathas").get()
.addOnSuccessListener { snap ->
    if (snap.isEmpty) {
        seedPrathas { loadPrathas(adapter) }
    } else {
        loadPrathas(adapter)
    }
}
.addOnFailureListener { e ->
    Toast.makeText(this, "Failed to load: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
}
}


private fun loadPrathas(adapter: PrathaAdapter) {
    db.collection("prathas").get().addOnSuccessListener { snap ->
        prathaList.clear()
        for (doc in snap.documents) {
            val p = doc.toObject(Pratha::class.java)
            p?.id = doc.id
            if (p != null) prathaList.add(p)
        }
        adapter.notifyDataSetChanged()
    }
}


    private fun isProfileIncomplete(): Boolean {
        val name = SharedPrefHelper.getName(this)
        val mobile = SharedPrefHelper.getMobile(this)
        val address = SharedPrefHelper.getAddress(this)

        return name.isEmpty() || mobile.isEmpty() || address.isEmpty()
    }
    private fun seedPrathas(onDone: () -> Unit) {
    val list = listOf(
        Pratha(name = "Aloo Pratha", description = "Spiced mashed potato inside crisp griddle-cooked flatbread.", price = 60.0),
        Pratha(name = "Paneer Pratha", description = "Grated paneer with mild spices, delicious and filling.", price = 80.0),
        Pratha(name = "Masala Pratha", description = "Mixed vegetable & spice stuffing for a tangy kick.", price = 70.0)
    )
    val batch = db.batch()
    for (p in list) {
        val ref = db.collection("prathas").document()
        batch.set(ref, p)
    }
    batch.commit().addOnSuccessListener { onDone() }.addOnFailureListener { onDone() }
}


override fun onCreateOptionsMenu(menu: Menu?): Boolean {
    menuInflater.inflate(R.menu.menu_main, menu)
    return true
}




override fun onOptionsItemSelected(item: MenuItem): Boolean {
    return when(item.itemId) {
        R.id.action_orders -> {

//            if (isProfileIncomplete()) {
//                // Go to profile setup screen
//                val intent = Intent(this, ProfileActivity::class.java)
//                startActivity(intent)
//                finish()
//            } else {
//                // Go to home/menu screen
//                val intent = Intent(this, MenuActivity::class.java)
//                startActivity(intent)
//                finish()
//            }

// launch orders list - for brevity we go to OrderActivity with no pratha (show orders)
            val i = Intent(this, OrderActivity::class.java)
            startActivity(i)
            true
        }
        R.id.action_logout -> {
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
            true
        }
        else -> super.onOptionsItemSelected(item)
    }
}



}