package cl.uniacc.almaexplorer.domain.repository

import cl.uniacc.almaexplorer.domain.model.News
import cl.uniacc.almaexplorer.domain.model.VisitRegistration
import cl.uniacc.almaexplorer.domain.model.WeatherSimulated
import kotlinx.coroutines.flow.Flow

interface AlmaRepository {
    fun getNews(): Flow<List<News>>
    fun getSimulatedWeather(): Flow<WeatherSimulated>
    suspend fun registerVisit(visit: VisitRegistration): Boolean
}