# SiLapor Bandar Lampung

Aplikasi console sederhana untuk pelaporan dan pengelolaan pengaduan fasilitas umum di Bandar Lampung. Project ini dibuat menggunakan Java dan cocok dijalankan melalui VS Code.

## Kebutuhan
- JDK 21 (JDK 17 atau versi lebih baru juga dapat digunakan)
- Visual Studio Code
- Extension Pack for Java

## Cara menjalankan di VS Code
1. Ekstrak ZIP.
2. Buka folder `SiLapor_Bandar_Lampung` melalui VS Code.
3. Pastikan JDK sudah terpasang. Cek di terminal:
   - `java -version`
   - `javac -version`
4. Buka `src/silapor/Main.java`.
5. Klik tombol **Run** di atas method `main`, atau jalankan melalui terminal dari folder utama project:

   ```bash
   javac -d out src/silapor/*.java
   java -cp out silapor.Main
   ```

## Akun demo
Versi awal ini belum memakai autentikasi password. Pilihan login hanya untuk memilih jenis menu:
- Masyarakat: menu untuk membuat dan melihat laporan.
- Petugas: menu untuk melihat dan memperbarui status laporan.

## Fitur
- Membuat laporan fasilitas umum.
- Kategori jalan rusak, lampu jalan mati, saluran air tersumbat, sampah, dan fasilitas lainnya.
- Melihat seluruh laporan.
- Mencari laporan berdasarkan kode.
- Petugas memperbarui status laporan.

## Penerapan materi PBO
1. **Scanner dan Control Flow:** input pengguna menggunakan `Scanner`, menu menggunakan `while`, `switch`, dan `if/else`.
2. **Class dan Object:** terdapat class `Pengguna`, `Masyarakat`, `Petugas`, `Laporan`, dan `Main`; objek dibuat di class `Main`.
3. **Encapsulation:** atribut dibuat `private` dan diakses melalui getter/setter.
4. **Inheritance:** `Masyarakat` dan `Petugas` merupakan subclass dari `Pengguna`.

## Catatan
- Data laporan disimpan sementara di `ArrayList`, sehingga akan hilang ketika program ditutup.
- Project ini adalah program awal berbasis console, bukan aplikasi web atau database.
- File ini dapat dikembangkan lagi sesuai arahan dosen.
