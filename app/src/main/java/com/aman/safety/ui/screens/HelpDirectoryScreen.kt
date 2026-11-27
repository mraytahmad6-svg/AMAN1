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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.aman.safety.model.HelpEntry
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
import java.util.UUID

@Composable
fun HelpDirectoryScreen(
    entries: List<HelpEntry>,
    onSaveEntries: (List<HelpEntry>) -> Unit
) {
    val context = LocalContext.current
    var showAddOrEditDialog by remember { mutableStateOf(false) }
    var editingEntry by remember { mutableStateOf<HelpEntry?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        PrivacyBanner(
            text = "لا يضيف التطبيق أي أرقام أو جمعيات وهمية. يمكنكِ الاتصال برقم الطوارئ الدولي (112) أو حفظ الأرقام الرسمية المعتمدة في بلدكِ للاتصال الفوري."
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "أرقام الطوارئ والدعم",
                style = MaterialTheme.typography.titleLarge,
                color = AmanTextPrimary
            )
            Button(
                onClick = {
                    editingEntry = null
                    showAddOrEditDialog = true
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("إضافة جهة")
            }
        }

        entries.forEach { entry ->
            val hasPhone = entry.phone.isNotBlank()
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = AmanWhite,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (entry.isBuiltInUniversal) AmanEmergencyRed.copy(alpha = 0.25f) else AmanBorderGray
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = entry.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = AmanTealDark
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = entry.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = AmanTextPrimary
                            )
                        }

                        if (!entry.isBuiltInUniversal) {
                            Row {
                                IconButton(
                                    onClick = {
                                        editingEntry = entry
                                        showAddOrEditDialog = true
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Edit,
                                        contentDescription = "تعديل",
                                        tint = AmanTextSecondary
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        onSaveEntries(entries.filterNot { it.id == entry.id })
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Delete,
                                        contentDescription = "حذف",
                                        tint = AmanEmergencyRed
                                    )
                                }
                            }
                        }
                    }

                    if (entry.note.isNotBlank()) {
                        Text(
                            text = entry.note,
                            style = MaterialTheme.typography.bodyMedium,
                            color = AmanTextSecondary
                        )
                    }

                    if (hasPhone) {
                        Button(
                            onClick = { IntentHelpers.dialPhoneNumber(context, entry.phone) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (entry.isBuiltInUniversal) AmanEmergencyRed else AmanTealPrimary
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Phone,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "اتصال: ${entry.phone}",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        OutlinedButton(
                            onClick = {
                                editingEntry = entry
                                showAddOrEditDialog = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("أضيفي الرقم الرسمي لبلدكِ")
                        }
                    }
                }
            }
        }
    }

    if (showAddOrEditDialog) {
        HelpEntryDialog(
            initialEntry = editingEntry,
            onDismiss = { showAddOrEditDialog = false },
            onSave = { title, category, phone, note ->
                val updated = if (editingEntry != null) {
                    entries.map {
                        if (it.id == editingEntry!!.id) {
                            it.copy(
                                title = title,
                                category = category,
                                phone = phone,
                                note = note
                            )
                        } else {
                            it
                        }
                    }
                } else {
                    entries + HelpEntry(
                        id = UUID.randomUUID().toString(),
                        title = title,
                        category = category,
                        phone = phone,
                        note = note,
                        isBuiltInUniversal = false
                    )
                }
                onSaveEntries(updated)
                showAddOrEditDialog = false
            }
        )
    }
}

@Composable
private fun HelpEntryDialog(
    initialEntry: HelpEntry?,
    onDismiss: () -> Unit,
    onSave: (title: String, category: String, phone: String, note: String) -> Unit
) {
    var title by remember(initialEntry) { mutableStateOf(initialEntry?.title ?: "") }
    var category by remember(initialEntry) { mutableStateOf(initialEntry?.category ?: "دعم ومساندة") }
    var phone by remember(initialEntry) { mutableStateOf(initialEntry?.phone ?: "") }
    var note by remember(initialEntry) { mutableStateOf(initialEntry?.note ?: "") }
    var errorText by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (initialEntry == null) "إضافة جهة مساعدة" else "تعديل رقم المساعدة")
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        errorText = null
                    },
                    label = { Text("اسم الجهة أو خدمة الطوارئ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("التصنيف (مثال: طوارئ / دعم قانوني)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        errorText = null
                    },
                    label = { Text("رقم الهاتف الرسمي") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("ملاحظة قصيرة (اختياري)") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                if (errorText != null) {
                    Text(
                        text = errorText!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmanEmergencyRed
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val t = title.trim()
                    val c = category.trim().ifEmpty { "دعم ومساندة" }
                    val p = phone.trim()
                    when {
                        t.isEmpty() -> errorText = "يرجى إدخال اسم الجهة."
                        p.count { it.isDigit() } < 3 -> errorText = "يرجى إدخال رقم هاتف صحيح."
                        else -> onSave(t, c, p, note.trim())
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = AmanTealPrimary)
            ) {
                Text("حفظ")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("إلغاء")
            }
        }
    )
}
