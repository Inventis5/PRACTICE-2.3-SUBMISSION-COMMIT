package com.mateuginer.vatcalculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.mateuginer.vatcalculatorapp.ui.ProductLayout
import com.mateuginer.vatcalculatorapp.ui.theme.VATCalculatorApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            VATCalculatorApp {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ProductLayout()
                }
            }
        }
    }
}


