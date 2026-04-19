package com.example.minicarnettelephonique

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.minicarnettelephonique.navigation.NavGraph
import com.example.minicarnettelephonique.ui.theme.MiniCarnetTheme
import com.example.minicarnettelephonique.viewmodel.ContactViewModel
import com.example.minicarnettelephonique.viewmodel.ContactViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MiniCarnetTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent() {
    val context = LocalContext.current
    val application = context.applicationContext as android.app.Application

    val viewModel: ContactViewModel = viewModel(
        factory = ContactViewModelFactory(application)
    )

    NavGraph(viewModel = viewModel)
}