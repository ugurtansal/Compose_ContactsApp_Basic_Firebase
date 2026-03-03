package com.ugurtansal.contactsappfirebase.entity

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Contacts (var contactName: String? = null, var contactAge: Int? = 0){
}