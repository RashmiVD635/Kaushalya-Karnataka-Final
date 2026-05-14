package com.example.completeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.completeapp.data.model.Service
import com.example.completeapp.data.repository.ServiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ServiceViewModel @Inject constructor(
    private val repository: ServiceRepository
) : ViewModel() {

    private val _services = MutableStateFlow<List<Service>>(emptyList())
    val services: StateFlow<List<Service>> = _services.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun loadWorkerServices(workerId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getWorkerServices(workerId)
                .catch { /* handle error */ }
                .collect { svcs ->
                    _services.value = svcs
                }
            _isLoading.value = false
        }
    }

    fun saveService(service: Service) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.addOrUpdateService(service)
            _isLoading.value = false
        }
    }

    fun deleteService(serviceId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.deleteService(serviceId)
            _isLoading.value = false
        }
    }
}
