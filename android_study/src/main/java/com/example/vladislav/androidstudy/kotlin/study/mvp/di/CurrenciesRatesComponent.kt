package com.example.vladislav.androidstudy.kotlin.study.mvp.di

import android.content.Context
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenter
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenterImpl
import com.example.vladislav.androidstudy.kotlin.study.mvp.presentation.CurrenciesRatesActivity
import com.example.vladislav.androidstudy.services.playaudio.PlayAudioService
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [CurrenciesRatesModule::class])
interface CurrenciesRatesComponent {

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): CurrenciesRatesComponent
    }
//    fun inject(activity: CurrenciesRatesActivity)
//    fun inject(presenter: CurrenciesRatesPresenter)
//    fun getCurrenciesRatesPresenter(): CurrenciesRatesPresenterImpl
}