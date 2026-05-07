# Sistem Retail Enterprise - Modul Manajemen Stok

[cite_start]Proyek ini dibuat untuk memenuhi tugas UTS Pemrograman II[cite: 1, 2]. [cite_start]Aplikasi ini merupakan representasi sederhana dari modul sistem informasi pada perusahaan retail nasional dengan skala besar (200 cabang dan 1 juta pelanggan)[cite: 5, 6, 8].

## Deskripsi Proyek
[cite_start]Aplikasi berbasis Java ini mensimulasikan Modul Manajemen Stok/Inventory yang dirancang untuk mengatasi masalah ketidaksinkronan stok antar cabang[cite: 9, 19]. [cite_start]Sistem ini mengimplementasikan fitur dasar manajemen data produk yang dapat dikembangkan lebih lanjut ke dalam arsitektur yang lebih kompleks[cite: 14].

## Fitur Utama
[cite_start]Sesuai dengan instruksi tugas nomor 2, aplikasi ini memiliki fitur sebagai berikut[cite: 20]:
 [cite_start]Tambah Produk: Memungkinkan pengguna untuk memasukkan nama produk, jumlah stok awal, dan harga ke dalam sistem[cite: 23].
 [cite_start]Tampilkan Semua Produk: Menampilkan daftar seluruh produk yang terdaftar beserta detail stok dan harganya secara real-time[cite: 25].
 [cite_start]Simulasi Pembelian: Fitur untuk mensimulasikan transaksi yang secara otomatis akan mengurangi jumlah stok produk yang tersedia di sistem[cite: 24].

## Spesifikasi Teknis
 [cite_start]Bahasa Pemrograman: Java [cite: 18]
 Build System: Maven
 JDK: Oracle OpenJDK 17.0.12
 IDE: IntelliJ IDEA

## Struktur Kode
 `Produk.java`: Class model untuk merepresentasikan entitas produk (Nama, Stok, Harga).
 `Main.java`: Class utama yang berisi logika menu dan alur program.

## Cara Menjalankan
1.  Buka project `SistemRetailEnterprise` di IntelliJ IDEA.
2.  Pastikan JDK 17 sudah terkonfigurasi pada project settings.
3.  Jalankan file `Main.java`.
4.  Gunakan menu interaktif pada konsol untuk mengelola data stok.

---
Disusun Oleh: Aditya Warman  
Dosen Pengampu: Ade Putra Prima Suhendri, S.Kom, M.Kom 