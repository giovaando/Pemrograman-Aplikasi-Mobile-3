package com.example.myprofile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myprofile.theme.AppColors
import com.example.myprofile.theme.AppTheme
import com.example.myprofile.ui.InfoItem
import com.example.myprofile.ui.ProfileCard
import com.example.myprofile.ui.ProfileHeader
import com.example.myprofile.ui.SkillChip

// ── Data profil (hardcoded untuk Tugas 3 — belum pakai ViewModel) ──
private val profileName     = "Giovan Lado"
private val profileTitle    = "Data Engineer | ITERA"
private val profileBio      = "Mahasiswa Teknik Informatika Institut Teknologi Sumatera " +
        "yang passionate dalam pengembangan aplikasi mobile cross-platform menggunakan " +
        "Kotlin Multiplatform & Compose Multiplatform."
private val profileEmail    = "giovan.123140068@student.itera.ac.id"
private val profilePhone    = "+62 812-3456-7890"
private val profileLocation = "Bandar Lampung, Indonesia"
private val profileGithub   = "github.com/02-068-GiovanLado"
private val profileSkills   = listOf("Kotlin", "Compose", "Android", "KMP", "Coroutines", "MVVM", "Git")

@Composable
fun App() {
    // State sederhana menggunakan remember (Tugas 3 — belum pakai ViewModel)
    var showContact by remember { mutableStateOf(true) }

    val theme = AppTheme(isDark = false)

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary    = AppColors.Primary,
            background = AppColors.BackgroundLight,
            surface    = AppColors.SurfaceLight
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = theme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {

                // ── 1. Profile Header ─────────────────────────
                ProfileHeader(
                    name  = profileName,
                    title = profileTitle
                )

                Spacer(modifier = Modifier.height(8.dp))

                // ── 2. Bio Card ───────────────────────────────
                ProfileCard(
                    title = "Tentang Saya",
                    icon  = Icons.Filled.Person,
                    theme = theme
                ) {
                    Text(
                        text      = profileBio,
                        fontSize  = 14.sp,
                        color     = theme.textSecondary,
                        lineHeight = 22.sp,
                        textAlign  = TextAlign.Justify
                    )
                }

                // ── 3. Kontak Card ────────────────────────────
                ProfileCard(
                    title = "Informasi Kontak",
                    icon  = Icons.Filled.Info,
                    theme = theme
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showContact = !showContact }) {
                            Icon(
                                imageVector     = Icons.Filled.Search,
                                contentDescription = "Toggle",
                                modifier        = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text     = if (showContact) "Sembunyikan" else "Tampilkan",
                                fontSize = 12.sp
                            )
                        }
                    }

                    AnimatedVisibility(
                        visible = showContact,
                        enter   = fadeIn() + slideInVertically(),
                        exit    = fadeOut()
                    ) {
                        Column {
                            InfoItem(
                                icon     = Icons.Filled.Email,
                                label    = "Email",
                                value    = profileEmail,
                                iconTint = AppColors.IconEmail,
                                theme    = theme
                            )
                            HorizontalDivider(color = theme.background)
                            InfoItem(
                                icon     = Icons.Filled.Phone,
                                label    = "Phone",
                                value    = profilePhone,
                                iconTint = AppColors.IconPhone,
                                theme    = theme
                            )
                            HorizontalDivider(color = theme.background)
                            InfoItem(
                                icon     = Icons.Filled.LocationOn,
                                label    = "Location",
                                value    = profileLocation,
                                iconTint = AppColors.IconLocation,
                                theme    = theme
                            )
                            HorizontalDivider(color = theme.background)
                            InfoItem(
                                icon     = Icons.Filled.Star,
                                label    = "GitHub",
                                value    = profileGithub,
                                iconTint = AppColors.IconGithub,
                                theme    = theme
                            )
                        }
                    }
                }

                // ── 4. Skills Card ────────────────────────────
                ProfileCard(
                    title = "Skill & Teknologi",
                    icon  = Icons.Filled.Star,
                    theme = theme
                ) {
                    profileSkills.chunked(3).forEach { rowSkills ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowSkills.forEach { skill ->
                                SkillChip(skill = skill, theme = theme)
                            }
                        }
                    }
                }

                // ── 5. Action Buttons ─────────────────────────
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick  = { /* akan diimplementasi di Tugas 4 */ },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "Edit Profil", fontWeight = FontWeight.SemiBold)
                    }

                    OutlinedButton(
                        onClick  = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector        = Icons.Filled.Share,
                            contentDescription = "Share",
                            modifier           = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Bagikan", fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
