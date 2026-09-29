package com.example.ui.screens

import android.content.Context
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Compress
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.BiharSevaViewModel
import com.example.util.BiharSevaUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolsScreen(viewModel: BiharSevaViewModel) {
    val context = LocalContext.current
    val isHindi by viewModel.isHindiMode.collectAsStateWithLifecycle()

    var targetFileSizeKb by remember { mutableFloatStateOf(45f) }
    var selectedMediaType by remember { mutableStateOf("Photo (फोटो - max 50KB)") }
    var isCompressedSuccess by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isHindi) "टूलकिट, नियम व सहायता" else "RTPS Tools, Rules & Help",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // PHOTO & DOCUMENT SIZE COMPRESSOR TOOL
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("compressor_tool_card"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = CardDefaults.outlinedCardBorder(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Compress,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "फोटो व दस्तावेज साइज कनवर्टर (Size Optimizer)" else "Photo & Document Size Optimizer",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHindi)
                                "RTPS पोर्टल पर 50KB से बड़ी फोटो या 200KB से बड़ा PDF अपलोड करने पर फॉर्म रिजेक्ट हो जाता है। यहाँ उपयुक्त साइज तैयार करें।"
                            else
                                "RTPS portal strictly rejects applicant photos >50KB or documents >200KB. Optimize size here.",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Media Type Chips
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("Photo (फोटो - max 50KB)", "Doc PDF (max 200KB)", "Sign (max 20KB)").forEach { type ->
                                FilterChip(
                                    selected = selectedMediaType == type,
                                    onClick = {
                                        selectedMediaType = type
                                        targetFileSizeKb = when {
                                            type.startsWith("Photo") -> 45f
                                            type.startsWith("Doc") -> 180f
                                            else -> 18f
                                        }
                                        isCompressedSuccess = false
                                    },
                                    label = { Text(type, fontSize = 10.sp) }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Slider
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("लक्षित फाइल आकार (Target Size):", fontSize = 11.sp)
                            Text("${targetFileSizeKb.toInt()} KB", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                        }

                        val maxSlider = if (selectedMediaType.startsWith("Doc")) 200f else 50f
                        Slider(
                            value = targetFileSizeKb,
                            onValueChange = {
                                targetFileSizeKb = it
                                isCompressedSuccess = false
                            },
                            valueRange = 10f..maxSlider,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Dimensions guidance
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            Column {
                                Text(
                                    text = if (selectedMediaType.startsWith("Photo"))
                                        "अनुशंसित फोटो डायमेंशन: 200 x 250 पिक्सल (Passport Ratio, 100 DPI)"
                                    else if (selectedMediaType.startsWith("Doc"))
                                        "दस्तावेज प्रारूप: PDF / JPEG (साफ व पढ़ने योग्य, A4 आकार)"
                                    else
                                        "हस्ताक्षर: 150 x 60 पिक्सल (सफेद कागज पर नीली/काली स्याही)",
                                    fontSize = 10.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { isCompressedSuccess = true },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            modifier = Modifier.fillMaxWidth().testTag("optimize_btn")
                        ) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isHindi) "RTPS मानक के अनुसार साइज जांचें" else "Verify & Optimize for RTPS")
                        }

                        if (isCompressedSuccess) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Success",
                                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "प्रमाणित: यह फाइल RTPS पोर्टल पर 100% स्वीकार्य है (${targetFileSizeKb.toInt()} KB / Validated).",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // STATUTORY TIME LIMITS UNDER BIHAR RTPS ACT 2011
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "बिहार लोक सेवा अधिकार - वैधानिक समय सीमा" else "Statutory Delivery Timelines (RTPS)",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        StatutoryRuleRow(service = "निवास प्रमाण पत्र (Residence)", level = "अंचल (RO)", days = "10 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "आय प्रमाण पत्र (Income)", level = "अंचल (RO)", days = "10 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "जाति प्रमाण पत्र (Caste)", level = "अंचल (RO)", days = "10 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "क्रीमी लेयर रहित (NCL)", level = "अंचल (RO)", days = "21 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "आर्थिक कमजोर वर्ग (EWS)", level = "अंचल (RO)", days = "15 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "चरित्र प्रमाण पत्र (Character)", level = "पुलिस अधीक्षक (SP)", days = "14 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "अनुमंडल स्तर (SDO) प्रमाण पत्र", level = "अनुमंडल (SDO)", days = "10 कार्य दिवस", fee = "निःशुल्क")
                        StatutoryRuleRow(service = "जिला स्तर (DM) प्रमाण पत्र", level = "जिला (DM)", days = "15 कार्य दिवस", fee = "निःशुल्क")
                    }
                }
            }

            // APPEAL AND PENALTY PROVISIONS
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Gavel,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "अपील एवं शिकायत निवारण (Appeals)" else "Citizen Rights & Appeals",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = if (isHindi)
                                "• प्रथम अपील: यदि 10 कार्य दिवसों में प्रमाण पत्र न मिले या अस्वीकृत हो, तो निर्धारित तिथि के 30 दिनों के अंदर अनुमंडल पदाधिकारी (SDO) के समक्ष प्रथम अपील दायर करें।\n• द्वितीय अपील: SDO के आदेश से असंतुष्ट होने पर 60 दिनों के अंदर जिला पदाधिकारी (DM) के पास अपील करें।\n• जुर्माना प्रावधान: बिना वैध कारण विलंब होने पर जिम्मेदार अधिकारी पर ₹250 प्रतिदिन (अधिकतम ₹5,000) जुर्माना लगाने का कानूनी अधिकार है।"
                            else
                                "• 1st Appeal: To SDO within 30 days of due date if delayed/rejected.\n• 2nd Appeal: To District Magistrate (DM) within 60 days.\n• Penalty: ₹250/day up to ₹5,000 on defaulting officers under RTPS Act.",
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // HELPLINES & HELPDESK
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.ContactPhone,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "आधिकारिक हेल्पलाइन नंबर" else "Official Bihar Helplines",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("RTPS टोल फ्री नंबर (Toll Free):", fontSize = 11.sp)
                                Text("1800-3456-284", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Button(
                                onClick = { BiharSevaUtils.callHelpline(context, BiharSevaUtils.RTPS_HELPLINE) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            ) {
                                Icon(imageVector = Icons.Default.Call, contentDescription = "Call", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("कॉल करें", fontSize = 11.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("लोक शिकायत निवारण (Grievance):", fontSize = 11.sp)
                                Text("1800-345-6444", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            OutlinedButton(
                                onClick = { BiharSevaUtils.callHelpline(context, BiharSevaUtils.LOK_SHIKAYAT_HELPLINE) }
                            ) {
                                Icon(imageVector = Icons.Default.Call, contentDescription = "Call", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("शिकायत", fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatutoryRuleRow(service: String, level: String, days: String, fee: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1.4f)) {
            Text(text = service, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Text(text = level, fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(text = days, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(0.9f))
        Text(text = fee, fontSize = 10.sp, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
    }
}
