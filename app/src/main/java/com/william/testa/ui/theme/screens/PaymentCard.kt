package com.william.testa.ui.theme.screens


import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.input.TextFieldValue
import com.william.testa.R

@Composable
fun PaymentCard(
    nameText: TextFieldValue,
    cardNumber: TextFieldValue,
    expiryNumber: TextFieldValue,
    cvcNumber: TextFieldValue
) {
    val backVisible by remember { mutableStateOf(false) }
    val visaType by remember { mutableStateOf(CardType.None) }
    val length = if (cardNumber.text.length > 16) 16 else cardNumber.text.length
    val initial = remember { "****************" }.replaceRange(0..length,cardNumber.text.take(16))

}
enum class CardType(
    val title: String,
    @DrawableRes val image: Int
){
    None("",R.drawable.visa_logo),
    Visa("",R.drawable.visa_logo)
}