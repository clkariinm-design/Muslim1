package com.nuur.muslim.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1CreamPillButton
import com.nuur.muslim.ui.components.Muslim1PrimaryButton
import com.nuur.muslim.ui.components.Muslim1SecondaryButton
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.CinzelFontFamily
import com.nuur.muslim.ui.theme.GoldLight
import com.nuur.muslim.ui.theme.IvoryText
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurRadius

@Composable
fun ProfileScreen(
    settings: UserSettings,
    strings: AppStrings,
    bookmarksCount: Int,
    notesCount: Int,
    cachedTafsirCount: Int,
    onOpenAuth: () -> Unit,
    onSignOut: () -> Unit,
    onOpenStudyTab: (Int) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenDownloadManager: () -> Unit,
    onExportBackup: () -> Unit,
    onImportBackup: () -> Unit
) {
    val ext = LocalMuslimColors.current
    val displayName = settings.profileDisplayName.ifBlank { strings.brandName }
    val khatamPercent = ((settings.khatamAyahsRead.coerceIn(0, 6236) / 6236f) * 100).toInt()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.profileTitle,
                subtitle = strings.brandName
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("profile_lazy_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Emerald Identity Banner
                item {
                    Surface(
                        shape = RoundedCornerShape(NuurRadius.xl),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(ext.heroTop, ext.heroMid, ext.heroBottom)
                                    )
                                )
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = IvoryText.copy(alpha = 0.16f),
                                    border = BorderStroke(1.5.dp, GoldLight.copy(alpha = 0.7f)),
                                    modifier = Modifier.size(62.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Person,
                                            contentDescription = null,
                                            tint = GoldLight,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = displayName,
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontFamily = CinzelFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = IvoryText,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (settings.isProfileSignedIn && settings.profileEmail.isNotBlank()) {
                                            settings.profileEmail
                                        } else {
                                            strings.brandTagline
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = IvoryText.copy(alpha = 0.85f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Muslim1Badge(
                                        text = if (settings.isProfileSignedIn) "Local Profile Active" else "Local Guest Mode",
                                        containerColor = IvoryText.copy(alpha = 0.18f),
                                        contentColor = GoldLight
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Muslim1CreamPillButton(
                                    text = if (settings.isProfileSignedIn) strings.authSignInTitle else strings.signInCta,
                                    leadingIcon = Icons.Default.Person,
                                    onClick = onOpenAuth,
                                    modifier = Modifier.testTag("profile_open_auth_button")
                                )
                                if (settings.isProfileSignedIn) {
                                    Muslim1CreamPillButton(
                                        text = strings.signOutCta,
                                        leadingIcon = Icons.AutoMirrored.Filled.Logout,
                                        onClick = onSignOut
                                    )
                                }
                            }
                        }
                    }
                }

                // Stats Grid
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ProfileStatTile(
                            icon = Icons.Default.LocalFireDepartment,
                            value = "${settings.streakDays}",
                            label = strings.streakDaysLabel,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatTile(
                            icon = Icons.Default.Bookmark,
                            value = "$bookmarksCount",
                            label = strings.bookmarksTab,
                            onClick = { onOpenStudyTab(0) },
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatTile(
                            icon = Icons.Default.EditNote,
                            value = "$notesCount",
                            label = strings.notesTab,
                            onClick = { onOpenStudyTab(1) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Reading & Tafsir Progress
                item {
                    Muslim1Card {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.khatamProgress,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$khatamPercent%",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { khatamPercent / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${settings.khatamAyahsRead} / 6,236 ${strings.ayahsReadLabel} • ${strings.tafsirProgressLabel}: ${settings.tafsirAyahsReadCount} • ${strings.tafsirCachedBadge}: $cachedTafsirCount",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Backup & Quick Links
                item {
                    Muslim1Card {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Backup, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = strings.backupSectionTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.backupSectionDesc,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Muslim1PrimaryButton(
                                text = strings.exportBackup,
                                onClick = onExportBackup,
                                modifier = Modifier.weight(1f)
                            )
                            Muslim1SecondaryButton(
                                text = strings.importBackup,
                                onClick = onImportBackup,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                item {
                    Muslim1Card(onClick = onOpenDownloadManager) {
                        ProfileLinkRow(
                            icon = Icons.Default.AutoStories,
                            title = strings.downloadManagerTitle,
                            subtitle = strings.tafsirCachedBadge
                        )
                    }
                }
                item {
                    Muslim1Card(onClick = onOpenSettings) {
                        ProfileLinkRow(
                            icon = Icons.Default.Settings,
                            title = strings.settingsTitle,
                            subtitle = strings.settingsSubtitle
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileStatTile(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Muslim1Card(
        modifier = modifier,
        contentPadding = PaddingValues(12.dp),
        onClick = onClick
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ProfileLinkRow(icon: ImageVector, title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun AuthScreen(
    settings: UserSettings,
    strings: AppStrings,
    onSaveProfile: (String, String) -> Unit,
    onSignOut: () -> Unit,
    onImportBackup: () -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember(settings.profileDisplayName) { mutableStateOf(settings.profileDisplayName) }
    var email by remember(settings.profileEmail) { mutableStateOf(settings.profileEmail) }
    var savedToast by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.authSignInTitle,
                subtitle = strings.brandName,
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Muslim1Card {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = strings.privacyPolicyTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.authSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item {
                    Muslim1Card {
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = {
                                fullName = it
                                savedToast = false
                            },
                            label = { Text(strings.fullNameLabel) },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(NuurRadius.md),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("auth_name_input")
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = email,
                            onValueChange = {
                                email = it
                                savedToast = false
                            },
                            label = { Text(strings.emailLabel) },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(NuurRadius.md),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("auth_email_input")
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Muslim1PrimaryButton(
                            text = strings.signInCta,
                            enabled = fullName.isNotBlank(),
                            onClick = {
                                onSaveProfile(fullName, email)
                                savedToast = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("auth_submit_button")
                        )
                        if (savedToast) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "${strings.save} ✓",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        if (settings.isProfileSignedIn) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Muslim1SecondaryButton(
                                text = strings.signOutCta,
                                leadingIcon = Icons.AutoMirrored.Filled.Logout,
                                onClick = onSignOut,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                item {
                    Muslim1Card {
                        Text(
                            text = strings.importBackup,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.backupSectionDesc,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Muslim1SecondaryButton(
                            text = strings.importBackup,
                            leadingIcon = Icons.Default.Backup,
                            onClick = onImportBackup,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
