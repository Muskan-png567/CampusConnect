package com.muskan.campusconnect

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class ViewsItemActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var itemList: ArrayList<Item>
    private lateinit var adapter: ItemAdapter
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_items)

        recyclerView = findViewById(R.id.recyclerItems)
        recyclerView.layoutManager = LinearLayoutManager(this)

        itemList = ArrayList()
        adapter = ItemAdapter(itemList)
        recyclerView.adapter = adapter

        db = FirebaseFirestore.getInstance()

        db.collection("LostItems")
            .get()
            .addOnSuccessListener { result ->
                itemList.clear()
                for (doc in result) {
                    val item = doc.toObject(Item::class.java)
                    itemList.add(item)
                }
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load data", Toast.LENGTH_SHORT).show()
            }
    }
}