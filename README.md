# My Profile App - Andinirhm ✨

Aplikasi profil pribadi yang modern, lucu (*cute*), dan interaktif, dikembangkan menggunakan **Compose Multiplatform**. Aplikasi ini dirancang dengan estetika pastel yang ceria dan fitur kustomisasi yang lengkap.

## ✨ Fitur Utama
1. **Modern & Cute UI**: Desain antarmuka menggunakan palet warna pastel (Pink, Lavender, Soft Blue) dengan sudut membulat (*extra rounded*) untuk kesan yang bersahabat.
2. **Dynamic Profile Header**: Menampilkan nama dan bio dengan layout yang bersih. Mendukung tampilan foto profil kustom atau ikon avatar default yang estetik.
3. **Skills Tag Cloud**: Fitur menarik yang menampilkan daftar keahlian (Kotlin, UI Design, dll) dalam bentuk label horizontal yang dapat digeser (*scrollable*).
4. **Advanced Edit Profile**: 
   - Mengubah Nama dan Bio secara real-time.
   - **Photo Management**: Fitur untuk menghapus foto profil (beralih ke avatar) atau meresetnya kembali ke foto asli.
5. **Modern Dark Mode Toggle**: Pengaturan tema gelap yang ditempatkan di dalam menu edit dengan tampilan kartu informasi yang informatif (menampilkan status tema aktif).
6. **Architecture MVVM**: Pemisahan logika bisnis dan UI yang solid menggunakan `ViewModel` dan `StateFlow` untuk manajemen state yang responsif.

## 📸 Screenshots
*(Tambahkan screenshot profil Anda di sini untuk mempercantik README)*

| Profile View | Edit & Dark Mode | Skills Section |
| :---: | :---: | :---: |
| [ Tempat Kosong SS Profile ] | [ Tempat Kosong SS Edit ] | [ Tempat Kosong SS Skills ] |

## 🛠️ Teknologi yang Digunakan
- **Kotlin Multiplatform (KMP)**
- **Jetpack Compose / Compose Multiplatform**
- **Material Design 3 (M3)**
- **Kotlin Coroutines & Flow**
- **Lifecycle ViewModel (Compose)**

## 📂 Struktur Proyek
- `org.tugas3.project.data`: Berisi `ProfileUiState.kt` (State data terpusat).
- `org.tugas3.project.viewmodel`: Berisi `ProfileViewModel.kt` (Logika update data & tema).
- `org.tugas3.project.ui`: Komponen UI modular (`ProfileHeader`, `InfoItem`, `ProfileCard`, `DarkModeToggleCard`).
- `App.kt`: Navigasi utama dan definisi tema warna.

## 🚀 Cara Menjalankan
1. Clone repository ini.
2. Buka di **Android Studio**.
3. Sinkronkan Gradle.
4. Jalankan pada Emulator atau Device Android Anda.

---
**Dibuat oleh:** Andinirhm 🌸
