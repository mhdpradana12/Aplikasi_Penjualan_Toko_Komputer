# Aplikasi Penjualan Toko Komputer

Aplikasi desktop **CRUD sederhana** untuk penjualan toko komputer, dibangun dengan **Java (Swing)** dan **MySQL** menggunakan NetBeans. Aplikasi ini dipakai untuk mengelola data admin, data barang, dan transaksi penjualan.

## Fitur

- Kelola data **admin** (tambah, ubah, hapus, tampil).
- Kelola data **barang** (tambah, ubah, hapus, tampil).
- Kelola **transaksi** penjualan, dengan pemilihan tanggal memakai komponen kalender (JCalendar).
- Data tersimpan di database MySQL.

## Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa | Java |
| Antarmuka | Java Swing (GUI dibuat dengan NetBeans GUI Builder) |
| Database | MySQL |
| IDE | NetBeans (proyek berbasis Ant) |
| Library | [JCalendar 1.3.3](https://toedter.com/jcalendar/) dan MySQL Connector/J 8.0.29 |

## Struktur Kode

Kode sumber ada di `src/AplikasiPenjualan/`. File-nya dikelompokkan lewat huruf awal namanya:

| Awalan | Peran | File |
|---|---|---|
| `E` | **Entity**: menyimpan data (model) | `EAdmin`, `EBarang`, `ETransaksi` |
| `C` | **Controller**: logika CRUD ke database | `CAdmin`, `CBarang`, `CTransaksi` |
| `F` | **Form**: tampilan GUI (`.java` dan `.form`) | `FAdmin`, `FBarang`, `FTransaksi` |
| | **Koneksi**: pengaturan koneksi ke MySQL | `Koneksi` |

Dengan pola ini, setiap data (admin, barang, transaksi) punya tiga file yang berpasangan: `E…` untuk datanya, `C…` untuk prosesnya, dan `F…` untuk tampilannya.

## Struktur Folder

```
├── src/AplikasiPenjualan/   # kode sumber (Entity, Controller, Form, Koneksi)
├── database/
│   └── db_aplikasi.sql      # struktur dan data awal database
├── dist/                    # hasil build: file .jar dan library pendukung
│   ├── AplikasiPenjualanTokoKomputer.jar
│   └── lib/
├── build/                   # hasil kompilasi (dibuat otomatis oleh NetBeans)
├── nbproject/               # konfigurasi proyek NetBeans
├── test/                    # folder pengujian (kosong)
├── build.xml
└── manifest.mf
```

## Instalasi

1. Pasang **JDK**, **NetBeans**, dan **MySQL** (bisa lewat XAMPP atau Laragon).
2. Buka phpMyAdmin dan buat database baru. Nama database harus sama dengan yang dipakai di `Koneksi.java`.
3. Impor file `database/db_aplikasi.sql` ke database tersebut.
4. Buka proyek di NetBeans (**File → Open Project**).
5. Sesuaikan pengaturan koneksi (host, nama database, username, password) di `src/AplikasiPenjualan/Koneksi.java`.
6. Pastikan library `JCalendar-1.3.3.jar` dan `mysql-connector-java-8.0.29.jar` sudah terpasang di bagian **Libraries** proyek. Salinannya ada di `dist/lib/`.
7. Jalankan aplikasi dengan **Run Project** (F6).

Alternatif tanpa NetBeans, jalankan file yang sudah di-build. Folder `lib/` harus tetap berada di samping file `.jar`:

```
java -jar dist/AplikasiPenjualanTokoKomputer.jar
```
