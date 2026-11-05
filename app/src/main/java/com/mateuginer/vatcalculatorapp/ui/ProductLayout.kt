package com.mateuginer.vatcalculatorapp.ui
//Plantilla principal
//noinspection SuspiciousImport

import com.mateuginer.vatcalculatorapp.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.mateuginer.vatcalculatorapp.ui.theme.Purple40
import java.text.NumberFormat
import com.mateuginer.vatcalculatorapp.ui.components.EditField

@Composable
fun ProductLayout(modifier: Modifier = Modifier) {
    var NameInput by rememberSaveable { mutableStateOf("") }

    var PriceInput by rememberSaveable { mutableStateOf("") }

    var VATInput by rememberSaveable { mutableStateOf("") }
    
    //val amount = PriceInput.toDoubleOrNull() ?: 0.8
    //val VAT = calculateVAT(amount)

    val amount = PriceInput.toDoubleOrNull() ?: 0.8
    val IVaTotal = (VATInput.toDoubleOrNull()?.div(100))?.times(amount)
    val Total = IVaTotal?.plus(amount);

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.product),
            modifier = Modifier
                .align(alignment = Alignment.Start)

        )

        EditField(
            label = R.string.Product_Name,
            leadingIcon = R.drawable.tienda,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            value = NameInput,
            onValueChanged = { NameInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )


        EditField(
            label = R.string.Price,
            leadingIcon = R.drawable.numerico,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            value = PriceInput,
            onValueChanged = { PriceInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )


        EditField(
            label = R.string.VAT,
            leadingIcon = R.drawable.porcentaje,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            value = VATInput,
            onValueChanged = { VATInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )

        Total?.let {
            Text(
                text = stringResource(R.string.total_Price, it),
                style = MaterialTheme.typography.displaySmall
            )
        }
        Spacer(modifier = Modifier.height(150.dp))
    }
}

private fun calculateVAT(amount: Double, tipPercent: Double = 21.0): String {
    val Total = tipPercent / 100 * amount
    return NumberFormat.getCurrencyInstance().format(Total)
}


