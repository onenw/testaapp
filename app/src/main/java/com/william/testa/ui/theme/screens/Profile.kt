package com.william.testa.ui.theme.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.william.testa.R
import com.william.testa.ui.theme.CreditCardFilter
import com.william.testa.ui.theme.mycolor20

@SuppressLint("ResourceType")
@Composable
fun Profile(navController: NavHostController) {
    var nameText by remember { mutableStateOf(TextFieldValue()) }
    var cardNumber by remember { mutableStateOf(TextFieldValue()) }
    var expiryNumber by remember { mutableStateOf(TextFieldValue()) }
    var cvcNumber by remember { mutableStateOf(TextFieldValue()) }

    Column (modifier = Modifier.fillMaxSize()
    ){
        PaymentCard(
            nameText = nameText,
            cardNumber = cardNumber,
            expiryNumber = expiryNumber,
            cvcNumber = cvcNumber,
        )
        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ){
            item {
                InputItem(
                    textFieldValue = nameText,
                    label = stringResource(R.drawable.card_holder_name),
                    onTextChange = { nameText = it},
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 4.dp)

                )
                InputItem(
                    textFieldValue = cardNumber,
                    label = stringResource(R.drawable.card_holder_name),
                    onTextChange = { cardNumber = it},
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 4.dp),
                    keyboardType = KeyboardType.Number,
                    visualTransformation = CreditCardFilter
                )
            }
            item {
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    InputItem(
                        textFieldValue = expiryNumber,
                        label = stringResource(R.drawable.card_holder_name),
                        onTextChange = { expiryNumber = it},
                       modifier = Modifier
                           .weight(1f)
                           .padding(end = 8.dp),
                        keyboardType = KeyboardType.Number

                    )
                    InputItem(
                        textFieldValue = cvcNumber,
                        label = stringResource(R.drawable.card_holder_name),
                        onTextChange = { cvcNumber = it},
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp),
                        keyboardType = KeyboardType.Number

                    )
                }
            }
            item {
                Button(onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)) {
                    Text(
                        text = stringResource(R.drawable.card_holder_name),
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .padding(horizontal = 30.dp, vertical = 8.dp)
                    )

                }

            }

        }

    }

}
