# SiLapor Bandar Lampung - JavaFX

Project sederhana JavaFX untuk Kuis PBO Pertemuan 12. Tampilan dibuat sederhana dengan latar putih dan menu dasar agar mudah dipahami dan dikembangkan.

## Isi aplikasi
- Form pengaduan: nama, kategori, lokasi, dan deskripsi.
- Tombol Kirim Laporan dengan validasi kolom.
- Pop-up Alert untuk peringatan, keberhasilan, dan kesalahan.
- Menu Data Laporan untuk melihat laporan yang masuk.
- Petugas dapat mengubah status laporan.

## Menjalankan project
1. Pastikan JDK 21 dan Maven sudah terpasang.
2. Buka folder project ini di VS Code.
3. Buka terminal pada folder yang berisi `pom.xml`.
4. Jalankan perintah:

```bash
mvn clean javafx:run
```

Data laporan disimpan sementara menggunakan ObservableList selama aplikasi berjalan.
