# 📝 Catatanku — CRUD Notes App

Aplikasi mobile pencatatan tugas/kegiatan berbasis **Kotlin Native Android**, terhubung ke **database MySQL** melalui **REST API (PHP)**. Dibuat sebagai tugas praktikum mata kuliah Mobile Programming.

## 📌 Deskripsi

Catatanku adalah aplikasi CRUD (Create, Read, Update, Delete) sederhana untuk mengelola catatan/tugas. Setiap catatan memiliki judul, isi, tanggal, dan status pengerjaan (Belum Selesai / Proses / Selesai). Seluruh data disimpan di database MySQL dan diakses oleh aplikasi Android melalui REST API menggunakan **Retrofit**.

## ✨ Fitur

- ➕ **Tambah catatan** — input judul, isi, tanggal (date picker), dan status
- 📋 **Tampilkan daftar catatan** — menggunakan `RecyclerView`, data diambil real-time dari database
- ✏️ **Edit catatan** — ubah data yang sudah tersimpan
- 🗑️ **Hapus catatan** — dengan dialog konfirmasi
- 🔄 **Pull to refresh** — refresh daftar catatan dari server
- 🎨 Indikator warna status (merah/oranye/hijau)

## 🛠️ Tech Stack

**Android (Client)**
- Kotlin
- Retrofit2 + Gson — komunikasi ke REST API
- RecyclerView — menampilkan daftar data
- Coroutines — operasi asynchronous
- Material Components

**Backend (Server)**
- PHP (native, tanpa framework)
- MySQL — penyimpanan data
- REST API dengan response format JSON

## 📂 Struktur Project

```
├── android-kotlin/              # Source code aplikasi Android
│   └── app/src/main/
│       ├── java/com/example/catatanku/
│       │   ├── model/           # Data class (Catatan, response wrapper)
│       │   ├── network/         # Retrofit ApiService & client
│       │   ├── adapter/         # RecyclerView adapter
│       │   └── ui/              # MainActivity, AddEditActivity
│       └── res/                 # Layout XML, resources
│
└── backend/                     # Backend REST API
    ├── catatan.sql              # Skema database MySQL
    └── api/
        ├── config.php           # Koneksi database
        ├── create.php           # Endpoint tambah data
        ├── read.php             # Endpoint ambil semua data
        ├── read_single.php      # Endpoint ambil satu data
        ├── update.php           # Endpoint ubah data
        └── delete.php           # Endpoint hapus data
```

## 🚀 Cara Menjalankan

### 1. Setup Backend

1. Jalankan **Laragon** / **XAMPP**, pastikan Apache dan MySQL aktif
2. Copy folder `backend/api/` ke `www/tugas_praktikum/` (Laragon) atau `htdocs/tugas_praktikum/` (XAMPP)
3. Buka **phpMyAdmin**, import `backend/catatan.sql`
4. Tes endpoint di browser: `http://localhost/tugas_praktikum/api/read.php`

### 2. Setup Android App

1. Buka folder `android-kotlin/` sebagai project di **Android Studio**
2. Sync Gradle dependencies
3. Sesuaikan `BASE_URL` di `RetrofitClient.kt`:
   - Emulator → `http://10.0.2.2/tugas_praktikum/api/`
   - HP fisik (1 jaringan WiFi dengan laptop) → `http://<IP_LAPTOP>/tugas_praktikum/api/`
4. Run aplikasi ke emulator atau HP

## 📡 API Endpoints

| Method | Endpoint | Deskripsi |
|---|---|---|
| GET | `/api/read.php` | Ambil semua catatan |
| GET | `/api/read_single.php?id=` | Ambil satu catatan |
| POST | `/api/create.php` | Tambah catatan baru |
| POST | `/api/update.php` | Update catatan |
| POST | `/api/delete.php` | Hapus catatan |

## 📱 Screenshot

| Daftar Catatan | Tambah/Edit Catatan |
|---|---|
| _tambahkan screenshot di sini_ | _tambahkan screenshot di sini_ |

## 🎥 Video Demo

[Link YouTube demo aplikasi](#)

## 👤 Author

**Nama:** —
**NIM:** —
**Mata Kuliah:** Mobile Programming — Praktikum CRUD Android Networking & MySQL
