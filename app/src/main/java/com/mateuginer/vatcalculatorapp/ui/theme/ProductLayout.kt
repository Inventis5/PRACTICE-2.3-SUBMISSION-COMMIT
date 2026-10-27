package com.mateuginer.vatcalculatorapp.ui.theme
//Plantilla principal
//noinspection SuspiciousImport
import android.R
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
import java.text.NumberFormat

@Composable
fun ProductLayout(textoPrincipal: String, modifier: Modifier = Modifier) {
    var amountInput by rememberSaveable { mutableStateOf("") }

    val amount = amountInput.toDoubleOrNull() ?: 0.8
    val VAT = calculateVAT(amount)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .background(Purple40),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.product),
            modifier = Modifier
                .align(alignment = Alignment.Start)

        )

        Editfield(
            label = 1,
            leadingIcon = R.drawable.tienda,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            value = stringResource(R.string.Product_Name),
            onValueChanged = { amountInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )

        VerticalDivider()

        Editfield(
            label = 2,
            leadingIcon = R.drawable.numerico,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            value = stringResource(R.string.Price),
            onValueChanged = { amountInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )

        VerticalDivider()

        Editfield(
            label = 3,
            leadingIcon = R.drawable.porcentaje,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            value = stringResource(R.string.VAT),
            onValueChanged = { amountInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth()
        )

        Text(
            text = stringResource(R.string.total_Price, VAT),
            style = MaterialTheme.typography.displaySmall
        )
        Spacer(modifier = Modifier.height(150.dp))
    }
}

@Composable
fun Editfield(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String)-> Unit,
    modifier: Modifier = Modifier) {
    
}


private fun calculateVAT(amount: Double, tipPercent: Double = 15.0): String {
    val Total = tipPercent / 100 * amount
    return NumberFormat.getCurrencyInstance().format(Total)
}


