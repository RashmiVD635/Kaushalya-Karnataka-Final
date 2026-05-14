package com.example.completeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.completeapp.data.model.Certification
import com.example.completeapp.data.repository.CertificationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class CertificationViewModel @Inject constructor(
    private val repository: CertificationRepository
) : ViewModel() {

    private val _certifications = MutableStateFlow<List<Certification>>(emptyList())
    val certifications: StateFlow<List<Certification>> = _certifications.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun loadCertifications(workerId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getWorkerCertifications(workerId)
                .catch { /* handle error */ }
                .collect { certs ->
                    _certifications.value = certs
                }
            _isLoading.value = false
        }
    }

    fun uploadAndAddCertification(workerId: String, name: String, authority: String, file: File) {
        viewModelScope.launch {
            _isLoading.value = true
            val uploadResult = repository.uploadCertificationDocument(workerId, file)
            uploadResult.onSuccess { url ->
                val cert = Certification(
                    workerId = workerId,
                    name = name,
                    issuingAuthority = authority,
                    documentUrl = url,
                    dateIssuedMillis = System.currentTimeMillis(),
                    isVerifiedByAdmin = false
                )
                repository.addCertification(cert)
            }.onFailure {
                // handle error
            }
            _isLoading.value = false
        }
    }
}
