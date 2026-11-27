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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.aman.safety.data.AmanStorage
import com.aman.safety.model.TrustedContact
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
fun ContactsScreen(
    contacts: List<TrustedContact>,
    onSaveContacts: (List<TrustedContact>) -> Unit
) {
    val context = LocalContext.current
    var showEditorDialog by remember { mutableStateOf(false) }
    var editingContact by remember { mutableStateOf<TrustedContact?>(null) }
    var contactToDelete by remember { mutableStateOf<TrustedContact?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmanLightGray)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        PrivacyBanner(
            text = "تُحفظ جهات الاتصال الموثوقة محلياً على هاتفكِ فقط (الحد الأقصى 3 جهات) لتجهيز رسائل الطوارئ بسرعة."
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "جهات الاتصال الموثوقة",
                    style = MaterialTheme.typography.titleLarge,
                    color = AmanTextPrimary
                )
                Text(
                    text = "${contacts.size} من ${AmanStorage.MAX_TRUSTED_CONTACTS} جهات مضافة",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AmanTextSecondary
                )
            }

            Button(
                onClick = {
                    editingContact = null
                    showEditorDialog = true
                },
                enabled = contacts.size < AmanStorage.MAX_TRUSTED_CONTACTS,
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

        if (contacts.isEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = AmanWhite,
                border = BorderStroke(1.dp, AmanBorderGray)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = null,
                        tint = AmanTealPrimary,
                        modifier = Modifier.size(40.dp)
                    )
                    Text(
                        text = "لم تضيفي أي جهة اتصال موثوقة بعد",
                        style = MaterialTheme.typography.titleMedium,
                        color = AmanTextPrimary
                    )
                    Text(
                        text = "أضيفي حتى 3 أشخاص تثقين بهم (مثل أحد أفراد العائلة أو صديقة مقربة) لسرعة الوصول إليهم في الطوارئ.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmanTextSecondary
                    )
                }
            }
        } else {
            contacts.forEachIndexed { index, contact ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = AmanWhite,
                    border = BorderStroke(1.dp, AmanBorderGray)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AmanTealSoft,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = AmanTealDark,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = contact.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = AmanTextPrimary
                            )
                            Text(
                                text = contact.phone,
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmanTealDark
                            )
                        }

                        IconButton(onClick = { IntentHelpers.dialPhoneNumber(context, contact.phone) }) {
                            Icon(
                                imageVector = Icons.Rounded.Phone,
                                contentDescription = "اتصال",
                                tint = AmanTealPrimary
                            )
                        }
                        IconButton(
                            onClick = {
                                editingContact = contact
                                showEditorDialog = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "تعديل",
                                tint = AmanTextSecondary
                            )
                        }
                        IconButton(onClick = { contactToDelete = contact }) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = "حذف",
                                tint = AmanEmergencyRed
                            )
                        }
                    }
                }
            }
        }
    }

    if (showEditorDialog) {
        ContactEditorDialog(
            initialContact = editingContact,
            onDismiss = { showEditorDialog = false },
            onConfirm = { name, phone ->
                val updated = if (editingContact != null) {
                    contacts.map {
                        if (it.id == editingContact!!.id) it.copy(name = name, phone = phone) else it
                    }
                } else {
                    (contacts + TrustedContact(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        phone = phone
                    )).take(AmanStorage.MAX_TRUSTED_CONTACTS)
                }
                onSaveContacts(updated)
                showEditorDialog = false
            }
        )
    }

    if (contactToDelete != null) {
        AlertDialog(
            onDismissRequest = { contactToDelete = null },
            title = { Text("حذف جهة الاتصال") },
            text = { Text("هل تريدين حذف ${contactToDelete!!.name} من قائمة جهات الاتصال الموثوقة؟") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onSaveContacts(contacts.filterNot { it.id == contactToDelete!!.id })
                        contactToDelete = null
                    }
                ) {
                    Text("حذف", color = AmanEmergencyRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { contactToDelete = null }) {
                    Text("إلغاء")
                }
            }
        )
    }
}

@Composable
private fun ContactEditorDialog(
    initialContact: TrustedContact?,
    onDismiss: () -> Unit,
    onConfirm: (name: String, phone: String) -> Unit
) {
    var name by remember(initialContact) { mutableStateOf(initialContact?.name ?: "") }
    var phone by remember(initialContact) { mutableStateOf(initialContact?.phone ?: "") }
    var errorText by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (initialContact == null) "إضافة جهة اتصال موثوقة" else "تعديل جهة الاتصال"
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorText = null
                    },
                    label = { Text("الاسم (مثال: أمي / أختي)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        errorText = null
                    },
                    label = { Text("رقم الهاتف") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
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
                    val trimmedName = name.trim()
                    val trimmedPhone = phone.trim()
                    val digitCount = trimmedPhone.count { it.isDigit() }
                    when {
                        trimmedName.isEmpty() -> errorText = "يرجى إدخال الاسم."
                        digitCount < 5 -> errorText = "يرجى إدخال رقم هاتف صحيح."
                        else -> onConfirm(trimmedName, trimmedPhone)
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
