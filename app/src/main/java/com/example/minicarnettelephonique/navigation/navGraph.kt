package com.example.minicarnettelephonique.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.minicarnettelephonique.screens.AddEditContactScreen
import com.example.minicarnettelephonique.screens.ContactListScreen
import com.example.minicarnettelephonique.viewmodel.ContactViewModel

@Composable
fun NavGraph(viewModel: ContactViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.ContactList.route
    ) {
        composable(Screens.ContactList.route) {
            ContactListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(Screens.AddContact.route) {
            AddEditContactScreen(
                navController = navController,
                viewModel = viewModel,
                contact = null
            )
        }

        composable("edit/{contactId}") { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId") ?: ""
            val contact by viewModel.contacts.collectAsState()
            val contactToEdit = contact.find { it.id == contactId }

            AddEditContactScreen(
                navController = navController,
                viewModel = viewModel,
                contact = contactToEdit
            )
        }
    }
}

sealed class Screens(val route: String) {
    object ContactList : Screens("contact_list")
    object AddContact : Screens("add")
}