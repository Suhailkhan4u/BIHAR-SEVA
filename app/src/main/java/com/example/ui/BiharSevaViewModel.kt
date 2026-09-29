package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BiharSevaDatabase
import com.example.data.local.CertificateApplicationEntity
import com.example.data.local.CitizenProfileEntity
import com.example.data.model.BiharDistrictsData
import com.example.data.model.CasteCategory
import com.example.data.model.CertificateType
import com.example.data.model.IssuingLevel
import com.example.data.model.LocalBodyType
import com.example.data.model.TrackingStage
import com.example.data.repository.BiharSevaRepository
import com.example.util.BiharSevaUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FormDraftState(
    val certType: CertificateType = CertificateType.RESIDENCE,
    val issuingLevel: IssuingLevel = IssuingLevel.REVENUE_OFFICER,
    val applicantNameEn: String = "",
    val applicantNameHi: String = "",
    val gender: String = "Male (पुरुष)",
    val mobile: String = "",
    val email: String = "",
    val fatherName: String = "",
    val motherName: String = "",
    val spouseName: String = "",
    val district: String = "Patna",
    val subDivision: String = "Patna Sadar (पटना सदर)",
    val block: String = "Patna Sadar",
    val localBodyType: LocalBodyType = LocalBodyType.GRAM_PANCHAYAT,
    val panchayatOrWard: String = "",
    val village: String = "",
    val postOffice: String = "",
    val policeStation: String = "",
    val pinCode: String = "",
    val residenceType: String = "स्थायी (Permanent)",
    val annualIncome: Long = 120000,
    val incomeAgriculture: Long = 30000,
    val incomeBusiness: Long = 0,
    val incomeService: Long = 0,
    val incomeOther: Long = 90000,
    val casteCategory: CasteCategory = CasteCategory.EBC,
    val casteName: String = "",
    val purpose: String = "सरकारी नौकरी एवं योजनाओं हेतु (Govt Schemes & Employment)",
    val isAgreedDeclaration: Boolean = true,
    val currentStep: Int = 0, // 0..4
    val hasPhotoSelected: Boolean = true,
    val hasAadhaarSelected: Boolean = true
)

class BiharSevaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BiharSevaRepository

    init {
        val db = BiharSevaDatabase.getInstance(application)
        repository = BiharSevaRepository(db.certificateDao())
    }

    val allApplications: StateFlow<List<CertificateApplicationEntity>> = repository.allApplications
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allProfiles: StateFlow<List<CitizenProfileEntity>> = repository.allProfiles
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedTab = MutableStateFlow(0) // 0: Home, 1: Form, 2: Track, 3: Profiles, 4: Tools
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    private val _formState = MutableStateFlow(FormDraftState())
    val formState: StateFlow<FormDraftState> = _formState.asStateFlow()

    private val _trackedApplication = MutableStateFlow<CertificateApplicationEntity?>(null)
    val trackedApplication: StateFlow<CertificateApplicationEntity?> = _trackedApplication.asStateFlow()

    private val _trackingError = MutableStateFlow<String?>(null)
    val trackingError: StateFlow<String?> = _trackingError.asStateFlow()

    private val _recentSubmittedApp = MutableStateFlow<CertificateApplicationEntity?>(null)
    val recentSubmittedApp: StateFlow<CertificateApplicationEntity?> = _recentSubmittedApp.asStateFlow()

    private val _isHindiMode = MutableStateFlow(true)
    val isHindiMode: StateFlow<Boolean> = _isHindiMode.asStateFlow()

    fun toggleLanguage() {
        _isHindiMode.value = !_isHindiMode.value
    }

    fun setTab(index: Int) {
        _selectedTab.value = index
    }

    fun startNewApplication(type: CertificateType) {
        // Auto-check if we have a default citizen profile to pre-fill
        val defaultProf = allProfiles.value.firstOrNull { it.isDefault } ?: allProfiles.value.firstOrNull()
        if (defaultProf != null) {
            _formState.value = FormDraftState(
                certType = type,
                issuingLevel = IssuingLevel.REVENUE_OFFICER,
                applicantNameEn = defaultProf.fullNameEn,
                applicantNameHi = defaultProf.fullNameHi,
                gender = defaultProf.gender,
                mobile = defaultProf.mobile,
                email = defaultProf.email,
                fatherName = defaultProf.fatherName,
                motherName = defaultProf.motherName,
                spouseName = defaultProf.spouseName,
                district = defaultProf.district,
                subDivision = defaultProf.subDivision,
                block = defaultProf.block,
                panchayatOrWard = defaultProf.panchayatOrWard,
                village = defaultProf.village,
                postOffice = defaultProf.postOffice,
                policeStation = defaultProf.policeStation,
                pinCode = defaultProf.pinCode,
                annualIncome = defaultProf.defaultAnnualIncome,
                casteName = defaultProf.casteName,
                currentStep = 0
            )
        } else {
            _formState.value = FormDraftState(certType = type, currentStep = 0)
        }
        _selectedTab.value = 1 // Go to Form tab
    }

    fun updateFormState(transform: (FormDraftState) -> FormDraftState) {
        _formState.value = transform(_formState.value)
    }

    fun fillFromProfile(profile: CitizenProfileEntity) {
        _formState.value = _formState.value.copy(
            applicantNameEn = profile.fullNameEn,
            applicantNameHi = profile.fullNameHi,
            gender = profile.gender,
            mobile = profile.mobile,
            email = profile.email,
            fatherName = profile.fatherName,
            motherName = profile.motherName,
            spouseName = profile.spouseName,
            district = profile.district,
            subDivision = profile.subDivision,
            block = profile.block,
            panchayatOrWard = profile.panchayatOrWard,
            village = profile.village,
            postOffice = profile.postOffice,
            policeStation = profile.policeStation,
            pinCode = profile.pinCode,
            annualIncome = profile.defaultAnnualIncome,
            casteName = profile.casteName
        )
    }

    fun onDistrictChanged(districtName: String) {
        val distObj = BiharDistrictsData.getDistrictByName(districtName)
        val firstSub = distObj?.subDivisions?.firstOrNull()?.name ?: ""
        val firstBlock = distObj?.subDivisions?.firstOrNull()?.blocks?.firstOrNull() ?: ""
        _formState.value = _formState.value.copy(
            district = districtName,
            subDivision = firstSub,
            block = firstBlock
        )
    }

    fun onSubDivisionChanged(subName: String) {
        val distObj = BiharDistrictsData.getDistrictByName(_formState.value.district)
        val sub = distObj?.subDivisions?.find { it.name == subName }
        val firstBlock = sub?.blocks?.firstOrNull() ?: ""
        _formState.value = _formState.value.copy(
            subDivision = subName,
            block = firstBlock
        )
    }

    fun onApplicantNameEnChanged(text: String) {
        val autoHi = BiharSevaUtils.suggestHindi(text)
        _formState.value = _formState.value.copy(
            applicantNameEn = text,
            applicantNameHi = if (_formState.value.applicantNameHi.isEmpty() || _formState.value.applicantNameHi == BiharSevaUtils.suggestHindi(_formState.value.applicantNameEn)) autoHi else _formState.value.applicantNameHi
        )
    }

    fun nextFormStep() {
        if (_formState.value.currentStep < 4) {
            _formState.value = _formState.value.copy(currentStep = _formState.value.currentStep + 1)
        }
    }

    fun prevFormStep() {
        if (_formState.value.currentStep > 0) {
            _formState.value = _formState.value.copy(currentStep = _formState.value.currentStep - 1)
        }
    }

    fun submitCurrentApplication() {
        val draft = _formState.value
        val refNo = BiharSevaUtils.generateRtpsRefNo(draft.certType.officialPrefix)
        val now = System.currentTimeMillis()
        val deliveryDate = now + (draft.certType.deliveryDays.toLong() * 24 * 60 * 60 * 1000)

        val totalIncome = draft.incomeAgriculture + draft.incomeBusiness + draft.incomeService + draft.incomeOther

        val entity = CertificateApplicationEntity(
            applicationRefNo = refNo,
            certificateType = draft.certType.name,
            issuingLevel = draft.issuingLevel.id,
            applicantNameEn = draft.applicantNameEn.ifBlank { "Citizen Applicant" },
            applicantNameHi = draft.applicantNameHi.ifBlank { "आवेदक" },
            gender = draft.gender,
            mobile = draft.mobile.ifBlank { "9800000000" },
            email = draft.email,
            fatherName = draft.fatherName.ifBlank { "Father Name" },
            motherName = draft.motherName.ifBlank { "Mother Name" },
            spouseName = draft.spouseName,
            district = draft.district,
            subDivision = draft.subDivision,
            block = draft.block,
            localBodyType = draft.localBodyType.nameEn,
            panchayatOrWard = draft.panchayatOrWard.ifBlank { "Ward 1" },
            village = draft.village.ifBlank { draft.block },
            postOffice = draft.postOffice.ifBlank { draft.block },
            policeStation = draft.policeStation.ifBlank { draft.block },
            pinCode = draft.pinCode.ifBlank { "800001" },
            annualIncome = if (totalIncome > 0) totalIncome else draft.annualIncome,
            incomeAgriculture = draft.incomeAgriculture,
            incomeBusiness = draft.incomeBusiness,
            incomeService = draft.incomeService,
            incomeOther = draft.incomeOther,
            casteCategory = draft.casteCategory.id,
            casteName = draft.casteName,
            residenceType = draft.residenceType,
            purpose = draft.purpose,
            status = "SUBMITTED",
            appliedDate = now,
            expectedDeliveryDate = deliveryDate,
            remarks = "Submitted to RTPS Bihar portal. Assigned to Revenue Officer (${draft.block} Anchal)."
        )

        viewModelScope.launch {
            repository.saveApplication(entity)
            _recentSubmittedApp.value = entity
            _trackedApplication.value = entity
        }
    }

    fun dismissRecentSubmission() {
        _recentSubmittedApp.value = null
    }

    fun trackApplicationByRef(refNo: String) {
        val query = refNo.trim().uppercase()
        if (query.isEmpty()) {
            _trackingError.value = "कृपया आवेदन संख्या दर्ज करें (Please enter Application Ref No)"
            return
        }

        viewModelScope.launch {
            // First check local database
            val localApp = repository.getApplicationByRefNo(query)
            if (localApp != null) {
                _trackedApplication.value = localApp
                _trackingError.value = null
            } else {
                // If not found locally, create a simulated live RTPS lookup response for any valid Bihar RTPS pattern
                val type = when {
                    query.startsWith("BRCCO") -> CertificateType.RESIDENCE
                    query.startsWith("BICCO") -> CertificateType.INCOME
                    query.startsWith("BCCCO") -> CertificateType.CASTE
                    query.startsWith("BNCCO") -> CertificateType.NCL
                    query.startsWith("BEWCO") -> CertificateType.EWS
                    query.startsWith("BCHCO") -> CertificateType.CHARACTER
                    else -> CertificateType.RESIDENCE
                }

                val now = System.currentTimeMillis()
                val liveFound = CertificateApplicationEntity(
                    applicationRefNo = query,
                    certificateType = type.name,
                    issuingLevel = "RO",
                    applicantNameEn = "Verified Citizen",
                    applicantNameHi = "सत्यापित नागरिक",
                    gender = "Male",
                    mobile = "98******10",
                    email = "c*****@gmail.com",
                    fatherName = "Verified Father",
                    motherName = "Verified Mother",
                    district = "Patna",
                    subDivision = "Patna Sadar (पटना सदर)",
                    block = "Phulwari Sharif",
                    localBodyType = "Gram Panchayat",
                    panchayatOrWard = "Ward No. 04",
                    village = "Phulwari Sharif",
                    postOffice = "Phulwari",
                    policeStation = "Phulwari",
                    pinCode = "800002",
                    status = "UNDER_REVIEW",
                    appliedDate = now - (3L * 24 * 60 * 60 * 1000),
                    expectedDeliveryDate = now + (7L * 24 * 60 * 60 * 1000),
                    remarks = "Application verified by Circle Office. Sent for field verification."
                )

                _trackedApplication.value = liveFound
                _trackingError.value = null
            }
        }
    }

    fun clearTracking() {
        _trackedApplication.value = null
        _trackingError.value = null
    }

    fun deleteApplication(id: Long) {
        viewModelScope.launch {
            repository.deleteApplication(id)
            if (_trackedApplication.value?.id == id) {
                _trackedApplication.value = null
            }
        }
    }

    fun markDownloaded(id: Long) {
        viewModelScope.launch {
            val app = repository.getApplicationById(id)
            if (app != null) {
                repository.updateApplication(app.copy(isDownloaded = true, status = "DELIVERED"))
                if (_trackedApplication.value?.id == id) {
                    _trackedApplication.value = app.copy(isDownloaded = true, status = "DELIVERED")
                }
            }
        }
    }

    fun saveCitizenProfile(profile: CitizenProfileEntity) {
        viewModelScope.launch {
            if (profile.id == 0L) {
                repository.saveProfile(profile)
            } else {
                repository.updateProfile(profile)
            }
        }
    }

    fun deleteCitizenProfile(id: Long) {
        viewModelScope.launch {
            repository.deleteProfile(id)
        }
    }

    fun calculateTrackingStages(app: CertificateApplicationEntity): List<TrackingStage> {
        val isReady = app.status == "READY" || app.status == "DELIVERED"
        val isApproved = isReady || app.status == "APPROVED"
        val isReview = isApproved || app.status == "UNDER_REVIEW"
        val isSubmitted = true

        val dateAppliedStr = BiharSevaUtils.formatDate(app.appliedDate)
        val dateDeliveryStr = BiharSevaUtils.formatDate(app.expectedDeliveryDate)

        return listOf(
            TrackingStage(
                titleEn = "Application Submission",
                titleHi = "आवेदन प्रविष्टि / प्राप्ति",
                isCompleted = true,
                isCurrent = !isReview && !isApproved,
                dateString = dateAppliedStr,
                officerRole = "RTPS Anchal Counter / Online"
            ),
            TrackingStage(
                titleEn = "Circle Officer / RO Scrutiny",
                titleHi = "राजस्व अधिकारी द्वारा प्रारंभिक जांच",
                isCompleted = isReview || isApproved,
                isCurrent = isReview && !isApproved,
                dateString = if (isReview) dateAppliedStr else "Pending",
                officerRole = "Revenue Officer (${app.block})"
            ),
            TrackingStage(
                titleEn = "Field / Land Record Verification",
                titleHi = "हल्का कर्मचारी / राजस्व कर्मचारी सत्यापन",
                isCompleted = isApproved,
                isCurrent = isReview && !isApproved,
                dateString = if (isApproved) dateAppliedStr else "In Progress",
                officerRole = "Karamchari / CI Inspection"
            ),
            TrackingStage(
                titleEn = "Digital Signature & Approval",
                titleHi = "डिजिटल हस्ताक्षर एवं अनुमोदन",
                isCompleted = isApproved,
                isCurrent = isApproved && !isReady,
                dateString = if (isApproved) dateDeliveryStr else "Pending",
                officerRole = "Circle Officer / SDO"
            ),
            TrackingStage(
                titleEn = "Certificate Delivered / Ready",
                titleHi = "प्रमाण पत्र जारी / डाउनलोड हेतु तैयार",
                isCompleted = isReady,
                isCurrent = isReady,
                dateString = if (isReady) dateDeliveryStr else "Est: $dateDeliveryStr",
                officerRole = "RTPS ServicePlus Portal"
            )
        )
    }
}
