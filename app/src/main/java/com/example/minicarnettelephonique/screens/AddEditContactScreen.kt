@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.minicarnettelephonique.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.minicarnettelephonique.components.DeleteConfirmationDialog
import com.example.minicarnettelephonique.model.Contact
import com.example.minicarnettelephonique.viewmodel.ContactViewModel
import java.util.regex.Pattern

@Composable
fun AddEditContactScreen(
    navController: NavController,
    viewModel: ContactViewModel,
    contact: Contact?
) {
    var prenom by remember { mutableStateOf(contact?.prenom ?: "") }
    var nom by remember { mutableStateOf(contact?.nom ?: "") }
    var email by remember { mutableStateOf(contact?.email ?: "") }
    var tel by remember { mutableStateOf(contact?.telephone ?: "") }
    var ent by remember { mutableStateOf(contact?.entreprise ?: "") }
    var poste by remember { mutableStateOf(contact?.poste ?: "") }
    var notes by remember { mutableStateOf(contact?.notes ?: "") }

    var nomError by remember { mutableStateOf(false) }
    var telError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val emailPattern = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$",
        Pattern.CASE_INSENSITIVE
    )

    fun validateFields(): Boolean {
        nomError = nom.isBlank()
        telError = tel.isBlank()
        emailError = email.isNotBlank() && !emailPattern.matcher(email).matches()
        return !nomError && !telError && !emailError
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (contact == null) "Nouveau contact" else "Modifier contact")
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    if (contact != null) {
                        IconButton(
                            onClick = { showDeleteDialog = true }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Supprimer",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Formulaire
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = prenom,
                        onValueChange = { prenom = it },
                        label = { Text("Prénom") },
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = nom,
                        onValueChange = { nom = it },
                        label = { Text("Nom *") },
                        modifier = Modifier.weight(1f),
                        isError = nomError,
                        supportingText = {
                            if (nomError) {
                                Text("Ce champ est obligatoire")
                            }
                        }
                    )
                }

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = emailError,
                    supportingText = {
                        if (emailError) {
                            Text("Email invalide")
                        }
                    }
                )

                OutlinedTextField(
                    value = tel,
                    onValueChange = { newValue ->
                        // Filtrer pour n'accepter que les chiffres
                        tel = newValue.filter { it.isDigit() }
                    },
                    label = { Text("Téléphone *") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = telError,
                    supportingText = {
                        if (telError) {
                            Text("Ce champ est obligatoire")
                        }
                    }
                )

                OutlinedTextField(
                    value = ent,
                    onValueChange = { ent = it },
                    label = { Text("Entreprise") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = poste,
                    onValueChange = { poste = it },
                    label = { Text("Poste") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = false,
                    minLines = 3,
                    maxLines = 5
                )
            }

            // Boutons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Annuler")
                }

                Button(
                    onClick = {
                        if (validateFields()) {
                            if (contact == null) {
                                viewModel.addContact(
                                    Contact(
                                        prenom = prenom,
                                        nom = nom,
                                        email = email,
                                        telephone = tel,
                                        entreprise = ent,
                                        poste = poste,
                                        notes = notes
                                    )
                                )
                            } else {
                                viewModel.updateContact(
                                    contact.copy(
                                        prenom = prenom,
                                        nom = nom,
                                        email = email,
                                        telephone = tel,
                                        entreprise = ent,
                                        poste = poste,
                                        notes = notes
                                    )
                                )
                            }
                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Enregistrer")
                }
            }
        }

        // Dialogue de suppression
        if (showDeleteDialog && contact != null) {
            DeleteConfirmationDialog(
                onDismissRequest = { showDeleteDialog = false },
                onConfirmation = {
                    viewModel.deleteContact(contact)
                    navController.popBackStack()
                },
                contactName = "${contact.prenom} ${contact.nom}"
            )
        }
    }
}