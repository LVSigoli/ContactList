package com.lucas.sigoli.sc3020428.contactlist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.lucas.sigoli.sc3020428.contactlist.R
import com.lucas.sigoli.sc3020428.contactlist.dtos.Contacts

class ContactAdapter(
    context: Context,
    private val contactList: MutableList<Contacts>
) : ArrayAdapter<Contacts>(
    context,
    R.layout.item_contact,
    contactList
) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val contact = contactList[position]

        var itemView = convertView
        val viewHolder: ContactViewHolder

        if (itemView == null) {
            val inflater = LayoutInflater.from(context)
            itemView = inflater.inflate(R.layout.item_contact, parent, false)

            viewHolder = ContactViewHolder(
                itemView.findViewById(R.id.nameTv),
                itemView.findViewById(R.id.emailTv),
                itemView.findViewById(R.id.phoneTv)
            )

            itemView.tag = viewHolder
        } else {
            viewHolder = itemView.tag as ContactViewHolder
        }

        viewHolder.name.text = contact.name
        viewHolder.email.text = contact.mail
        viewHolder.phone.text = contact.phone

        return itemView
    }

    private data class ContactViewHolder(
        val name: TextView,
        val email: TextView,
        val phone: TextView
    )
}