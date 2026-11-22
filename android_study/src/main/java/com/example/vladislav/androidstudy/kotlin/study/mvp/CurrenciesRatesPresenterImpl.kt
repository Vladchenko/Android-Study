package com.example.vladislav.androidstudy.kotlin.study.mvp

import com.example.vladislav.androidstudy.kotlin.study.mvp.di.DaggerCurrenciesRatesComponent
import com.example.vladislav.androidstudy.kotlin.study.mvp.presentation.CurrenciesRatesView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.InternalSerializationApi
import moxy.InjectViewState
import moxy.MvpPresenter
import retrofit2.http.Url
import javax.inject.Inject

@InjectViewState
class CurrenciesRatesPresenterImpl() : CurrenciesRatesPresenter, MvpPresenter<CurrenciesRatesView>() {

//    private val currenciesRatesRepository: CurrenciesRatesRepository

    init {
        // Получаем репозиторий через Dagger
//        currenciesRatesRepository = DaggerCurrenciesRatesComponent.create().currenciesRatesRepository()
    }

    private val presenterScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    @InternalSerializationApi
    override fun onFirstViewAttach() {
        super.onFirstViewAttach()
        loadData("https://www.cbr-xml-daily.ru/daily_json.js")  // Move to different location
    }

    @InternalSerializationApi
    override fun loadData(@Url url: String) {
        viewState.showLoading()
        presenterScope.launch {
            try {
//                val dataFromApi = currenciesRatesRepository.getRates(url)
                withContext(Dispatchers.Main) {
//                    viewState.hideLoading()
//                    viewState.showRates(dataFromApi)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
//                    viewState.hideLoading()
                    viewState.showError("Ошибка загрузки: ${e.message}")
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenterScope.cancel() // Важно отменять корутины при уничтожении Presenter
    }
}