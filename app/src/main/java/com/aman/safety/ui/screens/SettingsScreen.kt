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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aman.safety.model.PrivacySettings
import com.aman.safety.ui.components.AmanLogo
import com.aman.safety.ui.components.SectionDivider
import com.aman.safety.ui.theme.AmanBorderGray
import com.aman.safety.ui.theme.AmanEmergencyRed
import com.aman.safety.ui.theme.AmanLightGray
import com.aman.safety.ui.theme.AmanTealPrimary
import com.aman.safety.ui.theme.AmanTealSoft
import com.aman.safety.ui.theme.AmanTextPrimary
import com.aman.safety.ui.theme.AmanTextSecondary
import com.aman.safety.ui.theme.AmanWhite

@Composable
fun SettingsScreen(
    settings: PrivacySettings,
    onUpdateSettings: (PrivacySettings) -> Unit,
    onClearAllData: () -> Unit
) {
    var showClearDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Privacy Settings Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = AmanWhite,
            border = BorderStroke(1.dp, AmanBorderGray)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = AmanTealPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "إعدادات الخصوصية",
                        style = MaterialTheme.typography.titleLarge,
                        color = AmanTextPrimary
                    )
                }

                SettingToggleRow(
                    title = "تضمين رابط الموقع في رسالة الطوارئ",
                    subtitle = "إضافة رابط خرائط Google تلقائياً عند تجهيز رسالة SOS.",
                    checked = settings.includeLocationInSos,
                    onCheckedChange = {
                        onUpdateSettings(settings.copy(includeLocationInSos = it))
                    }
                )

                SectionDivider()

                SettingToggleRow(
                    title = "طلب تأكيد قبل قراءة الموقع",
                    subtitle = "الانتظار حتى تضغطي على زر تحديد الموقع داخل شاشة الطوارئ.",
                    checked = settings.confirmBeforeSosLocation,
                    onCheckedChange = {
                        onUpdateSettings(settings.copy(confirmBeforeSosLocation = it))
                    }
                )

                SectionDivider()

                SettingToggleRow(
                    title = "إخفاء تفاصيل البلاغات المحفوظة",
                    subtitle = "إخفاء نص البلاغات في السجل المحلي حتى تضغطي على زر العرض.",
                    checked = settings.hideSavedReportDetails,
                    onCheckedChange = {
                        onUpdateSettings(settings.copy(hideSavedReportDetails = it))
                    }
                )

                SectionDivider()

                OutlinedButton(
                    onClick = { showClearDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, AmanEmergencyRed.copy(alpha = 0.4f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AmanEmergencyRed)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteForever,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("مسح جميع البيانات المحلية")
                }
            }
        }

        // App Information Card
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
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = AmanTealPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "معلومات التطبيق",
                        style = MaterialTheme.typography.titleLarge,
                        color = AmanTextPrimary
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    AmanLogo(size = 48.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "أمان (AMAN)",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmanTextPrimary
                        )
                        Text(
                            text = "الإصدار 1.0.0",
                            style = MaterialTheme.typography.bodyMedium,
                            color = AmanTextSecondary
                        )
                    }
                }

                Text(
                    text = "تطبيق أمان صُمم لمساعدة الفتيات والنساء على طلب النجدة بسرعة، حفظ جهات اتصال موثوقة محلياً، توثيق البلاغات بخصوصية، والوصول إلى مواد التوعية وأرقام الطوارئ.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AmanTextSecondary
                )

                Text(
                    text = "سياسة التخزين المحلي: جميع جهات الاتصال والبلاغات والإعدادات تُخزن على جهازكِ فقط ولا يتم إرسالها إلى أي خادم خارجي. عند استخدام زر الطوارئ SOS، يقوم التطبيق بتجهيز الرسالة وفتح تطبيق المراسلة لتأكيد الإرسال بنفسكِ.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AmanTextSecondary
                )
            }
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("مسح جميع البيانات المحلية") },
            text = {
                Text("سيتم حذف جميع جهات الاتصال الموثوقة، البلاغات المحفوظة، والأرقام المضافة وإعادة الإعدادات للوضع الافتراضي.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearAllData()
                        showClearDialog = false
                    }
                ) {
                    Text("نعم، مسح الكل", color = AmanEmergencyRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("إلغاء")
                }
            }
        )
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = AmanTextPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = AmanTextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = AmanWhite,
                checkedTrackColor = AmanTealPrimary,
                uncheckedTrackColor = AmanTealSoft
            )
        )
    }
}
