package com.aman.safety.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aman.safety.model.AbuseType
import com.aman.safety.model.ConfidentialReport
import com.aman.safety.model.PrivacySettings
import com.aman.safety.ui.components.PrivacyBanner
import com.aman.safety.ui.theme.AmanBorderGray
import com.aman.safety.ui.theme.AmanEmergencyRed
import com.aman.safety.ui.theme.AmanLightGray
import com.aman.safety.ui.theme.AmanTealDark
import com.aman.safety.ui.theme.AmanTealPrimary
import com.aman.safety.ui.theme.AmanTealSoft
import com.aman.safety.ui.theme.AmanTextPrimary
import com.aman.safety.ui.theme.AmanTextSecondary
import com.aman.safety.ui.theme.AmanWhite
import com.aman.safety.util.IntentHelpers
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

@Composable
fun ReportScreen(
    reports: List<ConfidentialReport>,
    settings: PrivacySettings,
    onSaveReports: (List<ConfidentialReport>) -> Unit
) {
    val context = LocalContext.current
    var selectedType by remember { mutableStateOf(AbuseType.PHYSICAL) }
    var description by remember { mutableStateOf("") }
    var savedBannerVisible by remember { mutableStateOf(false) }
    var revealDetails by remember(settings.hideSavedReportDetails) {
        mutableStateOf(!settings.hideSavedReportDetails)
    }

    fun buildReportSummary(): String {
        val descText = description.trim().ifEmpty { "لم تتم إضافة وصف إضافي" }
        return "ملخص توثيق سري (أمان):\nنوع البلاغ: ${selectedType.titleAr}\nالوصف: $descText"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        PrivacyBanner(
            text = "خصوصيتكِ أولوية: جميع الملاحظات والبلاغات هنا تُحفظ محلياً على جهازكِ فقط ولا تُرسل إلى أي جهة أو خادم تلقائياً."
        )

        // Reporting Form
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = AmanWhite,
            border = BorderStroke(1.dp, AmanBorderGray)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = AmanTealPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "نموذج بلاغ وتوثيق سري",
                        style = MaterialTheme.typography.titleLarge,
                        color = AmanTextPrimary
                    )
                }

                Text(
                    text = "اختاري نوع الإساءة أو التهديد:",
                    style = MaterialTheme.typography.titleMedium,
                    color = AmanTextPrimary
                )

                AbuseType.entries.forEach { type ->
                    val isSelected = selectedType == type
                    Surface(
                        onClick = {
                            selectedType = type
                            savedBannerVisible = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) AmanTealSoft.copy(alpha = 0.55f) else AmanLightGray,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) AmanTealPrimary else AmanBorderGray
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = {
                                    selectedType = type
                                    savedBannerVisible = false
                                },
                                colors = RadioButtonDefaults.colors(selectedColor = AmanTealPrimary)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = type.titleAr,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = AmanTextPrimary
                                )
                                Text(
                                    text = type.subtitleAr,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = AmanTextSecondary
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = {
                        description = it
                        savedBannerVisible = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    shape = RoundedCornerShape(14.dp),
                    label = { Text("وصف اختياري (التفاصيل، التاريخ، أو الملاحظات)") },
                    placeholder = { Text("يمكنكِ ترك هذا الحقل فارغاً إذا رغبتِ") }
                )

                if (savedBannerVisible) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmanTealSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = AmanTealDark
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "تم حفظ التوثيق في السجل المحلي على جهازكِ.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmanTealDark,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
                        val newReport = ConfidentialReport(
                            id = UUID.randomUUID().toString(),
                            abuseType = selectedType,
                            description = description.trim(),
                            createdAtLabel = formatter.format(Date())
                        )
                        onSaveReports(listOf(newReport) + reports)
                        description = ""
                        savedBannerVisible = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary)
                ) {
                    Text("حفظ البلاغ محلياً على جهازي")
                }

                OutlinedButton(
                    onClick = {
                        IntentHelpers.shareTextViaChooser(context, buildReportSummary())
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("مشاركة الملخص مع جهة أو شخص تثقين به")
                }
            }
        }

        // Saved Local Reports Vault
        if (reports.isNotEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = AmanWhite,
                border = BorderStroke(1.dp, AmanBorderGray)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "السجل المحلي المحفوظ (${reports.size})",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmanTextPrimary
                        )
                        Row {
                            IconButton(onClick = { revealDetails = !revealDetails }) {
                                Icon(
                                    imageVector = if (revealDetails) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (revealDetails) "إخفاء التفاصيل" else "إظهار التفاصيل",
                                    tint = AmanTealDark
                                )
                            }
                            IconButton(onClick = { onSaveReports(emptyList()) }) {
                                Icon(
                                    imageVector = Icons.Rounded.Delete,
                                    contentDescription = "مسح السجل بالكامل",
                                    tint = AmanEmergencyRed
                                )
                            }
                        }
                    }

                    reports.forEach { report ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = AmanLightGray,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${report.abuseType.titleAr} • ${report.createdAtLabel}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = AmanTealDark
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = when {
                                            !revealDetails -> "التفاصيل مخفية للخصوصية — اضغطي أيقونة العين لعرضها"
                                            report.description.isEmpty() -> "بدون وصف إضافي"
                                            else -> report.description
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = AmanTextSecondary
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        onSaveReports(reports.filterNot { it.id == report.id })
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Delete,
                                        contentDescription = "حذف السجل",
                                        tint = AmanEmergencyRed
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
