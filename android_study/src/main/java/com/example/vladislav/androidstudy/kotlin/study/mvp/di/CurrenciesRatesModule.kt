package com.example.vladislav.androidstudy.kotlin.study.mvp.di

import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesApiService
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesDataSource
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesDataSourceImpl
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenter
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenterFactory
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenterImpl
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesRepository
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(ActivityComponent::class)
class CurrenciesRatesModule {

    @Provides
    fun providePresenterFactory(
        provider: Provider<CurrenciesRatesPresenterImpl>
    ): CurrenciesRatesPresenterFactory {
        return CurrenciesRatesPresenterFactory(provider)
    }

    @Provides
    fun provideCurrenciesRatesApiService(
        retrofit: Retrofit
    ): CurrenciesRatesApiService {
        return retrofit.create(CurrenciesRatesApiService::class.java)
    }

    @Provides
    fun provideRetrofitService(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://www.cbr-xml-daily.ru/")   // Check CbrApiService for endpoint
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    fun provideCurrenciesRatesDataSource(
        apiService: CurrenciesRatesApiService
    ): CurrenciesRatesDataSource {
        return CurrenciesRatesDataSourceImpl(apiService)
    }

    @Provides
    fun provideCurrenciesRatesRepository(
        dataSource: CurrenciesRatesDataSource
    ): CurrenciesRatesRepository {
        return CurrenciesRatesRepositoryImpl(dataSource)
    }

    @Provides
    fun provideCurrenciesRatesPresenter(
        ratesRepository: CurrenciesRatesRepository
    ): CurrenciesRatesPresenter {
        return CurrenciesRatesPresenterImpl()
    }
}