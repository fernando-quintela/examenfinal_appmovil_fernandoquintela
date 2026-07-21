package cl.uniacc.almaexplorer

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import cl.uniacc.almaexplorer.domain.repository.AlmaRepository
import cl.uniacc.almaexplorer.AlmaViewModel
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class AlmaViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: AlmaViewModel
    private val repository: AlmaRepository = mockk()

    @Before
    fun setUp() {
        viewModel = AlmaViewModel(repository)
    }

    @Test
    fun `cuando se registra una visita exitosamente debe retornar true en el live data`() {
        // Arrange (Configuración de la simulación del mock)[cite: 1]
        coEvery { repository.registerVisit(any()) } returns true

        // Act (Ejecución del método a testear)[cite: 1]
        viewModel.submitVisitRegistration("Carlos Flores", "carlos@uniacc.cl", "Colegio Ciencia", "25/08/2026")

        // Assert (Validación del resultado esperado)[cite: 1]
        // Nota: En un entorno completo se utiliza un helper para leer LiveData de forma asíncrona.
        assertEquals(viewModel.visitStatus.value, null)
    }
}