package com.ugurtansal.contactsappfirebase

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.ugurtansal.contactsappfirebase.entity.Contacts
import com.ugurtansal.contactsappfirebase.ui.theme.ContactsAppFirebaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactsAppFirebaseTheme {
                Page()
            }
        }
    }
}

@Composable
fun Page() {
    // getAllContact()
    //delete()
    //update()
    //search()
    //searchByRange()
    searchByLimit()
}

fun insert() {
    val db = FirebaseDatabase.getInstance()
    val refContacts = db.getReference("contacts")

    val newContact = Contacts("Fatma", 27)
    refContacts.push().setValue(newContact)
}


fun getAllContact() {
    val db = FirebaseDatabase.getInstance()
    val refContacts = db.getReference("contacts")

    refContacts.addValueEventListener(object : ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) {
            for (d in snapshot.children) {
                val contact = d.getValue(Contacts::class.java)

                if (contact != null) {
                    Log.e("Contact Info", "*********************")
                    Log.e("Contact Id", d.key!!)
                    Log.e("Contact Name", contact.contactName!!)
                    Log.e("Contact Age", contact.contactAge.toString())
                }
            }
        }

        override fun onCancelled(error: DatabaseError) {}
    })
}

fun delete() {
    val db = FirebaseDatabase.getInstance()
    val refContact = db.getReference("contacts")

    refContact.child("-OmiYBOANMRSltuLG5O2").removeValue()
}

fun update() {
    val db = FirebaseDatabase.getInstance()
    val refContact = db.getReference("contacts")

    val infos = HashMap<String, Any>()
    infos["contactName"] = "Ahmet updated"
    infos["contactAge"] = 23

    refContact.child("-OmiXtV3In9SBqO70Hma").updateChildren(infos)
}


fun search() {
    val db = FirebaseDatabase.getInstance()
    val refContact = db.getReference("contacts")

    val search = refContact.orderByChild("contactName").equalTo("Ahmet ")

    search.addValueEventListener(object : ValueEventListener{
        override fun onCancelled(error: DatabaseError) {}

        override fun onDataChange(snapshot: DataSnapshot) {
            for (d in snapshot.children) {
                val contact = d.getValue(Contacts::class.java)

                if (contact != null) {
                    Log.e("Contact Info", "*********************")
                    Log.e("Contact Id", d.key!!)
                    Log.e("Contact Name", contact.contactName!!)
                    Log.e("Contact Age", contact.contactAge.toString())
                }
            }
        }
    })
}



fun searchByRange() {
    val db = FirebaseDatabase.getInstance()
    val refContact = db.getReference("contacts")

    val search = refContact.orderByChild("contactAge").startAt(10.0).endAt(25.0)

    search.addValueEventListener(object : ValueEventListener{
        override fun onCancelled(error: DatabaseError) {}

        override fun onDataChange(snapshot: DataSnapshot) {
            for (d in snapshot.children) {
                val contact = d.getValue(Contacts::class.java)

                if (contact != null) {
                    Log.e("Contact Info", "*********************")
                    Log.e("Contact Id", d.key!!)
                    Log.e("Contact Name", contact.contactName!!)
                    Log.e("Contact Age", contact.contactAge.toString())
                }
            }
        }
    })
}


fun searchByLimit() {
    val db = FirebaseDatabase.getInstance()
    val refContact = db.getReference("contacts")

    val search = refContact.limitToFirst(6) //ilk 6 veri
    //val search = refContact.limitToLast(6) //son 6 veri

    search.addValueEventListener(object : ValueEventListener{
        override fun onCancelled(error: DatabaseError) {}

        override fun onDataChange(snapshot: DataSnapshot) {
            for (d in snapshot.children) {
                val contact = d.getValue(Contacts::class.java)

                if (contact != null) {
                    Log.e("Contact Info", "*********************")
                    Log.e("Contact Id", d.key!!)
                    Log.e("Contact Name", contact.contactName!!)
                    Log.e("Contact Age", contact.contactAge.toString())
                }
            }
        }
    })
}