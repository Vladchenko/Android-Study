package com.example.vladislav.androidstudy.kotlin.study.mvp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRates
import kotlinx.serialization.InternalSerializationApi

@InternalSerializationApi
@Composable
fun CurrenciesRatesScreen(rates: CurrenciesRates) {
    Column(
        Modifier
            .padding(8.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(20.dp)
            .fillMaxSize()
    ) {
        rates.valute.entries.forEach {
            Row(
                Modifier.padding(8.dp)
            ) {
                Column {
                    Text(text = it.key)
                    Text(text = it.value.toString())
                }
            }
        }
    }
}