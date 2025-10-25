package com.example.profilepage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEditContactActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnSave: Button

    private var isEditMode = false
    private var contactId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_contact)

        etName = findViewById(R.id.etContactName)
        etEmail = findViewById(R.id.etContactEmail)
        etPhone = findViewById(R.id.etContactPhone)
        btnSave = findViewById(R.id.btnSave)

        // Check if editing existing contact
        intent?.let {
            contactId = it.getIntExtra("CONTACT_ID", -1)
            if (contactId != -1) {
                isEditMode = true
                supportActionBar?.title = "Edit Contact"

                etName.setText(it.getStringExtra("CONTACT_NAME"))
                etEmail.setText(it.getStringExtra("CONTACT_EMAIL"))
                etPhone.setText(it.getStringExtra("CONTACT_PHONE"))
            } else {
                supportActionBar?.title = "Add Contact"
            }
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        btnSave.setOnClickListener {
            saveContact()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    private fun saveContact() {
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val phone = etPhone.text.toString()

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // In real app, save to database
        val message = if (isEditMode) "Contact updated" else "Contact added"
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        finish()
    }
}