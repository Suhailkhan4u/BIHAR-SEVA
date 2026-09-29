package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.CitizenProfileEntity
import com.example.data.model.BiharDistrictsData
import com.example.data.model.CasteCategory
import com.example.data.model.CertificateType
import com.example.data.model.IssuingLevel
import com.example.data.model.LocalBodyType
import com.example.ui.BiharSevaViewModel
import com.example.ui.components.AcknowledgementReceiptDialog

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CertificateFormScreen(
    viewModel: BiharSevaViewModel,
    onBackToHome: () -> Unit
) {
    val formState by viewModel.formState.collectAsStateWithLifecycle()
    val profiles by viewModel.allProfiles.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val recentSubmitted by viewModel.recentSubmittedApp.collectAsStateWithLifecycle()

    var showProfilePicker by remember { mutableStateOf(false) }

    val stepTitles = if (isHindi) {
        listOf("स्तर व सेवा", "व्यक्तिगत विवरण", "निवास का पता", "प्रमाण पत्र विवरण", "समीक्षा व पावती")
    } else {
        listOf("Level & Type", "Personal Details", "Address", "Certificate Data", "Review & Slip")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isHindi) formState.certType.nameHi else formState.certType.nameEn,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "प्रपत्र भरें (Step ${formState.currentStep + 1} of 5)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackToHome, modifier = Modifier.testTag("form_back_btn")) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Step Progress Indicator
            StepProgressBar(currentStep = formState.currentStep, steps = stepTitles)

            // Auto-fill from Citizen Profile Bar
            if (profiles.isNotEmpty() && formState.currentStep <= 2) {
                ProfileAutoFillBar(
                    profiles = profiles,
                    onSelectProfile = { profile ->
                        viewModel.fillFromProfile(profile)
                    }
                )
            }

            // Scrollable Content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    when (formState.currentStep) {
                        0 -> StepLevelAndType(formState = formState, viewModel = viewModel, isHindi = isHindi)
                        1 -> StepPersonalDetails(formState = formState, viewModel = viewModel, isHindi = isHindi)
                        2 -> StepAddressDetails(formState = formState, viewModel = viewModel, isHindi = isHindi)
                        3 -> StepCertificateSpecific(formState = formState, viewModel = viewModel, isHindi = isHindi)
                        4 -> StepReviewAndSubmit(formState = formState, viewModel = viewModel, isHindi = isHindi)
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            // Bottom Navigation Buttons
            Surface(
                tonalElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (formState.currentStep > 0) {
                        OutlinedButton(
                            onClick = { viewModel.prevFormStep() },
                            modifier = Modifier.testTag("form_prev_btn")
                        ) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isHindi) "पिछला" else "Back")
                        }
                    } else {
                        Spacer(modifier = Modifier.width(10.dp))
                    }

                    if (formState.currentStep < 4) {
                        Button(
                            onClick = { viewModel.nextFormStep() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            modifier = Modifier.testTag("form_next_btn")
                        ) {
                            Text(if (isHindi) "आगे बढ़ें" else "Next Step")
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next")
                        }
                    } else {
                        Button(
                            onClick = { viewModel.submitCurrentApplication() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                            modifier = Modifier.testTag("form_submit_btn")
                        ) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Submit")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isHindi) "आवेदन जमा करें व पावती लें" else "Submit & Get Slip")
                        }
                    }
                }
            }
        }
    }

    // Show Acknowledgement Slip upon submission
    recentSubmitted?.let { app ->
        AcknowledgementReceiptDialog(
            application = app,
            onDismiss = {
                viewModel.dismissRecentSubmission()
                onBackToHome()
            }
        )
    }
}

