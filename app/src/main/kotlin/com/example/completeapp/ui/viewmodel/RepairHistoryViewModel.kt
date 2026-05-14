package com.example.completeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.completeapp.data.model.RepairHistoryEntry
import com.example.completeapp.data.model.RepairStatsSummary
import com.example.completeapp.data.repository.RepairHistoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RepairHistoryViewModel @Inject constructor(
    private val repository: RepairHistoryRepository
) : ViewModel() {

    private val _history = MutableStateFlow<List<RepairHistoryEntry>>(emptyList())
    val history: StateFlow<List<RepairHistoryEntry>> = _history.asStateFlow()

    private val _stats = MutableStateFlow<RepairStatsSummary?>(null)
    val stats: StateFlow<RepairStatsSummary?> = _stats.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun loadWorkerHistory(workerId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getWorkerRepairHistory(workerId)
                .catch { /* handle error */ }
                .collect { entries ->
                    _history.value = entries
                }
            
            val statsResult = repository.getWorkerRepairStats(workerId)
            statsResult.onSuccess { 
                _stats.value = it
            }
            _isLoading.value = false
        }
    }

    fun addRepairEntry(entry: RepairHistoryEntry) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.addRepairHistoryEntry(entry)
            // Trigger reload if needed or let flow emit
            _isLoading.value = false
        }
    }
}
