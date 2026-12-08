# SiLapor Bandar Lampung – Revisi (Penyimpanan Sementara)

## Perubahan
- Tampilan JavaFX diperbarui dengan header, warna, dan panel yang lebih rapi.
- Nama pelapor hanya menerima huruf dan spasi.
- Nomor telepon hanya menerima angka (10–15 digit).
- Data laporan dan perubahan status disimpan sementara selama aplikasi berjalan.
- Saat aplikasi ditutup, data laporan akan hilang. Saat aplikasi dibuka kembali, daftar laporan dimulai dari kosong.
- Tidak menggunakan database untuk versi ini.

## Menjalankan proyek
1. Pastikan JDK 21 dan Maven sudah terpasang.
2. Buka folder proyek ini di VS Code atau IDE Java.
3. Jalankan terminal dari folder yang berisi `pom.xml`, lalu ketik:

   `mvn clean javafx:run`

Akun petugas yang didefinisikan di kode: username `petugas`, password `12345`.
