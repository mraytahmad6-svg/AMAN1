package com.aman.safety.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Contacts
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.ReportProblem
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aman.safety.ui.components.AmanLogo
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

@Composable
fun HomeScreen(
    contactsCount: Int,
    onSosClick: () -> Unit,
    onContactsClick: () -> Unit,
    onReportClick: () -> Unit,
    onHelpClick: () -> Unit,
    onAwarenessClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome Header Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = AmanWhite,
            border = BorderStroke(1.dp, AmanBorderGray)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AmanLogo(size = 56.dp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "أهلاً بكِ في أمان",
                        style = MaterialTheme.typography.headlineMedium,
                        color = AmanTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "مساحتكِ الآمنة لطلب المساعدة السريعة، حفظ جهات الاتصال الموثوقة، والوصول إلى معلومات السلامة.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmanTextSecondary
                    )
                }
            }
        }

        // Large Emergency SOS Button Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = AmanWhite,
            border = BorderStroke(1.dp, AmanEmergencyRed.copy(alpha = 0.25f)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    onClick = onSosClick,
                    shape = CircleShape,
                    color = AmanEmergencyRed,
                    shadowElevation = 6.dp,
                    modifier = Modifier.size(144.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        AmanEmergencyRed,
                                        Color(0xFFB91C1C)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Rounded.Warning,
                                contentDescription = "طوارئ SOS",
                                tint = Color.White,
                                modifier = Modifier.size(34.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "SOS",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "طلب نجدة",
                                color = Color.White.copy(alpha = 0.95f),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "اضغطي هنا لتحديد موقعكِ وتجهيز رسالة طوارئ",
                    style = MaterialTheme.typography.titleMedium,
                    color = AmanTextPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (contactsCount > 0) {
                        "لديكِ $contactsCount من 3 جهات اتصال موثوقة محفوظة للمشاركة"
                    } else {
                        "لم تضيفي جهات اتصال موثوقة بعد — يمكنكِ إضافتها الآن"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (contactsCount > 0) AmanTealDark else AmanEmergencyRed,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Navigation Grid
        Text(
            text = "الأقسام الرئيسية",
            style = MaterialTheme.typography.titleMedium,
            color = AmanTextPrimary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeFeatureCard(
                modifier = Modifier.weight(1f),
                title = "جهات الاتصال",
                subtitle = "$contactsCount / 3 محفوظة",
                icon = Icons.Rounded.Contacts,
                onClick = onContactsClick
            )
            HomeFeatureCard(
                modifier = Modifier.weight(1f),
                title = "بلاغ سري",
                subtitle = "توثيق آمن ومحلي",
                icon = Icons.Rounded.ReportProblem,
                onClick = onReportClick
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeFeatureCard(
                modifier = Modifier.weight(1f),
                title = "دليل المساعدة",
                subtitle = "أرقام الطوارئ والدعم",
                icon = Icons.Rounded.SupportAgent,
                onClick = onHelpClick
            )
            HomeFeatureCard(
                modifier = Modifier.weight(1f),
                title = "التوعية والأمان",
                subtitle = "مقالات وحماية رقمية",
                icon = Icons.Rounded.MenuBook,
                onClick = onAwarenessClick
            )
        }

        // Settings Quick Strip
        Card(
            onClick = onSettingsClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = AmanWhite),
            border = BorderStroke(1.dp, AmanBorderGray)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = AmanTealSoft,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "الإعدادات",
                            tint = AmanTealDark
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "الخصوصية والإعدادات",
                        style = MaterialTheme.typography.titleMedium,
                        color = AmanTextPrimary
                    )
                    Text(
                        text = "التحكم بإعدادات الموقع والخصوصية ومعلومات التطبيق",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmanTextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun HomeFeatureCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AmanWhite),
        border = BorderStroke(1.dp, AmanBorderGray)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = AmanTealSoft,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = AmanTealPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Column {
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
        }
    }
}
