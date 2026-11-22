package com.example.vladislav.androidstudy.kotlin.study.mvp

import kotlinx.serialization.InternalSerializationApi
import retrofit2.Retrofit
import retrofit2.http.GET

interface CurrenciesRatesApiService {
    @InternalSerializationApi
    @GET("daily_json.js")
    suspend fun getDailyRates(): CurrenciesRates
}
