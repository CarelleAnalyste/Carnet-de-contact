package com.example.minicarnettelephonique.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun DeleteConfirmationDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    contactName: String
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(text = "Supprimer le contact") },
        text = {
            Text(text = "Êtes-vous sûr de vouloir supprimer $contactName ? Cette action est irréversible.")
        },
        confirmButton = {
            TextButton(onClick = onConfirmation) {
                Text("Supprimer")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text("Annuler")
            }
        }
    )
}