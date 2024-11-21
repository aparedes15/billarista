package com.personal.billarista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.personal.billarista.data.repositories.PoolGameRepository
import com.personal.billarista.ui.screens.PoolGameScreen
import com.personal.billarista.ui.theme.BillaristaTheme
import com.personal.billarista.ui.viewmodels.PoolGameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BillaristaTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PoolGameScreen(PoolGameViewModel(PoolGameRepository()))
                }
            }
        }
    }
}