package com.lucas.sigoli.sc3020428.contactlist.dtos

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize


@Parcelize
    data class Contacts(
        val id: Int = 0,
        val name: String = "",
        val phone: String = "",
        val mail: String = "",
    ): Parcelable

