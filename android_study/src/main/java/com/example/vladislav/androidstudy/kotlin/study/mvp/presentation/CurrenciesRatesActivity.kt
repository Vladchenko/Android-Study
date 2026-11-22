package com.example.vladislav.androidstudy.kotlin.study.mvp.presentation

import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRates
import com.example.vladislav.androidstudy.kotlin.study.mvp.CurrenciesRatesPresenterImpl
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.InternalSerializationApi
import moxy.MvpAppCompatActivity
import moxy.presenter.InjectPresenter
import moxy.presenter.ProvidePresenter

@AndroidEntryPoint
class CurrenciesRatesActivity: MvpAppCompatActivity(), CurrenciesRatesView {

//    @Inject
//    lateinit var _presenter: CurrenciesRatesPresenterImpl

    @ProvidePresenter
    fun providePresenter(): CurrenciesRatesPresenterImpl {
//        _presenter = (application as MyApplication).currenciesRatesComponent.getCurrenciesRatesPresenter()
        return CurrenciesRatesPresenterImpl()
    }

    @InjectPresenter
    lateinit var presenter: CurrenciesRatesPresenterImpl

    @InternalSerializationApi
    override fun showRates(rates: CurrenciesRates) {
        setContent {
            // TODO: Replace with single setContent and a sealed class
            MaterialTheme {
                CurrenciesRatesScreen(rates = rates)
            }
        }
    }

    override fun showError(message: String) {
        setContent {
            MaterialTheme {
                ErrorScreen(errorMessage = message)
            }
        }
    }

    override fun showLoading() {
        setContent {
            MaterialTheme {
                LoadingScreen()
            }
        }
    }

    override fun hideLoading() {
        // Seems no use
    }

    // Moxy автоматически привязывает и отвязывает презентер
    // через @InjectPresenter и @ProvidePresenter
//    override fun onResume() {
//        super.onResume()
//        presenter.attachView(this)
//    }
//
//    override fun onPause() {
//        presenter.detachView(this)
//        super.onPause()
//    }
}