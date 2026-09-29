package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.CitizenProfileEntity
import com.example.data.model.CertificateType
import com.example.ui.BiharSevaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilesScreen(
    viewModel: BiharSevaViewModel,
    onStartApplicationWithProfile: (CertificateType, CitizenProfileEntity) -> Unit
) {
    val profiles by viewModel.allProfiles.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiMode.collectAsStateWithLifecycle()

    var showAddDialog by remember { mutableStateOf(false) }
    var editingProfile by remember { mutableStateOf<CitizenProfileEntity?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isHindi) "नागरिक प्रोफ़ाइल (1-Tap Auto-fill)" else "Citizen Master Profiles",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = Color.White,
                modifier = Modifier.testTag("add_profile_fab")
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Profile")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (isHindi)
                                "यहाँ अपने एवं परिवार का विवरण एक बार सहेजें। इसके बाद किसी भी प्रमाण पत्र के लिए बार-बार पता और नाम भरने की आवश्यकता नहीं होगी!"
                            else
                                "Save personal & address details once. Auto-fill all 20+ fields in any certificate application with 1-tap!",
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            if (profiles.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            modifier = Modifier.size(56.dp),
                            tint = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (isHindi) "कोई प्रोफ़ाइल नहीं मिली" else "No Citizen Profiles Added",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (isHindi) "निचले + बटन से अपनी पहली प्रोफ़ाइल जोड़ें" else "Tap the + button below to create one",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(profiles) { profile ->
                    CitizenProfileItemCard(
                        profile = profile,
                        isHindi = isHindi,
                        onDelete = { viewModel.deleteCitizenProfile(profile.id) },
                        onApplyResidence = {
                            viewModel.fillFromProfile(profile)
                            viewModel.startNewApplication(CertificateType.RESIDENCE)
                        },
                        onApplyIncome = {
                            viewModel.fillFromProfile(profile)
                            viewModel.startNewApplication(CertificateType.INCOME)
                        },
                        onApplyCaste = {
                            viewModel.fillFromProfile(profile)
                            viewModel.startNewApplication(CertificateType.CASTE)
                        }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        ProfileEditDialog(
            existing = null,
            onDismiss = { showAddDialog = false },
            onSave = { newProf ->
                viewModel.saveCitizenProfile(newProf)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun CitizenProfileItemCard(
    profile: CitizenProfileEntity,
    isHindi: Boolean,
    onDelete: () -> Unit,
    onApplyResidence: () -> Unit,
    onApplyIncome: () -> Unit,
    onApplyCaste: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("profile_card_${profile.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = profile.fullNameEn.take(1).uppercase(),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = profile.profileLabel,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "${profile.fullNameEn} (${profile.fullNameHi})",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "पिता: ${profile.fatherName} • माता: ${profile.motherName}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "पता: ${profile.village}, ${profile.block}, ${profile.district} - ${profile.pinCode}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "मोबाइल: ${profile.mobile} • जाति वर्ग: ${profile.casteCategory} (${profile.casteName})",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Quick Create buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedButton(
                    onClick = onApplyResidence,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    modifier = Modifier.weight(1f).height(32.dp)
                ) {
                    Text("+ निवास", fontSize = 11.sp)
                }

                OutlinedButton(
                    onClick = onApplyIncome,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    modifier = Modifier.weight(1f).height(32.dp)
                ) {
                    Text("+ आय", fontSize = 11.sp)
                }

                OutlinedButton(
                    onClick = onApplyCaste,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    modifier = Modifier.weight(1f).height(32.dp)
                ) {
                    Text("+ जाति", fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
private fun ProfileEditDialog(
    existing: CitizenProfileEntity?,
    onDismiss: () -> Unit,
    onSave: (CitizenProfileEntity) -> Unit
) {
    var label by remember { mutableStateOf(existing?.profileLabel ?: "Self (स्वयं)") }
    var nameEn by remember { mutableStateOf(existing?.fullNameEn ?: "") }
    var nameHi by remember { mutableStateOf(existing?.fullNameHi ?: "") }
    var gender by remember { mutableStateOf(existing?.gender ?: "Male (पुरुष)") }
    var mobile by remember { mutableStateOf(existing?.mobile ?: "") }
    var father by remember { mutableStateOf(existing?.fatherName ?: "") }
    var mother by remember { mutableStateOf(existing?.motherName ?: "") }
    var district by remember { mutableStateOf(existing?.district ?: "Patna") }
    var block by remember { mutableStateOf(existing?.block ?: "Patna Sadar") }
    var village by remember { mutableStateOf(existing?.village ?: "") }
    var pin by remember { mutableStateOf(existing?.pinCode ?: "800001") }
    var caste by remember { mutableStateOf(existing?.casteName ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "नागरिक प्रोफ़ाइल जोड़ें (Save Citizen Profile)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it },
                    label = { Text("प्रोफ़ाइल लेबल (उदा. Self, Father, Sister)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = nameEn,
                    onValueChange = { nameEn = it },
                    label = { Text("नाम (English) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = nameHi,
                    onValueChange = { nameHi = it },
                    label = { Text("नाम (हिन्दी)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = mobile,
                    onValueChange = { mobile = it.take(10) },
                    label = { Text("मोबाइल नंबर *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = father,
                    onValueChange = { father = it },
                    label = { Text("पिता का नाम *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = mother,
                    onValueChange = { mother = it },
                    label = { Text("माता का नाम *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = district,
                    onValueChange = { district = it },
                    label = { Text("जिला *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = block,
                    onValueChange = { block = it },
                    label = { Text("प्रखंड / अंचल *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = village,
                    onValueChange = { village = it },
                    label = { Text("ग्राम / मोहल्ला *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = pin,
                    onValueChange = { pin = it },
                    label = { Text("पिन कोड") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = caste,
                    onValueChange = { caste = it },
                    label = { Text("जाति का नाम") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(onClick = onDismiss) {
                        Text("रद्द करें")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (nameEn.isNotBlank() && mobile.isNotBlank()) {
                                onSave(
                                    CitizenProfileEntity(
                                        id = existing?.id ?: 0L,
                                        profileLabel = label.ifBlank { "Citizen" },
                                        fullNameEn = nameEn,
                                        fullNameHi = nameHi.ifBlank { nameEn },
                                        gender = gender,
                                        mobile = mobile,
                                        email = "",
                                        fatherName = father,
                                        motherName = mother,
                                        district = district,
                                        subDivision = "$district Sadar",
                                        block = block,
                                        village = village,
                                        pinCode = pin,
                                        casteName = caste
                                    )
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("सहेजें (Save)")
                    }
                }
            }
        }
    }
}
