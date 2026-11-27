package com.aman.safety.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Contacts
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aman.safety.navigation.AmanRoute
import com.aman.safety.ui.theme.AmanBorderGray
import com.aman.safety.ui.theme.AmanTealDark
import com.aman.safety.ui.theme.AmanTealPrimary
import com.aman.safety.ui.theme.AmanTealSoft
import com.aman.safety.ui.theme.AmanTextPrimary
import com.aman.safety.ui.theme.AmanTextSecondary
import com.aman.safety.ui.theme.AmanWhite

@Composable
fun AmanLogo(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    Surface(
        modifier = modifier.size(size),
        shape = RoundedCornerShape(14.dp),
        color = AmanTealPrimary,
        shadowElevation = 2.dp
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            val w = this.size.width
            val h = this.size.height

            val shieldPath = Path().apply {
                moveTo(w * 0.5f, h * 0.06f)
                lineTo(w * 0.90f, h * 0.22f)
                lineTo(w * 0.90f, h * 0.50f)
                cubicTo(w * 0.90f, h * 0.76f, w * 0.72f, h * 0.90f, w * 0.5f, h * 0.96f)
                cubicTo(w * 0.28f, h * 0.90f, w * 0.10f, h * 0.76f, w * 0.10f, h * 0.50f)
                lineTo(w * 0.10f, h * 0.22f)
                close()
            }
            drawPath(
                path = shieldPath,
                color = Color.White,
                style = Stroke(width = w * 0.09f, cap = StrokeCap.Round)
            )

            val heartPath = Path().apply {
                moveTo(w * 0.50f, h * 0.72f)
                cubicTo(w * 0.30f, h * 0.58f, w * 0.28f, h * 0.40f, w * 0.39f, h * 0.35f)
                cubicTo(w * 0.45f, h * 0.32f, w * 0.50f, h * 0.38f, w * 0.50f, h * 0.42f)
                cubicTo(w * 0.50f, h * 0.38f, w * 0.55f, h * 0.32f, w * 0.61f, h * 0.35f)
                cubicTo(w * 0.72f, h * 0.40f, w * 0.70f, h * 0.58f, w * 0.50f, h * 0.72f)
                close()
            }
            drawPath(
                path = heartPath,
                color = Color.White
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmanTopBar(
    title: String,
    showBackButton: Boolean,
    onBackClick: () -> Unit,
    showSettingsButton: Boolean = true,
    onSettingsClick: () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = AmanTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            if (showBackButton) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "رجوع",
                        tint = AmanTextPrimary
                    )
                }
            } else {
                Box(modifier = Modifier.padding(start = 12.dp)) {
                    AmanLogo(size = 34.dp)
                }
            }
        },
        actions = {
            if (showSettingsButton) {
                IconButton(onClick = onSettingsClick) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = "الإعدادات",
                        tint = AmanTealDark
                    )
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = AmanWhite
        )
    )
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun AmanBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        BottomNavItem(AmanRoute.Home.route, "الرئيسية", Icons.Rounded.Home),
        BottomNavItem(AmanRoute.Contacts.route, "الموثوقون", Icons.Rounded.Contacts),
        BottomNavItem(AmanRoute.Help.route, "المساعدة", Icons.Rounded.SupportAgent),
        BottomNavItem(AmanRoute.Awareness.route, "التوعية", Icons.Rounded.MenuBook)
    )

    NavigationBar(
        containerColor = AmanWhite,
        tonalElevation = 0.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AmanTealDark,
                    selectedTextColor = AmanTealDark,
                    indicatorColor = AmanTealSoft,
                    unselectedIconColor = AmanTextSecondary,
                    unselectedTextColor = AmanTextSecondary
                )
            )
        }
    }
}

@Composable
fun PrivacyBanner(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = AmanTealSoft.copy(alpha = 0.55f),
        border = androidx.compose.foundation.BorderStroke(1.dp, AmanTealPrimary.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(AmanTealPrimary, RoundedCornerShape(50))
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = AmanTealDark
            )
        }
    }
}

@Composable
fun SectionDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(AmanBorderGray)
    )
}
