package com.lucas.sigoli.sc3020428.contactlist.models

import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts

interface ContactDao {
    fun createContact(contact: Contacts): Long
    fun findContact(id: Int): Contacts?
    fun listContacts(): MutableList<Contacts>
    fun updateContact(contact: Contacts): Int
    fun deleteContact(id: Int) : Int
}