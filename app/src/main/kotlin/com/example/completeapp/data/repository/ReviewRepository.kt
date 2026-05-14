package com.example.completeapp.data.repository

import com.example.completeapp.data.model.Review
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReviewRepository @Inject constructor() {
    
    fun getWorkerReviews(workerId: String): Flow<List<Review>> = flow {
        try {
            val mockReviews = listOf(
                Review(
                    id = "rev_1", workerId = workerId, customerName = "Ramesh K.",
                    rating = 5f, isThumbsUp = true,
                    feedbackText = "Excellent fan repair. Quick and professional.",
                    timestampMillis = System.currentTimeMillis() - 86400000L
                ),
                Review(
                    id = "rev_2", workerId = workerId, customerName = "Sunita M.",
                    rating = 4f, isThumbsUp = true,
                    feedbackText = "Good work fixing the leak, but arrived a bit late.",
                    timestampMillis = System.currentTimeMillis() - (86400000L * 5)
                )
            )
            emit(mockReviews)
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
}
