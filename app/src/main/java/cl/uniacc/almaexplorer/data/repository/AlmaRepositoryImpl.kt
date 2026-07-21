package cl.uniacc.almaexplorer.data.repository

import cl.uniacc.almaexplorer.domain.model.News
import cl.uniacc.almaexplorer.domain.model.VisitRegistration
import cl.uniacc.almaexplorer.domain.model.WeatherSimulated
import cl.uniacc.almaexplorer.domain.repository.AlmaRepository
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.random.Random

class AlmaRepositoryImpl @Inject constructor() : AlmaRepository {

    private val firebaseDatabase = FirebaseDatabase.getInstance().getReference("visitas_simuladas")

    // Simula un flujo de noticias astronómicas de ALMA[cite: 1]
    override fun getNews(): Flow<List<News>> = flow {
        val newsList = listOf(
            News("Descubrimiento en Chajnantor", "ALMA detecta moléculas orgánicas complejas en un disco protoplanetario lejano.", "https://example.com/image1.jpg", "17/07/2026"),
            News("Mantenimiento de Antenas", "Finaliza con éxito el ciclo anual de calibración del arreglo principal de radiotelescopios.", "https://example.com/image2.jpg", "15/07/2026")
        )
        emit(newsList)
    }

    // Procesa un flujo reactivo que simula el clima hostil de la altitud del norte de Chile en tiempo real[cite: 1]
    override fun getSimulatedWeather(): Flow<WeatherSimulated> = flow {
        while (true) {
            val temp = Random.nextDouble(-10.0, 5.0)
            val hum = Random.nextDouble(5.0, 25.0) // El desierto es extremadamente seco
            val wind = Random.nextDouble(10.0, 80.0)
            emit(WeatherSimulated(temp, hum, wind))
            delay(4000) // Actualiza cada 4 segundos de manera asíncrona[cite: 1]
        }
    }

    // Registra los datos de la visita educativa en Firebase Realtime Database[cite: 1]
    override suspend fun registerVisit(visit: VisitRegistration): Boolean {
        return try {
            val id = firebaseDatabase.push().key ?: return false
            firebaseDatabase.child(id).setValue(visit).await()
            true
        } catch (e: Exception) {
            false
        }
    }
}