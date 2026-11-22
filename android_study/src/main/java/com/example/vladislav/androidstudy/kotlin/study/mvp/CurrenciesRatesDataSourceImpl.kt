package com.example.vladislav.androidstudy.kotlin.study.mvp

import kotlinx.serialization.InternalSerializationApi
import retrofit2.http.GET
import retrofit2.http.Url
import javax.inject.Inject

class CurrenciesRatesDataSourceImpl @Inject constructor(
    private val apiService: CurrenciesRatesApiService
): CurrenciesRatesDataSource {

    /** Downloads data from the server by [url], returning [CurrenciesRates]. */
    @GET
    @InternalSerializationApi
    override suspend fun getRates(@Url url: String): CurrenciesRates {
        return apiService.getDailyRates()
    }

//    @Streaming
//    suspend fun downloadFile(
//        @Header("Range") range: String?
//    ): ResponseBody
}