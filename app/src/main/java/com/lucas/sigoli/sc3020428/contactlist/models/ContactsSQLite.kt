package com.lucas.sigoli.sc3020428.contactlist.models

import android.content.ContentValues
import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.database.sqlite.SQLiteDatabase
import android.util.Log
import com.lucas.sigoli.sc3020428.contactlist.R

import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts
import java.sql.SQLException

class ContactsSQLite(context: Context   ): ContactDao {
    companion object{
        private val CONTACT_DB = "contact_list"

        private val CONTACT_TABLE = "contact"

        private val ID = "id"
        private val NAME = "nome"

        private val MAIL = "email"

        private val PHONE = "telefone"

        val CREATE_CONTACT_TABLE =
            "CREATE TABLE IF NOT EXISTS $CONTACT_TABLE (" +
                    "$ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$NAME TEXT NOT NULL, " +
                    "$MAIL TEXT NOT NULL, " +
                    "$PHONE TEXT NOT NULL" +
                    ");"

        val LIST_CONTACTS = "SELECT * FROM ${CONTACT_TABLE}"
        }

    private val contactDb: SQLiteDatabase = context.openOrCreateDatabase(CONTACT_DB, MODE_PRIVATE, null)

    init {
        try{
            contactDb.execSQL(CREATE_CONTACT_TABLE)
        }catch (error: SQLException){
            Log.e(context.getString(R.string.app_name), error.message.toString())
        }

    }


    override fun createContact(contact: Contacts): Long  =
        contactDb.insert(CONTACT_TABLE,null, contact.toContentValues() )


    override fun findContact(id: Int): Contacts? {
        val cursor = contactDb.query(
            CONTACT_TABLE,
            null,
            "$ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )

        cursor.use {
            if (it.moveToFirst()) {
                return Contacts(
                    id = it.getInt(it.getColumnIndexOrThrow(ID)),
                    name = it.getString(it.getColumnIndexOrThrow(NAME)),
                    mail = it.getString(it.getColumnIndexOrThrow(MAIL)),
                    phone = it.getString(it.getColumnIndexOrThrow(PHONE))
                )
            }
        }
        return null
    }


    override fun listContacts(): MutableList<Contacts> {
        val contacts = mutableListOf<Contacts>()

        val cursor = contactDb.query(
            CONTACT_TABLE,
            null,
            null,
            null,
            null,
            null,
            NAME
        )

        cursor.use {
            while (it.moveToNext()) {
                val contact = Contacts(
                    id = it.getInt(it.getColumnIndexOrThrow(ID)),
                    name = it.getString(it.getColumnIndexOrThrow(NAME)),
                    mail = it.getString(it.getColumnIndexOrThrow(MAIL)),
                    phone = it.getString(it.getColumnIndexOrThrow(PHONE))
                )
                contacts.add(contact)
            }
        }

        return contacts
    }


    override fun updateContact(contact: Contacts): Int =
        contactDb.update(
            CONTACT_TABLE,
            contact.toContentValues(),
            "$ID = ?",
            arrayOf(contact.id.toString())
        )

    override fun deleteContact(id: Int): Int =
        contactDb.delete(
            CONTACT_TABLE,
            "$ID = ?",
            arrayOf(id.toString())
        )
    private fun Contacts.toContentValues() = ContentValues().apply {
        put(NAME, name)
        put(MAIL, mail)
        put(PHONE, phone)
    }
}