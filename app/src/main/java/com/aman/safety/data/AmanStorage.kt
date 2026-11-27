package com.aman.safety.data

import android.content.Context
import android.content.SharedPreferences
import com.aman.safety.model.AbuseType
import com.aman.safety.model.ConfidentialReport
import com.aman.safety.model.HelpEntry
import com.aman.safety.model.PrivacySettings
import com.aman.safety.model.TrustedContact
import org.json.JSONArray
import org.json.JSONObject

class AmanStorage(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("aman_local_storage", Context.MODE_PRIVATE)

    companion object {
        const val MAX_TRUSTED_CONTACTS = 3
        private const val KEY_CONTACTS = "trusted_contacts"
        private const val KEY_REPORTS = "confidential_reports"
        private const val KEY_HELP_ENTRIES = "help_entries"
        private const val KEY_INCLUDE_LOCATION = "include_location_sos"
        private const val KEY_CONFIRM_SOS = "confirm_before_sos"
        private const val KEY_HIDE_REPORTS = "hide_report_details"
    }

    // --- Trusted Contacts (max 3) ---

    fun getContacts(): List<TrustedContact> {
        val raw = prefs.getString(KEY_CONTACTS, null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        TrustedContact(
                            id = obj.optString("id"),
                            name = obj.optString("name"),
                            phone = obj.optString("phone")
                        )
                    )
                }
            }.take(MAX_TRUSTED_CONTACTS)
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveContacts(contacts: List<TrustedContact>) {
        val capped = contacts.take(MAX_TRUSTED_CONTACTS)
        val array = JSONArray()
        capped.forEach { contact ->
            val obj = JSONObject().apply {
                put("id", contact.id)
                put("name", contact.name)
                put("phone", contact.phone)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_CONTACTS, array.toString()).apply()
    }

    // --- Confidential Reports (saved strictly on-device) ---

    fun getReports(): List<ConfidentialReport> {
        val raw = prefs.getString(KEY_REPORTS, null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val typeName = obj.optString("abuseType", AbuseType.PHYSICAL.name)
                    val abuseType = AbuseType.entries.firstOrNull { it.name == typeName }
                        ?: AbuseType.PHYSICAL
                    add(
                        ConfidentialReport(
                            id = obj.optString("id"),
                            abuseType = abuseType,
                            description = obj.optString("description"),
                            createdAtLabel = obj.optString("createdAtLabel")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveReports(reports: List<ConfidentialReport>) {
        val array = JSONArray()
        reports.forEach { report ->
            val obj = JSONObject().apply {
                put("id", report.id)
                put("abuseType", report.abuseType.name)
                put("description", report.description)
                put("createdAtLabel", report.createdAtLabel)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_REPORTS, array.toString()).apply()
    }

    // --- Help Directory (no invented organizations or fake numbers) ---

    fun getHelpEntries(): List<HelpEntry> {
        val raw = prefs.getString(KEY_HELP_ENTRIES, null)
        if (raw == null) {
            return defaultHelpEntries()
        }
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        HelpEntry(
                            id = obj.optString("id"),
                            title = obj.optString("title"),
                            category = obj.optString("category"),
                            phone = obj.optString("phone"),
                            note = obj.optString("note"),
                            isBuiltInUniversal = obj.optBoolean("isBuiltInUniversal", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            defaultHelpEntries()
        }
    }

    fun saveHelpEntries(entries: List<HelpEntry>) {
        val array = JSONArray()
        entries.forEach { entry ->
            val obj = JSONObject().apply {
                put("id", entry.id)
                put("title", entry.title)
                put("category", entry.category)
                put("phone", entry.phone)
                put("note", entry.note)
                put("isBuiltInUniversal", entry.isBuiltInUniversal)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_HELP_ENTRIES, array.toString()).apply()
    }

    private fun defaultHelpEntries(): List<HelpEntry> = listOf(
        HelpEntry(
            id = "universal_112",
            title = "رقم الطوارئ الدولي الموحّد",
            category = "طوارئ عامة",
            phone = "112",
            note = "يعمل عبر شبكات الجوال في معظم دول العالم لتحويلك إلى خدمات الطوارئ المحلية.",
            isBuiltInUniversal = true
        ),
        HelpEntry(
            id = "slot_police",
            title = "الشرطة المحلية (أضيفي رقم بلدك)",
            category = "أمن وطوارئ",
            phone = "",
            note = "أضيفي الرقم الرسمي للشرطة في بلدك لتتمكني من الاتصال بنقرة واحدة.",
            isBuiltInUniversal = false
        ),
        HelpEntry(
            id = "slot_women_support",
            title = "مركز أو خط مساندة الأسرة والمرأة (أضيفي رقم بلدك)",
            category = "دعم ومساندة",
            phone = "",
            note = "أضيفي الرقم الرسمي المعتمد لجهة الدعم الأسري أو النسائي في منطقتك.",
            isBuiltInUniversal = false
        )
    )

    // --- Privacy Settings ---

    fun getSettings(): PrivacySettings {
        return PrivacySettings(
            includeLocationInSos = prefs.getBoolean(KEY_INCLUDE_LOCATION, true),
            confirmBeforeSosLocation = prefs.getBoolean(KEY_CONFIRM_SOS, false),
            hideSavedReportDetails = prefs.getBoolean(KEY_HIDE_REPORTS, true)
        )
    }

    fun saveSettings(settings: PrivacySettings) {
        prefs.edit()
            .putBoolean(KEY_INCLUDE_LOCATION, settings.includeLocationInSos)
            .putBoolean(KEY_CONFIRM_SOS, settings.confirmBeforeSosLocation)
            .putBoolean(KEY_HIDE_REPORTS, settings.hideSavedReportDetails)
            .apply()
    }

    fun clearAllLocalData() {
        prefs.edit().clear().apply()
    }
}
