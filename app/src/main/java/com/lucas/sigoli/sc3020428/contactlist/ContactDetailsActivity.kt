package com.lucas.sigoli.sc3020428.contactlist

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.lucas.sigoli.sc3020428.contactlist.controller.MainController
import com.lucas.sigoli.sc3020428.contactlist.databinding.ActivityContactDetailsBinding
import com.lucas.sigoli.sc3020428.contactlist.databinding.ActivityNewContactBinding
import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts

class ContactDetailsActivity: AppCompatActivity() {

    private lateinit var binding : ActivityContactDetailsBinding
    private val controller : MainController by lazy{
        MainController(this)
    }


    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityContactDetailsBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val contact = intent.getParcelableExtra<Contacts>("contact", Contacts::class.java)

        binding.nomeView.text = "Nome: ${contact?.name}"

        binding.numeroView.text = "Numero: ${contact?.phone}"

        binding.emailView.text = "Email: ${contact?.mail}"

        binding.salvar.setOnClickListener {
            if(contact == null){
                Toast.makeText(this, "Erro ao salvar contato", Toast.LENGTH_LONG)

                return@setOnClickListener
            }

            controller.insertContact(contact)

            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            finish()

        }


    }

}