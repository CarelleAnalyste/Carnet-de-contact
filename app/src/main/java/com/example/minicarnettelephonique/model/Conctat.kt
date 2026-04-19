package com.example.minicarnettelephonique.model

import java.util.UUID

/**
 * Modèle représentant un contact téléphonique
 */
data class Contact(
    val id: String = UUID.randomUUID().toString(),
    var prenom: String = "",
    var nom: String = "",
    var email: String = "",
    var telephone: String = "",
    var entreprise: String = "",
    var poste: String = "",
    var notes: String = ""
)
