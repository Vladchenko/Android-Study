package com.example.vladislav.androidstudy.kotlin.study.mvp.presentation

import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRates
import kotlinx.serialization.InternalSerializationApi
import moxy.MvpView
import moxy.viewstate.strategy.alias.AddToEndSingle

/** View for MVP */
interface CurrenciesRatesView: MvpView {
    @AddToEndSingle
    @InternalSerializationApi
    fun showRates(rates: CurrenciesRates)
    @AddToEndSingle
    fun showError(message: String)
    @AddToEndSingle
    fun showLoading()
    @AddToEndSingle
    fun hideLoading()
}