package com.william.testa


import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.tooling.preview.Preview

import com.william.testa.navigation.MyBottomNavApp
import com.william.testa.ui.theme.TestaTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestaTheme {
                Scaffold(

                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyBottomNavApp(
                        Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}








@Preview()
@Composable
private fun MyBottomPreview() {
    MyBottomNavApp()
}