package com.muskan.campusconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth
class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val postBtn = findViewById<CardView>(R.id.cardPostLost)
        val viewBtn = findViewById<CardView>(R.id.cardBrowse)
        val logoutBtn = findViewById<MaterialButton>(R.id.btnLogout)

        postBtn.setOnClickListener {
            startActivity(Intent(this, PostItemActivity::class.java))
        }

        viewBtn.setOnClickListener {
            startActivity(Intent(this, ViewsItemActivity::class.java))
        }

        logoutBtn.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}