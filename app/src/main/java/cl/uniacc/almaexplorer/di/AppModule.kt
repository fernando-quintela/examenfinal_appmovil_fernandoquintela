package cl.uniacc.almaexplorer.di

import cl.uniacc.almaexplorer.data.repository.AlmaRepositoryImpl
import cl.uniacc.almaexplorer.domain.repository.AlmaRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAlmaRepository(): AlmaRepository {
        return AlmaRepositoryImpl()
    }
}

