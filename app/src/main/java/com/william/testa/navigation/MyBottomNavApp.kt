package com.william.testa.navigation

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.william.testa.ui.theme.darkgreen30
import com.william.testa.ui.theme.mycolor20
import com.william.testa.ui.theme.screens.Chat
import com.william.testa.ui.theme.screens.Home
import com.william.testa.ui.theme.screens.PaymentCard
import com.william.testa.ui.theme.screens.Profile


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable

fun MyBottomNavApp() {
    val navigationController = rememberNavController()
    val context = LocalContext.current.applicationContext
    val selected = remember {
        mutableStateOf(Icons.Default.Home)
    }
    Scaffold(
        bottomBar = {
        BottomAppBar(containerColor = darkgreen30) {
            IconButton(
                onClick = {
                    selected.value = Icons.Default.Home
                    navigationController.navigate(ROUT_HOME) {
                        popUpTo(0)
                    }
                }, modifier = Modifier.weight(1f)
            ) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = null,
                    modifier = Modifier.size(26.dp),
                    tint = if (selected.value == Icons.Default.Home) Color.White else Color.DarkGray
                )
            }

            IconButton(
                onClick = {
                    selected.value = Icons.Default.Person
                    navigationController.navigate(ROUT_PROFILE) {
                        popUpTo(0)
                    }
                }, modifier = Modifier.weight(1f)
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(26.dp),
                    tint = if (selected.value == Icons.Default.Person) Color.White else Color.DarkGray
                )
            }
            IconButton(
                onClick = {
                    selected.value = Icons.Default.MailOutline
                    navigationController.navigate(ROUT_CHAT) {
                        popUpTo(0)
                    }
                }, modifier = Modifier.weight(1f)
            ) {
                Icon(
                    Icons.Default.MailOutline,
                    contentDescription = null,
                    modifier = Modifier.size(26.dp),
                    tint = if (selected.value == Icons.Default.MailOutline) Color.White else Color.DarkGray
                )
            }

            //
        }

    }) {

        val navController = navigationController
        NavHost(
            navController = navController,
            startDestination = "Home",
            modifier = Modifier
        ) {
            composable(ROUT_HOME) {
                Home(navController)
            }
            composable(ROUT_CHAT) {
                Chat(navController)
            }

            composable(ROUT_PROFILE) {
                Profile(navController)
            }
            composable (ROUT_PAYMENT){
                PaymentCard(
                    navController,
                    cardNumber = null,
                    expiryNumber = TODO(),
                    cvcNumber = TODO()
                )
            }
        }
    }


}

@Preview
@Composable
private fun Mypreview() {
    MyBottomNavApp()
}

