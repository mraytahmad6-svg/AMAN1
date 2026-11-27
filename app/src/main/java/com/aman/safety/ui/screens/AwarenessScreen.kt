package com.aman.safety.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aman.safety.data.AwarenessData
import com.aman.safety.model.AwarenessArticle
import com.aman.safety.ui.components.SectionDivider
import com.aman.safety.ui.theme.AmanBorderGray
import com.aman.safety.ui.theme.AmanLightGray
import com.aman.safety.ui.theme.AmanTealDark
import com.aman.safety.ui.theme.AmanTealPrimary
import com.aman.safety.ui.theme.AmanTealSoft
import com.aman.safety.ui.theme.AmanTextPrimary
import com.aman.safety.ui.theme.AmanTextSecondary
import com.aman.safety.ui.theme.AmanWhite

@Composable
fun AwarenessScreen() {
    val categories = listOf("الكل", "الأمان الرقمي", "الحقوق والتوثيق", "التنمر الإلكتروني", "التحرش والابتزاز")
    var selectedCategory by remember { mutableStateOf("الكل") }
    var expandedArticleId by remember { mutableStateOf<String?>(AwarenessData.articles.firstOrNull()?.id) }

    val filteredArticles = remember(selectedCategory) {
        if (selectedCategory == "الكل") {
            AwarenessData.articles
        } else {
            AwarenessData.articles.filter { it.category == selectedCategory }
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
        Text(
            text = "مكتبة التوعية والسلامة",
            style = MaterialTheme.typography.titleLarge,
            color = AmanTextPrimary
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                val selected = selectedCategory == category
                FilterChip(
                    selected = selected,
                    onClick = { selectedCategory = category },
                    label = { Text(category) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AmanTealPrimary,
                        selectedLabelColor = AmanWhite
                    )
                )
            }
        }

        filteredArticles.forEach { article ->
            ArticleCard(
                article = article,
                isExpanded = expandedArticleId == article.id,
                onToggleExpand = {
                    expandedArticleId = if (expandedArticleId == article.id) null else article.id
                }
            )
        }
    }
}

@Composable
private fun ArticleCard(
    article: AwarenessArticle,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit
) {
    Surface(
        onClick = onToggleExpand,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = AmanWhite,
        border = BorderStroke(
            width = 1.dp,
            color = if (isExpanded) AmanTealPrimary.copy(alpha = 0.45f) else AmanBorderGray
        )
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
                    text = "${article.category}  •  ${article.readTime}",
                    style = MaterialTheme.typography.labelSmall,
                    color = AmanTealDark
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (isExpanded) "إغلاق المقال" else "قراءة المقال",
                    tint = AmanTealPrimary
                )
            }

            Text(
                text = article.title,
                style = MaterialTheme.typography.titleLarge,
                color = AmanTextPrimary
            )

            Text(
                text = article.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = AmanTextSecondary
            )

            if (isExpanded) {
                SectionDivider()

                article.paragraphs.forEach { paragraph ->
                    Text(
                        text = paragraph,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AmanTextPrimary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = AmanTealSoft.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "خطوات عملية للحماية:",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmanTealDark,
                            fontWeight = FontWeight.Bold
                        )
                        article.keyPoints.forEach { point ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.Start
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = AmanTealPrimary,
                                    modifier = Modifier
                                        .padding(top = 3.dp)
                                        .size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = AmanTextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
