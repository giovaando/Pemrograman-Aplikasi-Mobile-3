# MyProfile App 📱 — Tugas 3

Aplikasi profil pribadi berbasis **Kotlin Multiplatform + Compose Multiplatform** yang dapat berjalan di **Android** dan **Desktop (JVM)**.

> Tugas Praktikum Minggu **3** — IF25-22017 Pengembangan Aplikasi Mobile  
> Institut Teknologi Sumatera

---

## Deskripsi Tugas

Membuat aplikasi **"My Profile App"** dengan fitur:

1. **Halaman Profile** — header dengan foto profil (circular) dan nama, bio/deskripsi singkat, list informasi kontak (Email, Phone, Location, GitHub)
2. **Minimal 3 Composable Functions** yang reusable: `ProfileHeader`, `InfoItem`, `ProfileCard`, `SkillChip`
3. **Komponen UI** — Column, Row, Box, Card, Text, Button, OutlinedButton, Icon, HorizontalDivider, Modifier

---

## Struktur Project

```
composeApp/src/commonMain/kotlin/com/example/myprofile/
│
├── App.kt                   ← Entry point — state sederhana dengan remember
│
├── model/
│   └── ProfileData.kt       ← Data class profil
│
├── ui/
│   ├── ProfileHeader.kt     ← Composable 1: Header gradient + avatar circular
│   ├── InfoItem.kt          ← Composable 2: Baris info (icon + label + nilai)
│   ├── ProfileCard.kt       ← Composable 3: Card section generik (content slot)
│   └── SkillChip.kt         ← Composable 4: Chip skill/teknologi
│
└── theme/
    └── Theme.kt             ← Warna dan konstanta tema aplikasi
```

---

## Composable Functions

### 1. `ProfileHeader(name, title)`
Header halaman profil dengan background gradient biru, avatar circular, nama bold, dan badge judul.

### 2. `InfoItem(icon, label, value, iconTint, theme)`
Satu baris informasi: icon berwarna + label kecil + nilai. Digunakan berulang untuk Email, Phone, Location, GitHub.

### 3. `ProfileCard(title, icon, theme, content)`
Card generik dengan header (icon + judul) dan *content slot* (`@Composable ColumnScope`). Digunakan 3× untuk Bio, Kontak, dan Skills.

### 4. `SkillChip(skill, theme)`
Chip pill kecil untuk satu item skill/teknologi. Digunakan berulang dalam grid skills.

---

## Komponen UI yang Digunakan

`Column` · `Row` · `Box` · `Card` · `Text` · `Button` · `OutlinedButton` · `Icon` · `HorizontalDivider` · `Modifier` · `AnimatedVisibility`

---

## Fitur Tambahan (Bonus)

- **AnimatedVisibility** — section Informasi Kontak bisa disembunyikan/ditampilkan dengan animasi `fadeIn + slideInVertically`

---

## Cara Build

### Android
```bash
./gradlew :composeApp:assembleDebug
```

### Desktop
```bash
./gradlew :composeApp:run
```

---

## Screenshot

![Profile View](screenshots/screenshots_profile.png)
![Desktop](screenshots/screenshots_desktop.png)
![Android](screenshots/screenshots_android.png)
