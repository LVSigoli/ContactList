package com.lucas.sigoli.sc3020428.contactlist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lucas.sigoli.sc3020428.contactlist.controller.MainController
import com.lucas.sigoli.sc3020428.contactlist.databinding.ActivityNewContactBinding
import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts

class NewContactActivity: AppCompatActivity() {

    private lateinit var  binding: ActivityNewContactBinding

    private  val controller: MainController by lazy {
        MainController(this)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNewContactBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.continuar.setOnClickListener {
            val contact: Contacts = createContact()

             Intent( "DETAILS" ).let {
                it.putExtra("contact", contact)
                startActivity(it)
            }

        }

    }

    private fun createContact(): Contacts{
        val name = binding.nome.text.toString()
        val phone = binding.numero.text.toString()
        val mail = binding.email.text.toString()

        return Contacts(name = name, phone = phone, mail = mail)
    }

}