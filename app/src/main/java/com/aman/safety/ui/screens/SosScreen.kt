package com.aman.safety.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aman.safety.model.LocationPoint
import com.aman.safety.model.PrivacySettings
import com.aman.safety.model.TrustedContact
import com.aman.safety.ui.theme.AmanAmber
import com.aman.safety.ui.theme.AmanAmberSoft
import com.aman.safety.ui.theme.AmanBorderGray
import com.aman.safety.ui.theme.AmanEmergencyRed
import com.aman.safety.ui.theme.AmanEmergencyRedSoft
import com.aman.safety.ui.theme.AmanLightGray
import com.aman.safety.ui.theme.AmanTealDark
import com.aman.safety.ui.theme.AmanTealPrimary
import com.aman.safety.ui.theme.AmanTealSoft
import com.aman.safety.ui.theme.AmanTextPrimary
import com.aman.safety.ui.theme.AmanTextSecondary
import com.aman.safety.ui.theme.AmanWhite
import com.aman.safety.util.IntentHelpers
import com.aman.safety.util.LocationHelper
import java.util.Locale

@Composable
fun SosScreen(
    contacts: List<TrustedContact>,
    settings: PrivacySettings,
    onManageContactsClick: () -> Unit
) {
    val context = LocalContext.current

    var hasPermission by remember {
        mutableStateOf(LocationHelper.hasLocationPermission(context))
    }
    var isLoadingLocation by remember { mutableStateOf(false) }
    var locationPoint by remember { mutableStateOf<LocationPoint?>(null) }
    var locationError by remember { mutableStateOf<String?>(null) }
    var awaitingUserConfirmation by remember {
        mutableStateOf(settings.confirmBeforeSosLocation && settings.includeLocationInSos)
    }

    var emergencyMessage by remember {
        mutableStateOf(
            IntentHelpers.buildEmergencyMessage(
                mapsUrl = null,
                contacts = contacts,
                includeLocation = settings.includeLocationInSos
            )
        )
    }

    fun requestLocationNow() {
        isLoadingLocation = true
        locationError = null
        LocationHelper.fetchCurrentLocation(
            context = context,
            onSuccess = { point ->
                isLoadingLocation = false
                locationPoint = point
                emergencyMessage = IntentHelpers.buildEmergencyMessage(
                    mapsUrl = point.mapsUrl,
                    contacts = contacts,
                    includeLocation = settings.includeLocationInSos
                )
            },
            onError = { message ->
                isLoadingLocation = false
                locationError = message
            }
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val granted = result[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            result[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        hasPermission = granted
        if (granted) {
            requestLocationNow()
        } else {
            locationError = "تم رفض إذن الموقع. لا يزال بإمكانكِ مشاركة رسالة الطوارئ أو نسخها يدوياً."
        }
    }

    LaunchedEffect(contacts, settings.includeLocationInSos) {
        emergencyMessage = IntentHelpers.buildEmergencyMessage(
            mapsUrl = locationPoint?.mapsUrl,
            contacts = contacts,
            includeLocation = settings.includeLocationInSos
        )
    }

    LaunchedEffect(Unit) {
        if (settings.includeLocationInSos && !settings.confirmBeforeSosLocation) {
            if (hasPermission) {
                requestLocationNow()
            } else {
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Honest explanation banner
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = AmanAmberSoft,
            border = BorderStroke(1.dp, AmanAmber.copy(alpha = 0.25f))
        ) {
            Text(
                text = "تنبيه مهم: يقوم التطبيق بتحديد موقعكِ وتجهيز رسالة الطوارئ، ثم يفتح تطبيق الرسائل أو المشاركة لتؤكدي الإرسال بنفسكِ. لا يتم إرسال أي رسائل تلقائياً في الخلفية.",
                style = MaterialTheme.typography.bodyMedium,
                color = AmanAmber,
                modifier = Modifier.padding(14.dp)
            )
        }

        // GPS Location Card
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
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = "الموقع الحالي",
                            tint = AmanTealPrimary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "الموقع الجغرافي (GPS)",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmanTextPrimary
                        )
                    }

                    if (settings.includeLocationInSos && !awaitingUserConfirmation) {
                        TextButton(
                            onClick = {
                                if (hasPermission) {
                                    requestLocationNow()
                                } else {
                                    permissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        )
                                    )
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "تحديث الموقع",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("تحديث")
                        }
                    }
                }

                when {
                    !settings.includeLocationInSos -> {
                        Text(
                            text = "تضمين الموقع معطّل من إعدادات الخصوصية. يمكنكِ تفعيله من الإعدادات إذا رغبتِ.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = AmanTextSecondary
                        )
                    }
                    awaitingUserConfirmation -> {
                        Text(
                            text = "التحقق قبل تحديد الموقع مفعّل في الإعدادات. اضغطي أدناه لجلب إحداثياتكِ الحالية.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = AmanTextSecondary
                        )
                        Button(
                            onClick = {
                                awaitingUserConfirmation = false
                                if (hasPermission) {
                                    requestLocationNow()
                                } else {
                                    permissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        )
                                    )
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("تحديد موقعي الآن")
                        }
                    }
                    isLoadingLocation -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = AmanTealPrimary,
                                strokeWidth = 2.5.dp
                            )
                            Text(
                                text = "جاري الحصول على إحداثيات GPS الحالية...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmanTextSecondary
                            )
                        }
                    }
                    locationPoint != null -> {
                        val point = locationPoint!!
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AmanTealSoft.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = String.format(
                                        Locale.US,
                                        "الإحداثيات: %.5f, %.5f (دقة ~%d م)",
                                        point.latitude,
                                        point.longitude,
                                        point.accuracyMeters.toInt()
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = AmanTealDark,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = point.mapsUrl,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = AmanTealPrimary
                                )
                            }
                        }
                        OutlinedButton(
                            onClick = { IntentHelpers.openUrl(context, point.mapsUrl) },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("معاينة الموقع في خرائط Google")
                        }
                    }
                    locationError != null -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AmanEmergencyRedSoft,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = locationError!!,
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmanEmergencyRed,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        if (!hasPermission) {
                            Button(
                                onClick = {
                                    permissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        )
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("السماح بالوصول إلى الموقع")
                            }
                        }
                    }
                }
            }
        }

        // Trusted Contacts Summary
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = AmanWhite,
            border = BorderStroke(1.dp, AmanBorderGray)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "جهات الاتصال المستهدفة (${contacts.size}/3)",
                        style = MaterialTheme.typography.titleMedium,
                        color = AmanTextPrimary
                    )
                    TextButton(onClick = onManageContactsClick) {
                        Text(if (contacts.isEmpty()) "إضافة" else "تعديل")
                    }
                }

                if (contacts.isEmpty()) {
                    Text(
                        text = "لا توجد جهات اتصال موثوقة محفوظة حالياً. يمكنكِ المشاركة مع أي تطبيق مراسلة أو إضافة حتى 3 جهات اتصال أولاً.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmanTextSecondary
                    )
                } else {
                    contacts.forEach { contact ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AmanLightGray, RoundedCornerShape(10.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = contact.name,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = contact.phone,
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmanTealDark
                            )
                        }
                    }
                }
            }
        }

        // Prepared Emergency Message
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
                Text(
                    text = "رسالة الطوارئ الجاهزة",
                    style = MaterialTheme.typography.titleMedium,
                    color = AmanTextPrimary
                )

                OutlinedTextField(
                    value = emergencyMessage,
                    onValueChange = { emergencyMessage = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 5,
                    shape = RoundedCornerShape(14.dp),
                    label = { Text("يمكنكِ تعديل النص قبل الإرسال") }
                )

                Button(
                    onClick = {
                        IntentHelpers.shareTextViaChooser(context, emergencyMessage)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AmanEmergencyRed)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "مشاركة عبر واتساب أو أي تطبيق",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            IntentHelpers.openSmsComposer(
                                context = context,
                                phoneNumbers = contacts.map { it.phone },
                                message = emergencyMessage
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Sms,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("فتح في SMS")
                    }

                    OutlinedButton(
                        onClick = {
                            IntentHelpers.copyToClipboard(context, "رسالة طوارئ أمان", emergencyMessage)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("نسخ الرسالة")
                    }
                }
            }
        }
    }
}
