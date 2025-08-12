package com.syipa.firebaserealtimeexample.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Contacts(
    var id: String? = null,
    val name: String? = null,
    val phoneNumber: String? = null
) : Parcelable