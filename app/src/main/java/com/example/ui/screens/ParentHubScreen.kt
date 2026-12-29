package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.OasisUserPrefs
import com.example.data.local.TrustedContactEntity
import com.example.data.model.AgeMode
import com.example.data.model.CalmingTrack
import com.example.data.model.PARENT_CONVERSATION_PROMPTS
import com.example.ui.components.OasisTopBar
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SafetyAccent
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun ParentHubScreen(
    prefs: OasisUserPrefs,
    trustedContacts: List<TrustedContactEntity>,
    sessionMinutesElapsed: Int,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onSetAgeMode: (AgeMode) -> Unit,
    onSetScreenTimeLimit: (Int) -> Unit,
    onSetFavoriteAudioTrack: (CalmingTrack) -> Unit,
    onSetParentPin: (String) -> Unit,
    onAddTrustedContact: (name: String, relationship: String, phone: String, colorHex: Long) -> Unit,
    onDeleteTrustedContact: (Int) -> Unit,
    onBack: () -> Unit
) {
    var isUnlocked by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    var newContactName by remember { mutableStateOf("") }
    var newContactRelation by remember { mutableStateOf("") }
    var newContactPhone by remember { mutableStateOf("") }
    var newPinField by remember { mutableStateOf("") }
    var pinSavedMessage by remember { mutableStateOf<String?>(null) }

    val hubSpeech = if (!isUnlocked) {
        "Parent and Caregiver Hub. Enter your 4-digit PIN to open safety settings, trusted contacts, and conversation prompts."
    } else {
        "Parent Hub unlocked. Here you can configure your Circle of Trust contacts, screen time check-ins, age mode, and conversation starters."
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SageSoft, SagePrimary)))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OasisTopBar(
                title = "Parent & Caregiver Hub",
                onBack = onBack,
                textToRead = hubSpeech,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = SageDeep
            )

            if (!isUnlocked) {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = WarmCream,
                    tonalElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "PIN protection",
                            tint = SageDeep,
                            modifier = Modifier.size(42.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Grown-Up Verification",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (prefs.parentPin == "1234") {
                                "Enter your caregiver PIN (default PIN is 1234 — you can change it inside)."
                            } else {
                                "Enter your 4-digit caregiver PIN to access settings and trusted contacts."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftStone
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = {
                                if (it.length <= 6) {
                                    pinInput = it
                                    pinError = false
                                }
                            },
                            label = { Text("4-Digit PIN") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            isError = pinError,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("parent_pin_input")
                        )
                        if (pinError) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "That PIN didn't match. Please try again.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SafetyAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                if (pinInput == prefs.parentPin) {
                                    isUnlocked = true
                                    pinError = false
                                } else {
                                    pinError = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("unlock_parent_hub_button")
                        ) {
                            Text("Unlock Parent Hub")
                        }
                    }
                }
            } else {
                // 1. Circle of Trust Trusted Contacts Setup
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = WarmCream,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Circle of Trust (Safety Island)",
                            style = MaterialTheme.typography.titleLarge,
                            color = MossInk
                        )
                        Text(
                            text = "Add safe adults or trusted helpers your child can call directly from Safety Island.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftStone
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        trustedContacts.forEach { contact ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFF3EFE6),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = contact.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MossInk
                                        )
                                        Text(
                                            text = "${contact.relationship} · ${contact.phoneNumber}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = SoftStone
                                        )
                                    }
                                    IconButton(
                                        onClick = { onDeleteTrustedContact(contact.id) },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Delete,
                                            contentDescription = "Remove ${contact.name}",
                                            tint = SafetyAccent
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = newContactName,
                            onValueChange = { newContactName = it },
                            label = { Text("Name (e.g., Mom, Aunt Sara, School Counselor)") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("trusted_name_input")
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = newContactRelation,
                                onValueChange = { newContactRelation = it },
                                label = { Text("Role") },
                                singleLine = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("trusted_role_input")
                            )
                            OutlinedTextField(
                                value = newContactPhone,
                                onValueChange = { newContactPhone = it },
                                label = { Text("Phone Number") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("trusted_phone_input")
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                if (newContactName.isNotBlank() && newContactPhone.isNotBlank()) {
                                    onAddTrustedContact(
                                        newContactName,
                                        newContactRelation.ifBlank { "Safe Adult" },
                                        newContactPhone,
                                        0xFFC86D55
                                    )
                                    newContactName = ""
                                    newContactRelation = ""
                                    newContactPhone = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("add_trusted_contact_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Add to Circle of Trust")
                        }
                    }
                }

                // 2. Age Track, Screen-Time & Audio Customization
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = WarmCream,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Age Mode & Calm Controls",
                            style = MaterialTheme.typography.titleLarge,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        AgeMode.entries.forEach { mode ->
                            val selected = prefs.ageMode == mode
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (selected) SagePrimary.copy(alpha = 0.25f) else Color(0xFFF3EFE6),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onSetAgeMode(mode) }
                                    .testTag("parent_age_mode_${mode.name.lowercase()}")
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = mode.label,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MossInk
                                    )
                                    Text(
                                        text = mode.subtitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SoftStone
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Gentle Screen-Time Reminder (Current session: $sessionMinutesElapsed min)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(15, 20, 30, 0).forEach { mins ->
                                val active = prefs.screenTimeLimitMinutes == mins
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = if (active) SageDeep else Color(0xFFEBE7DC),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(50))
                                        .clickable { onSetScreenTimeLimit(mins) }
                                        .testTag("screentime_$mins")
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(vertical = 10.dp)
                                    ) {
                                        Text(
                                            text = if (mins == 0) "Off" else "${mins}m",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (active) Color.White else MossInk
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Default Calming Soundscape",
                            style = MaterialTheme.typography.titleMedium,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        CalmingTrack.entries.forEach { track ->
                            val active = prefs.favoriteAudioTrack == track
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (active) SagePrimary.copy(alpha = 0.25f) else Color(0xFFF3EFE6),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSetFavoriteAudioTrack(track) }
                            ) {
                                Text(
                                    text = "${track.title} — ${track.subtitle}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                    color = MossInk,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = newPinField,
                                onValueChange = { if (it.length <= 6) newPinField = it },
                                label = { Text("Change Caregiver PIN") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                                modifier = Modifier.weight(1f)
                            )
                            Button(
                                onClick = {
                                    if (newPinField.length >= 4) {
                                        onSetParentPin(newPinField)
                                        newPinField = ""
                                        pinSavedMessage = "PIN updated locally."
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("Save")
                            }
                        }
                        pinSavedMessage?.let {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = it, style = MaterialTheme.typography.bodyMedium, color = SageDeep)
                        }
                    }
                }

                // 3. Age-Appropriate Conversation Prompts
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = WarmCream,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.QuestionAnswer,
                                contentDescription = "Conversation prompts",
                                tint = SageDeep
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "After-Session Conversation Starters",
                                style = MaterialTheme.typography.titleLarge,
                                color = MossInk
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        PARENT_CONVERSATION_PROMPTS.forEach { prompt ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFF3EFE6),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "${prompt.ageGroup.label} · ${prompt.topic}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SageDeep
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = prompt.promptText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MossInk
                                    )
                                }
                            }
                        }
                    }
                }

                // 4. Transparency & Safety Disclaimer + Zero Data Collection
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = Color(0xFFF9EFEA),
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = "Disclaimer",
                                tint = SafetyAccent
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.disclaimer_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = MossInk
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.disclaimer_body),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.privacy_promise),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = SageDeep
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
