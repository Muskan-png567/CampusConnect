package com.muskan.campusconnect

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.button.MaterialButton
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

class PostItemActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var storage: FirebaseStorage
    private var imageUri: Uri? = null

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            imageUri = uri
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_item)

        db = FirebaseFirestore.getInstance()
        storage = FirebaseStorage.getInstance()

        val itemName = findViewById<TextInputEditText>(R.id.etItemName)
        val itemDesc = findViewById<TextInputEditText>(R.id.etDescription)
        val itemLocation = findViewById<TextInputEditText>(R.id.etLocation)
        val itemContact = findViewById<TextInputEditText>(R.id.etContact)
        val submitBtn = findViewById<MaterialButton>(R.id.btnSubmit)
        val selectImgBtn = findViewById<MaterialButton>(R.id.btnSelectImage)

        selectImgBtn.setOnClickListener {
            imagePicker.launch("image/*")
        }

        submitBtn.setOnClickListener {

            val name = itemName.text.toString().trim()
            val desc = itemDesc.text.toString().trim()
            val location = itemLocation.text.toString().trim()
            val contact = itemContact.text.toString().trim()

            if (name.isEmpty() || desc.isEmpty() || location.isEmpty() || contact.isEmpty() || imageUri == null) {
                Toast.makeText(this, "Fill all fields + select image", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val ref = storage.reference.child("images/${System.currentTimeMillis()}.jpg")

            ref.putFile(imageUri!!)
                .continueWithTask { task ->
                    if (!task.isSuccessful) throw task.exception!!
                    ref.downloadUrl
                }
                .addOnSuccessListener { uri ->

                    val item = hashMapOf(
                        "name" to name,
                        "description" to desc,
                        "location" to location,
                        "contact" to contact,
                        "imageUrl" to uri.toString()
                    )

                    db.collection("LostItems")
                        .add(item)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Posted Successfully", Toast.LENGTH_SHORT).show()
                            finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(this, "Failed to save data", Toast.LENGTH_SHORT).show()
                        }
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Image upload failed", Toast.LENGTH_SHORT).show()
                }
        }
    }
}