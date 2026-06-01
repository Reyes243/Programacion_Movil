package com.example.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Contact(val name: String, val phone: String)

class ContactsActivity : AppCompatActivity() {
    private val contactList = mutableListOf<Contact>()
    private lateinit var adapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contacts)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etName = findViewById<EditText>(R.id.etContactName)
        val etPhone = findViewById<EditText>(R.id.etContactPhone)
        val btnAdd = findViewById<Button>(R.id.btnAddContact)
        val btnClear = findViewById<Button>(R.id.btnClearContacts)
        val rvContacts = findViewById<RecyclerView>(R.id.rvContacts)

        adapter = ContactAdapter(contactList)
        rvContacts.layoutManager = LinearLayoutManager(this)
        rvContacts.adapter = adapter

        btnAdd.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            if (name.isNotEmpty() && phone.isNotEmpty()) {
                contactList.add(Contact(name, phone))
                adapter.notifyItemInserted(contactList.size - 1)
                etName.text.clear()
                etPhone.text.clear()
                Toast.makeText(this, "Contacto agregado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        btnClear.setOnClickListener {
            etName.text.clear()
            etPhone.text.clear()
        }
    }

    class ContactAdapter(private val contacts: List<Contact>) :
        RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

        class ContactViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvName: TextView = view.findViewById(R.id.tvItemName)
            val tvPhone: TextView = view.findViewById(R.id.tvItemPhone)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_contact, parent, false)
            return ContactViewHolder(view)
        }

        override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
            val contact = contacts[position]
            holder.tvName.text = contact.name
            holder.tvPhone.text = contact.phone
        }

        override fun getItemCount() = contacts.size
    }
}
