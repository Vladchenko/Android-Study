package com.example.vladislav.androidstudy.kotlin.study.mvp.presentation

import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenterImpl
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface CurrenciesRatesActivityEntryPoint {
    fun presenter(): CurrenciesRatesPresenterImpl
}