package com.example.vladislav.androidstudy.kotlin.study.mvp.di

import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface PresenterEntryPoint {
    fun currenciesRatesRepository(): CurrenciesRatesRepository
}