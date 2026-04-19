package com.example.minicarnettelephonique.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.minicarnettelephonique.model.Contact
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "contacts_store")

class ContactsRepository(private val context: Context) {

    private val gson = Gson()
    private val CONTACTS_KEY = stringPreferencesKey("contacts_list")

    val contactsFlow: Flow<List<Contact>> = context.dataStore.data
        .map { preferences ->
            val contactsJson = preferences[CONTACTS_KEY] ?: "[]"
            val type = object : TypeToken<List<Contact>>() {}.type
            gson.fromJson(contactsJson, type) ?: emptyList()
        }

    private suspend fun getContacts(): List<Contact> {
        val preferences = context.dataStore.data.first()
        val contactsJson = preferences[CONTACTS_KEY] ?: "[]"
        val type = object : TypeToken<List<Contact>>() {}.type
        return gson.fromJson(contactsJson, type) ?: emptyList()
    }

    private suspend fun saveContacts(contacts: List<Contact>) {
        context.dataStore.edit { preferences ->
            val contactsJson = gson.toJson(contacts)
            preferences[CONTACTS_KEY] = contactsJson
        }
    }

    suspend fun addContact(contact: Contact) {
        val currentContacts = getContacts()
        val updatedContacts = currentContacts.toMutableList().apply {
            add(contact)
        }
        saveContacts(updatedContacts)
    }

    suspend fun updateContact(updatedContact: Contact) {
        val currentContacts = getContacts()
        val updatedContacts = currentContacts.map { contact ->
            if (contact.id == updatedContact.id) updatedContact else contact
        }
        saveContacts(updatedContacts)
    }

    suspend fun deleteContact(contactToDelete: Contact) {
        val currentContacts = getContacts()
        val updatedContacts = currentContacts.filter { it.id != contactToDelete.id }
        saveContacts(updatedContacts)
    }
}