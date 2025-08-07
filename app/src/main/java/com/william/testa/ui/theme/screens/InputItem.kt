package com.william.testa.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.wear.compose.material.Text

@Composable
fun InputItem(navController: NavHostController) {
var cardHolderName by remember{ mutableStateOf("") }
var cardNumber by remember {mutableStateOf("")}
    var expiryDate by remember { mutableStateOf("") }
    var cvc by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(32.dp)
    ) {
        PaymentCard(
            cardHolderName = cardHolderName,
            cardNumber = cardNumber,
            expiryDate = expiryDate,
            cvc = cvc

        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = cardHolderName,
            onValueChange = {cardHolderName =it},
            label = {Text("CardHolder Name")},
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = cardNumber,
            onValueChange = {cardNumber =it},
            label = {Text("Card Number")},
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = expiryDate,
            onValueChange = {expiryDate =it},
            label = {Text("Expiry Date (MM/YY)")},
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = cvc,
            onValueChange = {cvc =it},
            label = {Text("CVC")},
            modifier = Modifier.fillMaxWidth()
        )
    }

}











