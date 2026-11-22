package com.example.vladislav.androidstudy.kotlin.study.mvp

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrenciesRates(
    @SerialName("Valute")
    val valute: Map<String, CurrencyInfoSerializable>
)

@Serializable
data class CurrencyInfoSerializable(
    @SerialName("CharCode")
    val charCode: String,

    @SerialName("Name")
    val name: String,

    @SerialName("Value")
    val value: Double,

    @SerialName("Previous")
    val previous: Double
)
