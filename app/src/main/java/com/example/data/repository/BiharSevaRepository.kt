package com.example.data.repository

import com.example.data.local.CertificateApplicationEntity
import com.example.data.local.CertificateDao
import com.example.data.local.CitizenProfileEntity
import kotlinx.coroutines.flow.Flow

class BiharSevaRepository(private val dao: CertificateDao) {

    val allApplications: Flow<List<CertificateApplicationEntity>> = dao.getAllApplications()
    val allProfiles: Flow<List<CitizenProfileEntity>> = dao.getAllProfiles()

    suspend fun getApplicationById(id: Long): CertificateApplicationEntity? = dao.getApplicationById(id)

    suspend fun getApplicationByRefNo(refNo: String): CertificateApplicationEntity? =
        dao.getApplicationByRefNo(refNo.trim())

    suspend fun saveApplication(application: CertificateApplicationEntity): Long =
        dao.insertApplication(application)

    suspend fun updateApplication(application: CertificateApplicationEntity) =
        dao.updateApplication(application)

    suspend fun updateStatus(id: Long, status: String) = dao.updateStatus(id, status)

    suspend fun deleteApplication(id: Long) = dao.deleteApplicationById(id)

    suspend fun saveProfile(profile: CitizenProfileEntity): Long = dao.insertProfile(profile)

    suspend fun updateProfile(profile: CitizenProfileEntity) = dao.updateProfile(profile)

    suspend fun deleteProfile(id: Long) = dao.deleteProfileById(id)
}
