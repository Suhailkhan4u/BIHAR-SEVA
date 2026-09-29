package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CertificateDao {

    @Query("SELECT * FROM applications ORDER BY appliedDate DESC")
    fun getAllApplications(): Flow<List<CertificateApplicationEntity>>

    @Query("SELECT * FROM applications WHERE id = :id")
    suspend fun getApplicationById(id: Long): CertificateApplicationEntity?

    @Query("SELECT * FROM applications WHERE applicationRefNo = :refNo LIMIT 1")
    suspend fun getApplicationByRefNo(refNo: String): CertificateApplicationEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(application: CertificateApplicationEntity): Long

    @Update
    suspend fun updateApplication(application: CertificateApplicationEntity)

    @Query("DELETE FROM applications WHERE id = :id")
    suspend fun deleteApplicationById(id: Long)

    @Query("UPDATE applications SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String)

    // Profiles
    @Query("SELECT * FROM profiles ORDER BY isDefault DESC, createdAt DESC")
    fun getAllProfiles(): Flow<List<CitizenProfileEntity>>

    @Query("SELECT * FROM profiles WHERE id = :id")
    suspend fun getProfileById(id: Long): CitizenProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: CitizenProfileEntity): Long

    @Update
    suspend fun updateProfile(profile: CitizenProfileEntity)

    @Query("DELETE FROM profiles WHERE id = :id")
    suspend fun deleteProfileById(id: Long)
}
