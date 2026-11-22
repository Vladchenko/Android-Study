package com.example.vladislav.androidstudy.kotlin.study.mvp

import kotlinx.serialization.InternalSerializationApi
import retrofit2.http.Url
import javax.inject.Inject

class CurrenciesRatesRepositoryImpl @Inject constructor(
    val ratesDataSources: CurrenciesRatesDataSource
) : CurrenciesRatesRepository {
    @OptIn(InternalSerializationApi::class)
    override suspend fun getRates(@Url url: String): CurrenciesRates {
        return ratesDataSources.getRates(url)
    }
}