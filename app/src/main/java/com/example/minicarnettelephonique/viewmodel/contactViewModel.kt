package com.example.minicarnettelephonique.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.minicarnettelephonique.data.ContactsRepository
import com.example.minicarnettelephonique.model.Contact
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel avec Application comme paramètre
 */
class ContactViewModel(application: Application) : ViewModel() {

    private val repository = ContactsRepository(application.applicationContext)

    // Flow des contacts
    val contacts: StateFlow<List<Contact>> = repository.contactsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Ajouter un nouveau contact
    fun addContact(contact: Contact) {
        viewModelScope.launch {
            repository.addContact(contact)
        }
    }

    // Modifier un contact existant
    fun updateContact(updatedContact: Contact) {
        viewModelScope.launch {
            repository.updateContact(updatedContact)
        }
    }

    // Supprimer un contact
    fun deleteContact(contact: Contact) {
        viewModelScope.launch {
            repository.deleteContact(contact)
        }
    }
}

/**
 * Factory pour créer le ViewModel
 */
class ContactViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewModel::class.java)) {
            return ContactViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}