@Composable
private fun StepProgressBar(currentStep: Int, steps: List<String>) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            steps.forEachIndexed { index, title ->
                val isDone = index < currentStep
                val isCurrent = index == currentStep

                val bgColor = when {
                    isDone -> MaterialTheme.colorScheme.tertiary
                    isCurrent -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.outlineVariant
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(bgColor, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isDone) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Done",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                        } else {
                            Text(
                                text = "${index + 1}",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (isCurrent) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = title,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileAutoFillBar(
    profiles: List<CitizenProfileEntity>,
    onSelectProfile: (CitizenProfileEntity) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "सेव किए गए प्रोफ़ाइल से स्वतः भरें:",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            profiles.firstOrNull()?.let { prof ->
                OutlinedButton(
                    onClick = { onSelectProfile(prof) },
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    modifier = Modifier.height(28.dp).testTag("autofill_profile_btn")
                ) {
                    Text(prof.profileLabel, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// STEP 0: Level & Service
@Composable
private fun StepLevelAndType(
    formState: com.example.ui.FormDraftState,
    viewModel: BiharSevaViewModel,
    isHindi: Boolean
) {
    Text(
        text = if (isHindi) "1. आवेदन का स्तर चुनें (Select Authority Level)" else "1. Select Issuing Authority Level",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )

    Spacer(modifier = Modifier.height(8.dp))

    IssuingLevel.values().forEach { level ->
        val isSelected = formState.issuingLevel == level
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clickable { viewModel.updateFormState { it.copy(issuingLevel = level) } },
            border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else CardDefaults.outlinedCardBorder(),
            colors = CardDefaults.cardColors(
                containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent, CircleShape)
                        .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color.White, CircleShape)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = if (isHindi) level.nameHi else level.nameEn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = if (isHindi) "सक्षम प्राधिकारी: ${level.authorityHi}" else "Authority: ${level.authorityEn}",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = if (isHindi) "प्रमाण पत्र का प्रकार बदलें (Change Certificate)" else "Select Certificate Type",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )
    Spacer(modifier = Modifier.height(8.dp))

    CertificateType.values().forEach { type ->
        val isSelected = formState.certType == type
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 3.dp)
                .clickable { viewModel.updateFormState { it.copy(certType = type) } },
            colors = CardDefaults.cardColors(
                containerColor = if (isSelected) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface
            ),
            border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary) else CardDefaults.outlinedCardBorder()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) type.nameHi else type.nameEn,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "समय सीमा: ${type.deliveryDays} कार्य दिवस • शुल्क: ₹0 (FREE)",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Selected",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

// STEP 1: Personal Details
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StepPersonalDetails(
    formState: com.example.ui.FormDraftState,
    viewModel: BiharSevaViewModel,
    isHindi: Boolean
) {
    Text(
        text = if (isHindi) "2. आवेदक का विवरण (Personal Details)" else "2. Applicant Personal Details",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )

    Spacer(modifier = Modifier.height(12.dp))

    // English Name
    OutlinedTextField(
        value = formState.applicantNameEn,
        onValueChange = { viewModel.onApplicantNameEnChanged(it) },
        label = { Text("आवेदक का नाम (Name in English) *") },
        placeholder = { Text("उदा. Ramesh Kumar") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("applicant_name_en_input")
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Hindi Name with Auto-Suggest
    OutlinedTextField(
        value = formState.applicantNameHi,
        onValueChange = { text -> viewModel.updateFormState { it.copy(applicantNameHi = text) } },
        label = { Text("आवेदक का नाम (Name in Hindi) *") },
        placeholder = { Text("उदा. रमेश कुमार") },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Translate, contentDescription = "Hindi", tint = MaterialTheme.colorScheme.primary)
        },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("applicant_name_hi_input")
    )

    Spacer(modifier = Modifier.height(12.dp))

    // Gender selection
    Text("लिंग (Gender) *", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf("Male (पुरुष)", "Female (महिला)", "Third Gender (तृतीय लिंग)").forEach { g ->
            FilterChip(
                selected = formState.gender == g,
                onClick = { viewModel.updateFormState { it.copy(gender = g) } },
                label = { Text(g, fontSize = 11.sp) }
            )
        }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Mobile & Email
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = formState.mobile,
            onValueChange = { text -> viewModel.updateFormState { it.copy(mobile = text.take(10)) } },
            label = { Text("मोबाइल नंबर *") },
            placeholder = { Text("10 अंक") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier
                .weight(1f)
                .testTag("applicant_mobile_input")
        )

        OutlinedTextField(
            value = formState.email,
            onValueChange = { text -> viewModel.updateFormState { it.copy(email = text) } },
            label = { Text("ईमेल (Email)") },
            placeholder = { Text("optional") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.weight(1.2f)
        )
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Father's Name
    OutlinedTextField(
        value = formState.fatherName,
        onValueChange = { text -> viewModel.updateFormState { it.copy(fatherName = text) } },
        label = { Text("पिता का नाम (Father's Name) *") },
        placeholder = { Text("Father's Name") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("father_name_input")
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Mother's Name
    OutlinedTextField(
        value = formState.motherName,
        onValueChange = { text -> viewModel.updateFormState { it.copy(motherName = text) } },
        label = { Text("माता का नाम (Mother's Name) *") },
        placeholder = { Text("Mother's Name") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("mother_name_input")
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Husband/Spouse Name
    OutlinedTextField(
        value = formState.spouseName,
        onValueChange = { text -> viewModel.updateFormState { it.copy(spouseName = text) } },
        label = { Text("पति का नाम (Husband's Name - यदि विवाहित महिला हों)") },
        placeholder = { Text("Husband's Name (if applicable)") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

// STEP 2: Address Hierarchy (District -> Sub-Division -> Block -> Panchayat/Ward)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StepAddressDetails(
    formState: com.example.ui.FormDraftState,
    viewModel: BiharSevaViewModel,
    isHindi: Boolean
) {
    Text(
        text = if (isHindi) "3. आवासीय पता (Residential Address Hierarchy)" else "3. Residential Address Hierarchy",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )

    Spacer(modifier = Modifier.height(10.dp))

    // State is fixed to Bihar
    OutlinedTextField(
        value = "बिहार (Bihar)",
        onValueChange = {},
        enabled = false,
        label = { Text("राज्य (State)") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // District Selector
    var districtExpanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = districtExpanded,
        onExpandedChange = { districtExpanded = !districtExpanded }
    ) {
        OutlinedTextField(
            value = formState.district,
            onValueChange = {},
            readOnly = true,
            label = { Text("जिला (District) *") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = districtExpanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .testTag("district_dropdown")
        )
        ExposedDropdownMenu(
            expanded = districtExpanded,
            onDismissRequest = { districtExpanded = false }
        ) {
            BiharDistrictsData.districts.forEach { dist ->
                DropdownMenuItem(
                    text = { Text("${dist.nameEn} (${dist.nameHi})") },
                    onClick = {
                        viewModel.onDistrictChanged(dist.nameEn)
                        districtExpanded = false
                    }
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Sub-division Selector
    val currentDistrictObj = BiharDistrictsData.getDistrictByName(formState.district)
    val subDivisions = currentDistrictObj?.subDivisions ?: emptyList()
    var subExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = subExpanded,
        onExpandedChange = { subExpanded = !subExpanded }
    ) {
        OutlinedTextField(
            value = formState.subDivision,
            onValueChange = {},
            readOnly = true,
            label = { Text("अनुमंडल (Sub-Division) *") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = subExpanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .testTag("subdivision_dropdown")
        )
        ExposedDropdownMenu(
            expanded = subExpanded,
            onDismissRequest = { subExpanded = false }
        ) {
            subDivisions.forEach { sub ->
                DropdownMenuItem(
                    text = { Text(sub.name) },
                    onClick = {
                        viewModel.onSubDivisionChanged(sub.name)
                        subExpanded = false
                    }
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Block / Anchal Selector
    val currentSubObj = subDivisions.find { it.name == formState.subDivision }
    val blocks = currentSubObj?.blocks ?: listOf(formState.block)
    var blockExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = blockExpanded,
        onExpandedChange = { blockExpanded = !blockExpanded }
    ) {
        OutlinedTextField(
            value = formState.block,
            onValueChange = {},
            readOnly = true,
            label = { Text("प्रखंड / अंचल (Block / Anchal) *") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = blockExpanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .testTag("block_dropdown")
        )
        ExposedDropdownMenu(
            expanded = blockExpanded,
            onDismissRequest = { blockExpanded = false }
        ) {
            blocks.forEach { b ->
                DropdownMenuItem(
                    text = { Text(b) },
                    onClick = {
                        viewModel.updateFormState { it.copy(block = b) }
                        blockExpanded = false
                    }
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Local Body Type (Gram Panchayat / Nagar Nigam / Nagar Parishad)
    Text("स्थानीय निकाय का प्रकार (Local Body Type) *", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        LocalBodyType.values().forEach { body ->
            FilterChip(
                selected = formState.localBodyType == body,
                onClick = { viewModel.updateFormState { it.copy(localBodyType = body) } },
                label = { Text(if (isHindi) body.nameHi else body.nameEn, fontSize = 11.sp) }
            )
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    OutlinedTextField(
        value = formState.panchayatOrWard,
        onValueChange = { text -> viewModel.updateFormState { it.copy(panchayatOrWard = text) } },
        label = { Text("ग्राम पंचायत का नाम / वार्ड संख्या (Ward / Panchayat) *") },
        placeholder = { Text("उदा. Ward No. 12 या रामपुर पंचायत") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Village, Post Office, Police Station, PIN
    OutlinedTextField(
        value = formState.village,
        onValueChange = { text -> viewModel.updateFormState { it.copy(village = text) } },
        label = { Text("ग्राम / मोहल्ला (Village / Mohalla) *") },
        placeholder = { Text("Village / Mohalla") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = formState.postOffice,
            onValueChange = { text -> viewModel.updateFormState { it.copy(postOffice = text) } },
            label = { Text("डाकघर (Post Office) *") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )

        OutlinedTextField(
            value = formState.policeStation,
            onValueChange = { text -> viewModel.updateFormState { it.copy(policeStation = text) } },
            label = { Text("थाना (Police Station) *") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
    }

    Spacer(modifier = Modifier.height(8.dp))

    OutlinedTextField(
        value = formState.pinCode,
        onValueChange = { text -> viewModel.updateFormState { it.copy(pinCode = text.take(6)) } },
        label = { Text("पिन कोड (PIN Code) *") },
        placeholder = { Text("6 अंक e.g. 800001") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

// STEP 3: Certificate Specific Data
@Composable
private fun StepCertificateSpecific(
    formState: com.example.ui.FormDraftState,
    viewModel: BiharSevaViewModel,
    isHindi: Boolean
) {
    Text(
        text = if (isHindi) "4. ${formState.certType.nameHi} - विशिष्ट विवरण" else "4. ${formState.certType.nameEn} Details",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )

    Spacer(modifier = Modifier.height(10.dp))

    when (formState.certType) {
        CertificateType.RESIDENCE -> {
            Text("निवास का प्रकार (Type of Residence) *", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("स्थायी (Permanent)", "अस्थायी (Temporary)").forEach { res ->
                    FilterChip(
                        selected = formState.residenceType == res,
                        onClick = { viewModel.updateFormState { it.copy(residenceType = res) } },
                        label = { Text(res) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.purpose,
                onValueChange = { text -> viewModel.updateFormState { it.copy(purpose = text) } },
                label = { Text("आवेदन का उद्देश्य (Purpose of Application)") },
                placeholder = { Text("उदा. सरकारी नौकरी, कॉलेज नामांकन, राशन कार्ड") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        CertificateType.INCOME -> {
            Text(
                text = "वार्षिक आय के स्रोत (Annual Income Sources in ₹)",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Income from Agriculture
            OutlinedTextField(
                value = formState.incomeAgriculture.toString(),
                onValueChange = { text ->
                    val num = text.toLongOrNull() ?: 0L
                    viewModel.updateFormState { it.copy(incomeAgriculture = num) }
                },
                label = { Text("कृषि से आय (Income from Agriculture - ₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Income from Business
            OutlinedTextField(
                value = formState.incomeBusiness.toString(),
                onValueChange = { text ->
                    val num = text.toLongOrNull() ?: 0L
                    viewModel.updateFormState { it.copy(incomeBusiness = num) }
                },
                label = { Text("व्यवसाय से आय (Income from Business - ₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Income from Service
            OutlinedTextField(
                value = formState.incomeService.toString(),
                onValueChange = { text ->
                    val num = text.toLongOrNull() ?: 0L
                    viewModel.updateFormState { it.copy(incomeService = num) }
                },
                label = { Text("सरकारी/निजी सेवा से आय (Income from Employment - ₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Income from other sources
            OutlinedTextField(
                value = formState.incomeOther.toString(),
                onValueChange = { text ->
                    val num = text.toLongOrNull() ?: 0L
                    viewModel.updateFormState { it.copy(incomeOther = num) }
                },
                label = { Text("अन्य स्रोतों से आय (Income from Other Sources - ₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Total Income Badge
            val total = formState.incomeAgriculture + formState.incomeBusiness + formState.incomeService + formState.incomeOther
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("कुल वार्षिक आय (Total Annual Income):", fontWeight = FontWeight.Bold)
                    Text("₹$total", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onTertiaryContainer)
                }
            }
        }

        CertificateType.CASTE, CertificateType.NCL, CertificateType.EWS -> {
            Text("जाति वर्ग (Caste Category) *", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                CasteCategory.values().forEach { cat ->
                    FilterChip(
                        selected = formState.casteCategory == cat,
                        onClick = { viewModel.updateFormState { it.copy(casteCategory = cat) } },
                        label = { Text(if (isHindi) cat.nameHi else cat.nameEn, fontSize = 11.sp) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = formState.casteName,
                onValueChange = { text -> viewModel.updateFormState { it.copy(casteName = text) } },
                label = { Text("जाति का नाम (Caste Name) *") },
                placeholder = { Text("उदा. कुशवाहा / यादव / कुर्मी / रविदास / पासवान") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (formState.certType == CertificateType.NCL) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "क्रीमी लेयर रहित (NCL) घोषणा: अभ्यर्थी के माता-पिता की वार्षिक आय ₹8,00,000 (आठ लाख) से कम है एवं वे क्रीमी लेयर के दायरे में नहीं आते हैं।",
                        fontSize = 11.sp,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }

        CertificateType.CHARACTER -> {
            OutlinedTextField(
                value = formState.purpose,
                onValueChange = { text -> viewModel.updateFormState { it.copy(purpose = text) } },
                label = { Text("चरित्र प्रमाण पत्र का प्रयोजन (Purpose) *") },
                placeholder = { Text("उदा. सरकारी सेवा, शस्त्र लाइसेंस, संवेदक निविदा") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// STEP 4: Review, Documents & Self-Declaration
@Composable
private fun StepReviewAndSubmit(
    formState: com.example.ui.FormDraftState,
    viewModel: BiharSevaViewModel,
    isHindi: Boolean
) {
    Text(
        text = if (isHindi) "5. अंतिम समीक्षा एवं स्व-घोषणा (Review & Declaration)" else "5. Final Review & Declaration",
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall
    )

    Spacer(modifier = Modifier.height(10.dp))

    // Summary Card
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "आवेदन सारांश (Summary)",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(6.dp))

            SummaryLine("सेवा:", "${formState.certType.nameHi} (${formState.issuingLevel.nameEn})")
            SummaryLine("आवेदक:", "${formState.applicantNameEn} / ${formState.applicantNameHi}")
            SummaryLine("पिता:", formState.fatherName)
            SummaryLine("मोबाइल:", formState.mobile)
            SummaryLine("जिला / प्रखंड:", "${formState.district}, ${formState.block}")
            SummaryLine("पंचायत / वार्ड:", formState.panchayatOrWard)
            SummaryLine("समय सीमा:", "${formState.certType.deliveryDays} कार्य दिवस (RTPS Act)")
            SummaryLine("शुल्क:", "निःशुल्क (FREE ₹0)")
        }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Documents Checklist
    Text(
        text = "आवश्यक दस्तावेज चेकलिस्ट (Document Checklist)",
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(6.dp))

    formState.certType.requiredDocs.forEach { doc ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = doc, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Statutory Declaration
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = formState.isAgreedDeclaration,
                onCheckedChange = { checked -> viewModel.updateFormState { it.copy(isAgreedDeclaration = checked) } }
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "मैं प्रमाणित करता/करती हूँ कि मेरे द्वारा दी गई सभी जानकारी पूर्णतः सत्य एवं सही है। यदि कोई जानकारी असत्य पाई जाती है तो RTPS अधिनियम एवं IPC के तहत मेरी जवाबदेही होगी।",
                fontSize = 11.sp,
                lineHeight = 15.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun SummaryLine(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
    }
}
