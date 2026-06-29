# Sistem Pemesanan Tiket Kapal Sungai Barito 🚢

Nama:[Sarulah]  
NPM:[2410010643]  
Kelas:[4E REG Banjarmasin]  
Mata Kuliah: Pemrograman Berbasis Objek 1

---

## Deskripsi Program

Sistem Pemesanan Tiket Kapal Sungai Barito adalah aplikasi berbasis konsol (terminal) menggunakan bahasa Java yang mensimulasikan proses pemesanan tiket kapal di kawasan Sungai Barito, Banjarmasin, Kalimantan Selatan. Pengguna dapat memesan tiket reguler maupun eksekutif, memilih rute dan kapal, serta melihat laporan pendapatan.

---

## Fitur Program

- Melihat daftar kapal dan jadwal keberangkatan
- Melihat daftar rute perjalanan beserta harga
- Memesan tiket kelas Reguler
- Memesan tiket kelas Eksekutif (dengan biaya tambahan & opsi makan)
- Melihat semua tiket yang sudah dipesan
- Mencari tiket berdasarkan ID
- Laporan ringkasan pendapatan

---

## Struktur Class

```
SistemTiketKapal (Main)
├── Kapal.java
├── Rute.java
├── Penumpang.java
├── Tiket.java (Parent)
└── TiketEksekutif.java (Child - extends Tiket)
```

---

## Tabel Penilaian

| No | Materi          | Diterapkan Pada                                      | Nilai |
|----|-----------------|------------------------------------------------------|-------|
| 1  | Class           | `Kapal`, `Rute`, `Penumpang`, `Tiket`, `TiketEksekutif` | 5   |
| 2  | Object          | `new Kapal(...)`, `new Penumpang(...)`, `new Tiket(...)`, `new TiketEksekutif(...)` | 5 |
| 3  | Atribut         | `idKapal`, `namaKapal`, `nama`, `noKtp`, `hargaDasar`, dsb | 5 |
| 4  | Constructor     | Semua class memiliki constructor berparameter         | 5     |
| 5  | Mutator         | `setNama()`, `setHargaDasar()`, `setKapasitas()`, dsb | 5    |
| 6  | Accessor        | `getNama()`, `getHargaDasar()`, `getKapasitas()`, dsb | 5    |
| 7  | Encapsulation   | Semua atribut `private`, akses via getter/setter      | 5     |
| 8  | Inheritance     | `TiketEksekutif extends Tiket`                        | 5     |
| 9  | Polymorphism    | `hitungHarga()` di-override di `TiketEksekutif`; `tampilkanInfo()` dipanggil polimorfik | 10 |
| 10 | Seleksi         | `switch` pada menu utama, `if` validasi input, seleksi kelas tiket | 5 |
| 11 | Perulangan      | `for` pada tampil kapal, rute, semua tiket, laporan, pencarian | 5 |
| 12 | IO Sederhana    | `Scanner` untuk input, `System.out.println/printf` untuk output | 10 |
| 13 | Array           | `daftarTiket[]`, `daftarPenumpang[]`, `daftarKapal[]`, `daftarRute[]` | 15 |
| 14 | Error Handling  | `try-catch` untuk `NumberFormatException`, `IllegalArgumentException`, `ArrayIndexOutOfBoundsException` | 15 |
| **TOTAL** | | | **100** |

---

## Cara Menjalankan

1. Clone repositori ini
2. Masuk ke folder `src`
3. Compile: `javac *.java`
4. Jalankan: `java SistemTiketKapal`

---

## Screenshot / Demo

> *(Tambahkan screenshot atau link video YouTube di sini)*

---

## Video Penjelasan

> Link YouTube: *(tambahkan link)*
