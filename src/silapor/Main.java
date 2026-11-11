package silapor;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Program utama SiLapor Bandar Lampung.
 * Versi awal berbasis console untuk memenuhi materi dasar PBO.
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Laporan> daftarLaporan = new ArrayList<>();
    private static int nomorBerikutnya = 1;

    public static void main(String[] args) {
        Masyarakat masyarakat = new Masyarakat(
                "Pengguna Masyarakat", "masyarakat", "12345", "08xxxxxxxxxx");
        Petugas petugas = new Petugas(
                "Petugas SiLapor", "petugas", "12345", "Bandar Lampung");

        boolean berjalan = true;

        System.out.println("========================================");
        System.out.println("       SILAPOR BANDAR LAMPUNG");
        System.out.println(" Aplikasi Pengaduan Fasilitas Umum");
        System.out.println("========================================");

        while (berjalan) {
            System.out.println("\nPILIH MENU");
            System.out.println("1. Login sebagai Masyarakat");
            System.out.println("2. Login sebagai Petugas");
            System.out.println("0. Keluar");
            int pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    menuMasyarakat(masyarakat);
                    break;
                case 2:
                    menuPetugas(petugas);
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan SiLapor.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia. Silakan coba lagi.");
            }
        }

        input.close();
    }

    private static void menuMasyarakat(Masyarakat masyarakat) {
        boolean kembali = false;

        while (!kembali) {
            System.out.println("\n--- MENU MASYARAKAT ---");
            System.out.println("1. Buat laporan");
            System.out.println("2. Lihat semua laporan");
            System.out.println("3. Cari status laporan");
            System.out.println("0. Kembali");
            int pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahLaporan(masyarakat);
                    break;
                case 2:
                    tampilkanSemuaLaporan();
                    break;
                case 3:
                    cariLaporan();
                    break;
                case 0:
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private static void menuPetugas(Petugas petugas) {
        boolean kembali = false;

        while (!kembali) {
            System.out.println("\n--- MENU PETUGAS ---");
            System.out.println("Petugas: " + petugas.getNama());
            System.out.println("Wilayah: " + petugas.getWilayahTugas());
            System.out.println("1. Lihat laporan masuk");
            System.out.println("2. Perbarui status laporan");
            System.out.println("0. Kembali");
            int pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tampilkanSemuaLaporan();
                    break;
                case 2:
                    ubahStatus(petugas);
                    break;
                case 0:
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private static void tambahLaporan(Masyarakat masyarakat) {
        System.out.println("\n--- BUAT LAPORAN ---");
        masyarakat.buatLaporan();

        System.out.println("Pilih kategori:");
        System.out.println("1. Jalan rusak");
        System.out.println("2. Lampu jalan mati");
        System.out.println("3. Saluran air tersumbat");
        System.out.println("4. Penumpukan sampah");
        System.out.println("5. Fasilitas umum lainnya");

        int pilihanKategori = bacaAngka("Kategori: ");
        String kategori;

        switch (pilihanKategori) {
            case 1:
                kategori = "Jalan rusak";
                break;
            case 2:
                kategori = "Lampu jalan mati";
                break;
            case 3:
                kategori = "Saluran air tersumbat";
                break;
            case 4:
                kategori = "Penumpukan sampah";
                break;
            case 5:
                kategori = "Fasilitas umum lainnya";
                break;
            default:
                System.out.println("Kategori tidak valid. Laporan dibatalkan.");
                return;
        }

        System.out.print("Lokasi kejadian: ");
        String lokasi = input.nextLine().trim();
        System.out.print("Deskripsi kerusakan: ");
        String deskripsi = input.nextLine().trim();

        if (lokasi.isEmpty() || deskripsi.isEmpty()) {
            System.out.println("Lokasi dan deskripsi tidak boleh kosong.");
            return;
        }

        Laporan laporan = new Laporan(
                nomorBerikutnya++,
                masyarakat.getNama(),
                kategori,
                lokasi,
                deskripsi
        );

        daftarLaporan.add(laporan);
        System.out.println("Laporan berhasil dikirim!");
        System.out.println("Kode laporan Anda: " + laporan.getKodeLaporan());
    }

    private static void tampilkanSemuaLaporan() {
        System.out.println("\n--- DAFTAR LAPORAN ---");

        if (daftarLaporan.isEmpty()) {
            System.out.println("Belum ada laporan yang masuk.");
            return;
        }

        for (Laporan laporan : daftarLaporan) {
            laporan.tampilkanDetail();
        }
    }

    private static void cariLaporan() {
        if (daftarLaporan.isEmpty()) {
            System.out.println("Belum ada laporan yang masuk.");
            return;
        }

        int kode = bacaAngka("Masukkan kode laporan: ");
        boolean ditemukan = false;

        for (Laporan laporan : daftarLaporan) {
            if (laporan.getKodeLaporan() == kode) {
                laporan.tampilkanDetail();
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Laporan dengan kode tersebut tidak ditemukan.");
        }
    }

    private static void ubahStatus(Petugas petugas) {
        if (daftarLaporan.isEmpty()) {
            System.out.println("Belum ada laporan yang bisa diperbarui.");
            return;
        }

        tampilkanSemuaLaporan();
        int kode = bacaAngka("Masukkan kode laporan yang akan diperbarui: ");
        Laporan target = null;

        for (Laporan laporan : daftarLaporan) {
            if (laporan.getKodeLaporan() == kode) {
                target = laporan;
                break;
            }
        }

        if (target == null) {
            System.out.println("Laporan tidak ditemukan.");
            return;
        }

        System.out.println("Pilih status baru:");
        System.out.println("1. Terverifikasi");
        System.out.println("2. Dalam Penanganan");
        System.out.println("3. Selesai");
        System.out.println("4. Ditolak");
        int pilihan = bacaAngka("Status: ");

        String statusBaru;
        switch (pilihan) {
            case 1:
                statusBaru = "Terverifikasi";
                break;
            case 2:
                statusBaru = "Dalam Penanganan";
                break;
            case 3:
                statusBaru = "Selesai";
                break;
            case 4:
                statusBaru = "Ditolak";
                break;
            default:
                System.out.println("Pilihan status tidak valid.");
                return;
        }

        petugas.perbaruiStatus(target, statusBaru);
    }

    private static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            String baris = input.nextLine();

            try {
                return Integer.parseInt(baris.trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }
}
