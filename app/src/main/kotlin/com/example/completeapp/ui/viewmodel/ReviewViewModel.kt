package com.example.completeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.completeapp.data.model.Review
import com.example.completeapp.data.repository.ReviewRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val reviewRepository: ReviewRepository
) : ViewModel() {

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews

    val averageRating: Float
        get() {
            val currentReviews = _reviews.value
            if (currentReviews.isEmpty()) return 0f
            return currentReviews.map { it.rating }.average().toFloat()
        }

    fun loadReviews(workerId: String) {
        viewModelScope.launch {
            reviewRepository.getWorkerReviews(workerId).collect { result ->
                _reviews.value = result
            }
        }
    }
}
