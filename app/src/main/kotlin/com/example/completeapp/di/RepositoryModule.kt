package com.example.completeapp.di

import com.example.completeapp.data.repository.CertificationRepository
import com.example.completeapp.data.repository.RepairHistoryRepository
import com.example.completeapp.data.repository.ServiceRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepairHistoryRepository(): RepairHistoryRepository {
        return RepairHistoryRepository()
    }

    @Provides
    @Singleton
    fun provideCertificationRepository(): CertificationRepository {
        return CertificationRepository()
    }

    @Provides
    @Singleton
    fun provideServiceRepository(): ServiceRepository {
        return ServiceRepository()
    }
}
