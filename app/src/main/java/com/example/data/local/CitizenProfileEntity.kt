package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class CitizenProfileEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val profileLabel: String, // e.g. "My Self", "Father", "Spouse", "Son"
    val isDefault: Boolean = false,
    val fullNameEn: String,
    val fullNameHi: String,
    val gender: String, // "Male", "Female", "Transgender"
    val mobile: String,
    val email: String,
    val fatherName: String,
    val motherName: String,
    val spouseName: String = "",
    val district: String,
    val subDivision: String,
    val block: String,
    val localBodyType: String = "Gram Panchayat",
    val panchayatOrWard: String = "",
    val village: String = "",
    val postOffice: String = "",
    val policeStation: String = "",
    val pinCode: String = "",
    val casteCategory: String = "BC",
    val casteName: String = "",
    val defaultAnnualIncome: Long = 120000,
    val createdAt: Long = System.currentTimeMillis()
)
