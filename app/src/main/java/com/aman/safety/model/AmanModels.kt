package com.aman.safety.model

data class TrustedContact(
    val id: String,
    val name: String,
    val phone: String
)

enum class AbuseType(
    val titleAr: String,
    val subtitleAr: String
) {
    PHYSICAL(
        titleAr = "عنف جسدي",
        subtitleAr = "تهديد جسدي أو اعتداء أو إكراه"
    ),
    PSYCHOLOGICAL(
        titleAr = "عنف نفسي",
        subtitleAr = "تهديد معنوي أو إهانة أو عزل أو ضغط نفسي"
    ),
    DIGITAL(
        titleAr = "عنف رقمي",
        subtitleAr = "ابتزاز إلكتروني أو تتبع أو اختراق أو تشهير"
    )
}

data class ConfidentialReport(
    val id: String,
    val abuseType: AbuseType,
    val description: String,
    val createdAtLabel: String
)

data class HelpEntry(
    val id: String,
    val title: String,
    val category: String,
    val phone: String,
    val note: String,
    val isBuiltInUniversal: Boolean = false
)

data class AwarenessArticle(
    val id: String,
    val category: String,
    val title: String,
    val summary: String,
    val readTime: String,
    val keyPoints: List<String>,
    val paragraphs: List<String>
)

data class PrivacySettings(
    val includeLocationInSos: Boolean = true,
    val confirmBeforeSosLocation: Boolean = false,
    val hideSavedReportDetails: Boolean = true
)

data class LocationPoint(
    val latitude: Double,
    val longitude: Double,
    val accuracyMeters: Float,
    val mapsUrl: String
)
