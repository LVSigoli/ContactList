package com.lucas.sigoli.sc3020428.contactlist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lucas.sigoli.sc3020428.contactlist.adapters.ContactAdapter
import com.lucas.sigoli.sc3020428.contactlist.controller.MainController
import com.lucas.sigoli.sc3020428.contactlist.databinding.ActivityMainBinding
import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: ContactAdapter
    private val contacts = mutableListOf<Contacts>()
    private lateinit var  binding: ActivityMainBinding

    private val controller: MainController by lazy{
        MainController(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter = ContactAdapter(this, contacts)

        binding.contactListLv.adapter = adapter

        binding.adicionarContato.setOnClickListener {
            val intent = Intent(this, NewContactActivity::class.java)

            startActivity(intent)
        }

    }

    override fun onResume() {
        super.onResume()

        val listFromDb = controller.listContacts()

        contacts.clear()
        contacts.addAll(listFromDb)

        adapter.notifyDataSetChanged()
    }
}