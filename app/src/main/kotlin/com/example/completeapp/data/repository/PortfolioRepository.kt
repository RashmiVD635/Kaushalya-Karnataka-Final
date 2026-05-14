package com.example.completeapp.data.repository

import com.example.completeapp.data.model.PortfolioItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PortfolioRepository @Inject constructor() {
    
    fun getWorkerPortfolio(workerId: String): Flow<List<PortfolioItem>> = flow {
        try {
            val mockPortfolio = listOf(
                PortfolioItem(
                    id = "port_1", workerId = workerId,
                    imageUrl = "https://example.com/mock-image-1.jpg", // Replace with real image later
                    description = "Rewired a 2BHK flat",
                    timestampMillis = System.currentTimeMillis() - 86400000L
                ),
                PortfolioItem(
                    id = "port_2", workerId = workerId,
                    imageUrl = "https://example.com/mock-image-2.jpg",
                    description = "Fixed main water line leakage",
                    timestampMillis = System.currentTimeMillis() - (86400000L * 2)
                )
            )
            emit(mockPortfolio)
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
}
