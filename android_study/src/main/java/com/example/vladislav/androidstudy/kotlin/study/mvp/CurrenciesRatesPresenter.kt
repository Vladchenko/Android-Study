package com.example.vladislav.androidstudy.kotlin.study.mvp

import retrofit2.http.Url

interface CurrenciesRatesPresenter  {
    fun loadData(@Url url: String)
}