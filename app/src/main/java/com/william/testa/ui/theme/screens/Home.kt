package com.william.testa.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.Navigation
import coil3.compose.AsyncImage
import com.william.testa.R
import com.william.testa.data.Machine
import com.william.testa.data.getMachines
import com.william.testa.navigation.ROUT_CHAT
import com.william.testa.navigation.ROUT_PAYMENT

import com.william.testa.ui.theme.darkgreen30
import com.william.testa.ui.theme.mycolor20

@Composable
fun Home(navController: NavHostController) {
    val machinelist = getMachines()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = mycolor20)
    ) {
        LazyColumn(
            content =
                {
                    itemsIndexed(machinelist) { index: Int, item: Machine ->
                        Machineitem(
                            item = item,
                            navController = navController
                        )

                    }
                }
        )
    }
}
@Composable
fun Machineitem(navController: NavHostController, item: Machine) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.name.toString(),
                fontSize = 16.sp,
                color = Color.Black
            )

            AsyncImage(
                model = (item.imageUrl),
                contentDescription = ""
            )

            Text(
                text = item.description.toString(),
                fontSize = 24.sp,
                color = Color.White
            )
            Text(
                text = item.available.toString(),
                fontSize = 24.sp,
                color = Color.White
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    modifier = Modifier
                        .clip(RoundedCornerShape(100.dp)),
                    onClick = {
                        navController.navigate(ROUT_CHAT)
                    }) {
                    Text("Rent Now", fontWeight = FontWeight.Bold)
                }

                IconButton(onClick = {
                    navController.navigate(ROUT_PAYMENT)
                }) {
                    Image(Icons.Default.AccountCircle, contentDescription = null)
                }
            }
        }

    }
}
