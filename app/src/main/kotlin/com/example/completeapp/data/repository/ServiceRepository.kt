package com.example.completeapp.data.repository

import com.example.completeapp.data.model.Service
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ServiceRepository @Inject constructor() {

    // val firestore = FirebaseFirestore.getInstance()
    // val servicesCollection = firestore.collection("services")

    suspend fun addOrUpdateService(service: Service): Result<Unit> {
        return try {
            // servicesCollection.document(service.id).set(service).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getWorkerServices(workerId: String): Flow<List<Service>> = flow {
        try {
            val mockServices = listOf(
                Service(
                    id = "svc_1", workerId = workerId, title = "Fan Repair & Installation",
                    description = "Ceiling fan installation, repair, and regulator replacement.",
                    basePrice = 200.0, isFixedPrice = true, hardwareTags = emptyList(),
                    hasWarranty = true, warrantyMonths = 1, isPartsIncluded = false, category = "Electrician"
                ),
                Service(
                    id = "svc_2", workerId = workerId, title = "Pipe Leakage Fix",
                    description = "Fixing leaky pipes, taps, and basic plumbing issues.",
                    basePrice = 150.0, isFixedPrice = false, hardwareTags = emptyList(),
                    hasWarranty = false, warrantyMonths = 0, isPartsIncluded = false, category = "Plumber"
                )
            )
            emit(mockServices)
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
    
    suspend fun deleteService(serviceId: String): Result<Unit> {
        return try {
            // servicesCollection.document(serviceId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
