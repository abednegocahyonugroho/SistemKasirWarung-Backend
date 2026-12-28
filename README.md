# Sistem Kasir Warung — Backend (Spring Boot)

Backend REST API untuk **Modul 15: Tugas COTS** yang memisahkan logika bisnis dan akses database MySQL (`db_warung_bu_wiwi`) dari aplikasi GUI Java Swing (`SistemKasirWarung`).

## Arsitektur

Menggunakan pola **Modular Monolith** (1 aplikasi Spring Boot, 1 database MySQL) dengan pemisahan package berdasarkan domain dan tanggung jawab lintas-domain:

```text
src/main/java/com/warung/kasir/
├── SistemKasirWarungBackendApplication.java
├── barang/                     # Modul domain Barang
│   ├── Barang.java             # Entity JPA (tabel: barang)
│   ├── BarangRequest.java      # DTO input POST + validasi
│   ├── BarangUpdateRequest.java# DTO input PUT + validasi
│   ├── BarangResponse.java     # DTO output REST API
│   ├── BarangRepository.java   # Spring Data JPA Repository
│   ├── BarangService.java      # Logika bisnis & transaksi
│   └── BarangController.java   # REST Controller (/api/barang)
└── common/                     # Modul lintas-domain
    ├── ApiErrorResponse.java
    ├── DuplicateResourceException.java
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## Prasyarat

- Java 25
- Maven 3.9+ (atau gunakan `./mvnw` / `mvnw.cmd`)
- MySQL Server 8.0 (`db_warung_bu_wiwi`)

## Setup Database & Konfigurasi

1. Pastikan database `db_warung_bu_wiwi` sudah tersedia di MySQL:
   ```sql
   CREATE DATABASE IF NOT EXISTS db_warung_bu_wiwi;
   ```
   Skema tabel `barang` berada di `src/main/resources/schema.sql` dan otomatis dijalankan dengan aman (`CREATE TABLE IF NOT EXISTS`) tanpa menimpa data yang sudah ada.

2. Atur kredensial database **tanpa menyimpannya ke Git**:
   - **Opsi A — Environment Variable (PowerShell):**
     ```powershell
     $env:DB_USERNAME="root"
     $env:DB_PASSWORD="password_mysql_lokal"
     mvn spring-boot:run
     ```
   - **Opsi B — File lokal (`application-local.properties`):**
     Salin `src/main/resources/application-local.properties.example` menjadi `src/main/resources/application-local.properties`, isi password lokal, lalu jalankan:
     ```powershell
     mvn spring-boot:run "-Dspring-boot.run.profiles=local"
     ```
     File `application-local.properties` sudah masuk `.gitignore`.

## Menjalankan Unit Test

```powershell
mvn test
```

Catatan: `BarangServiceTest` berjalan tanpa koneksi MySQL (Mockito). Test integrasi konteks Spring Boot (`SistemKasirWarungBackendApplicationTests`) otomatis aktif jika environment variable `DB_PASSWORD` diset.

## Daftar Endpoint REST API

Base URL default: `http://localhost:8080/api/barang`

| Method | Endpoint | Body / Deskripsi | Status Sukses | Status Error |
|---|---|---|---|---|
| `GET` | `/api/barang` | Ambil seluruh data barang | `200 OK` | — |
| `GET` | `/api/barang/{id}` | Ambil 1 barang berdasarkan `id_barang` | `200 OK` | `404 Not Found` |
| `POST` | `/api/barang` | Tambah barang baru (`BarangRequest`) | `201 Created` | `400 Bad Request`, `409 Conflict` |
| `PUT` | `/api/barang/{id}` | Perbarui data barang (`BarangUpdateRequest`) | `200 OK` | `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/barang/{id}` | Hapus barang berdasarkan `id_barang` | `204 No Content` | `404 Not Found` |

Contoh body `POST /api/barang`:

```json
{
  "idBarang": "BRG001",
  "namaBarang": "Beras 5kg",
  "hargaJual": 65000,
  "stokBarang": 10,
  "batasStokMinimum": 3
}
```
