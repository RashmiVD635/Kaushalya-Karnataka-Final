package com.example.completeapp.data.repository

import com.example.completeapp.data.model.Certification
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton
import java.io.File

@Singleton
class CertificationRepository @Inject constructor() {

    // val firestore = FirebaseFirestore.getInstance()
    // val storage = FirebaseStorage.getInstance()
    // val certsCollection = firestore.collection("certifications")

    suspend fun uploadCertificationDocument(workerId: String, file: File): Result<String> {
        return try {
            // val ref = storage.reference.child("certs/${workerId}/${file.name}")
            // val uploadTask = ref.putFile(Uri.fromFile(file)).await()
            // val url = ref.downloadUrl.await()
            Result.success("mock_url")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addCertification(certification: Certification): Result<Unit> {
        return try {
            // certsCollection.document(certification.id).set(certification).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getWorkerCertifications(workerId: String): Flow<List<Certification>> = flow {
        try {
            val mockCerts = listOf(
                Certification(
                    id = "cert_1", workerId = workerId, name = "Apple Certified Mac Technician",
                    issuingAuthority = "Apple Inc.", documentUrl = "https://mock.url/cert1.pdf",
                    dateIssuedMillis = System.currentTimeMillis() - 31536000000L,
                    isVerifiedByAdmin = true,
                    aiGeneratedBioBoost = "Expertly trained by Apple to handle complex MacBook repairs and diagnostics."
                ),
                Certification(
                    id = "cert_2", workerId = workerId, name = "CompTIA A+",
                    issuingAuthority = "CompTIA", documentUrl = "https://mock.url/cert2.pdf",
                    dateIssuedMillis = System.currentTimeMillis() - 15768000000L,
                    isVerifiedByAdmin = false,
                    aiGeneratedBioBoost = ""
                )
            )
            emit(mockCerts)
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
}
