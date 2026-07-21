package cl.uniacc.almaexplorer.ui.view

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import cl.uniacc.almaexplorer.AlmaViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: AlmaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()

        // Carga inicial de flujos asíncronos[cite: 1]
        viewModel.loadDashboardData()
    }

    private fun setupObservers() {
        // Observa reactivamente el clima simulado enviado desde el repositorio[cite: 1]
        viewModel.weather.observe(this) { weather ->
            binding.tvTemperature.text = String.Companion.format(Locale.getDefault(), "Temp: %.1f °C", weather.temperature)
            binding.tvHumidity.text = String.Companion.format(Locale.getDefault(), "Humedad: %.1f%%", weather.humidity)
            binding.tvWind.text = String.Companion.format(Locale.getDefault(), "Viento: %.1f km/h", weather.windSpeed)
        }

        // Observa la lista de noticias de divulgación científica[cite: 1]
        viewModel.news.observe(this) { newsList ->
            if (newsList.isNotEmpty()) {
                binding.tvNewsTitle.text = newsList[0].title
                binding.tvNewsDesc.text = newsList[0].description
            }
        }

        // Reacciona al estado del envío a Firebase[cite: 1]
        viewModel.visitStatus.observe(this) { success ->
            binding.progressBar.visibility = View.GONE
            if (success) {
                Toast.makeText(this, "¡Inscripción registrada con éxito en ALMA!", Toast.LENGTH_LONG).show()
                clearForm()
            } else {
                Toast.makeText(this, "Error de conexión. Intente nuevamente.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupListeners() {
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val institution = binding.etInstitution.text.toString().trim()
            val date = binding.etDate.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || institution.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.progressBar.visibility = View.VISIBLE
            viewModel.submitVisitRegistration(name, email, institution, date)
        }
    }

    private fun clearForm() {
        binding.etName.text?.clear()
        binding.etEmail.text?.clear()
        binding.etInstitution.text?.clear()
        binding.etDate.text?.clear()
    }
}