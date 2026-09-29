package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "applications")
data class CertificateApplicationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val applicationRefNo: String,
    val certificateType: String,
    val issuingLevel: String,
    val applicantNameEn: String,
    val applicantNameHi: String,
    val gender: String,
    val mobile: String,
    val email: String,
    val fatherName: String,
    val motherName: String,
    val spouseName: String = "",
    val district: String,
    val subDivision: String,
    val block: String,
    val localBodyType: String,
    val panchayatOrWard: String,
    val village: String,
    val postOffice: String,
    val policeStation: String,
    val pinCode: String,
    val annualIncome: Long = 0,
    val incomeAgriculture: Long = 0,
    val incomeBusiness: Long = 0,
    val incomeService: Long = 0,
    val incomeOther: Long = 0,
    val casteCategory: String = "",
    val casteName: String = "",
    val residenceType: String = "स्थायी (Permanent)",
    val purpose: String = "General / Govt Scheme / Admission",
    val status: String = "SUBMITTED", // DRAFT, SUBMITTED, UNDER_REVIEW, APPROVED, READY
    val appliedDate: Long = System.currentTimeMillis(),
    val expectedDeliveryDate: Long = System.currentTimeMillis() + (10L * 24 * 60 * 60 * 1000),
    val remarks: String = "Application registered under Bihar RTPS Act 2011",
    val isDownloaded: Boolean = false
)
