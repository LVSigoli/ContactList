package com.lucas.sigoli.sc3020428.contactlist.controller

import android.content.Context
import com.lucas.sigoli.sc3020428.contactlist.MainActivity
import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts
import com.lucas.sigoli.sc3020428.contactlist.models.ContactDao
import com.lucas.sigoli.sc3020428.contactlist.models.ContactsSQLite

class MainController(context: Context) {
    private  val contactDao: ContactDao = ContactsSQLite(context)

    fun insertContact(contact: Contacts) = contactDao.createContact(contact)

    fun listContacts() = contactDao.listContacts()
}