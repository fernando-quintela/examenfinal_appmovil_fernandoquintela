package cl.uniacc.almaexplorer.domain.model

data class News(
    val title: String,
    val description: String,
    val imageUrl: String,
    val date: String
)

data class WeatherSimulated(
    val temperature: Double,
    val humidity: Double,
    val windSpeed: Double
)

data class VisitRegistration(
    val visitorName: String,
    val email: String,
    val institution: String,
    val visitDate: String
)