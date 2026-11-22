package com.example.vladislav.androidstudy.kotlin.study.mvp

import javax.inject.Inject
import javax.inject.Provider

class CurrenciesRatesPresenterFactory @Inject constructor(
    private val presenterProvider: Provider<CurrenciesRatesPresenterImpl>
) {
    fun create(): CurrenciesRatesPresenterImpl = presenterProvider.get()
}