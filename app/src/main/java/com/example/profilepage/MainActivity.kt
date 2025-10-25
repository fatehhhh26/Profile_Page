package com.example.profilepage

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter
    private lateinit var fabAdd: FloatingActionButton
    private val contactList = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Main Activity"

        recyclerView = findViewById(R.id.recyclerViewContacts)
        fabAdd = findViewById(R.id.fabAdd)

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ContactAdapter(contactList,
            onEdit = { contact -> editContact(contact) },
            onDelete = { contact -> deleteContact(contact) }
        )
        recyclerView.adapter = adapter

        // Load sample data
        loadSampleData()

        // FAB click listener
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditContactActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            R.id.action_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun loadSampleData() {
        contactList.clear()
        contactList.addAll(listOf(
            Contact(1, "John Doe", "john@email.com", "081234567890"),
            Contact(2, "Jane Smith", "jane@email.com", "082345678901"),
            Contact(3, "Bob Wilson", "bob@email.com", "083456789012")
        ))
        adapter.notifyDataSetChanged()
    }

    private fun editContact(contact: Contact) {
        val intent = Intent(this, AddEditContactActivity::class.java)
        intent.putExtra("CONTACT_ID", contact.id)
        intent.putExtra("CONTACT_NAME", contact.name)
        intent.putExtra("CONTACT_EMAIL", contact.email)
        intent.putExtra("CONTACT_PHONE", contact.phone)
        startActivity(intent)
    }

    private fun deleteContact(contact: Contact) {
        contactList.remove(contact)
        adapter.notifyDataSetChanged()
    }

    private fun logout() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}

// Data class for Contact
data class Contact(
    val id: Int,
    var name: String,
    var email: String,
    var phone: String
)