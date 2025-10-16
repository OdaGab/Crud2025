package com.odair.crud

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.odair.crud.data.Contact

class MainActivity : AppCompatActivity() {

    private val contactViewModel: ContactViewModel by viewModels {
        ContactViewModelFactory((application as ContactsApplication).repository)
    }

    private val addEditContactActivityLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { data ->
                val id = data.getIntExtra(AddEditContactActivity.EXTRA_ID, -1)
                val name = data.getStringExtra(AddEditContactActivity.EXTRA_NAME)
                val phone = data.getStringExtra(AddEditContactActivity.EXTRA_PHONE)

                if (name != null && phone != null) {
                    if (id == -1) { // New contact
                        val contact = Contact(name = name, phone = phone)
                        contactViewModel.insert(contact)
                    } else { // Existing contact
                        val contact = Contact(id = id, name = name, phone = phone)
                        contactViewModel.update(contact)
                    }
                } else {
                    Toast.makeText(applicationContext, "Contact not saved, name or phone are empty.", Toast.LENGTH_LONG).show()
                }
            }
        } else {
            Toast.makeText(applicationContext, "Contact not saved, operation canceled.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val adapter = ContactListAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter.onEditClick = { contact ->
            val intent = Intent(this@MainActivity, AddEditContactActivity::class.java).apply {
                putExtra(AddEditContactActivity.EXTRA_ID, contact.id)
                putExtra(AddEditContactActivity.EXTRA_NAME, contact.name)
                putExtra(AddEditContactActivity.EXTRA_PHONE, contact.phone)
            }
            addEditContactActivityLauncher.launch(intent)
        }

        adapter.onDeleteClick = { contact ->
            contactViewModel.delete(contact)
        }

        contactViewModel.allContacts.observe(this) { contacts ->
            contacts?.let { adapter.submitList(it) }
        }

        val fab = findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener { 
            val intent = Intent(this@MainActivity, AddEditContactActivity::class.java)
            addEditContactActivityLauncher.launch(intent)
        }
    }
}