package cl.uniacc.almaexplorer

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.uniacc.almaexplorer.domain.model.News
import cl.uniacc.almaexplorer.domain.model.VisitRegistration
import cl.uniacc.almaexplorer.domain.model.WeatherSimulated
import cl.uniacc.almaexplorer.domain.repository.AlmaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlmaViewModel @Inject constructor(
    private val repository: AlmaRepository
) : ViewModel() {

    private val _news = MutableLiveData<List<News>>()
    val news: LiveData<List<News>> = _news

    private val _weather = MutableLiveData<WeatherSimulated>()
    val weather: LiveData<WeatherSimulated> = _weather

    private val _visitStatus = MutableLiveData<Boolean>()
    val visitStatus: LiveData<Boolean> = _visitStatus

    fun loadDashboardData() {
        // Ejecuta las suscripciones a los flujos de datos en el hilo secundario IO[cite: 1]
        viewModelScope.launch(Dispatchers.IO) {
            repository.getNews().collect { list ->
                _news.postValue(list)
            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            repository.getSimulatedWeather().collect { simulatedWeather ->
                _weather.postValue(simulatedWeather)
            }
        }
    }

    fun submitVisitRegistration(name: String, email: String, institution: String, date: String) {
        val visit = VisitRegistration(name, email, institution, date)
        viewModelScope.launch(Dispatchers.IO) {
            val success = repository.registerVisit(visit)
            _visitStatus.postValue(success)
        }
    }
}