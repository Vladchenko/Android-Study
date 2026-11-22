package com.example.vladislav.androidstudy.kotlin.study.mvp

import kotlinx.serialization.InternalSerializationApi
import retrofit2.http.Url

interface CurrenciesRatesRepository {
    @OptIn(InternalSerializationApi::class)
    suspend fun getRates(@Url url: String): CurrenciesRates
}