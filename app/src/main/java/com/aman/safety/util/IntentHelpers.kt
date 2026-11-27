package com.aman.safety.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.aman.safety.model.TrustedContact

object IntentHelpers {

    fun buildEmergencyMessage(
        mapsUrl: String?,
        contacts: List<TrustedContact>,
        includeLocation: Boolean
    ): String {
        val builder = StringBuilder()
        builder.append("تنبيه طارئ من تطبيق أمان (AMAN):\n")
        builder.append("أحتاج إلى المساعدة الآن.")
        if (includeLocation && !mapsUrl.isNullOrBlank()) {
            builder.append("\nموقعي الحالي على الخريطة:\n")
            builder.append(mapsUrl)
        } else if (includeLocation) {
            builder.append("\n(لم يتم تحديد رابط الموقع بعد — يرجى التواصل معي فوراً)")
        }
        if (contacts.isNotEmpty()) {
            builder.append("\n\nجهات الاتصال الموثوقة المحددة:")
            contacts.forEach { contact ->
                builder.append("\n- ${contact.name}: ${contact.phone}")
            }
        }
        return builder.toString()
    }

    fun shareTextViaChooser(context: Context, text: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val chooser = Intent.createChooser(sendIntent, "مشاركة رسالة الطوارئ")
        try {
            context.startActivity(chooser)
        } catch (_: Exception) {
            Toast.makeText(context, "لا يوجد تطبيق متاح للمشاركة", Toast.LENGTH_SHORT).show()
        }
    }

    fun openSmsComposer(context: Context, phoneNumbers: List<String>, message: String) {
        val sanitized = phoneNumbers
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString(",")

        val smsUri = if (sanitized.isNotEmpty()) {
            Uri.parse("smsto:$sanitized")
        } else {
            Uri.parse("smsto:")
        }

        val intent = Intent(Intent.ACTION_SENDTO, smsUri).apply {
            putExtra("sms_body", message)
        }

        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "تعذّر فتح تطبيق الرسائل النصية", Toast.LENGTH_SHORT).show()
        }
    }

    fun dialPhoneNumber(context: Context, phone: String) {
        val clean = phone.trim()
        if (clean.isEmpty()) return
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$clean"))
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "تعذّر فتح تطبيق الهاتف", Toast.LENGTH_SHORT).show()
        }
    }

    fun openUrl(context: Context, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "تعذّر فتح الرابط", Toast.LENGTH_SHORT).show()
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, "تم نسخ النص", Toast.LENGTH_SHORT).show()
    }
}
