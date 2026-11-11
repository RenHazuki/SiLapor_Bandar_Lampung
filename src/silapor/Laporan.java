package silapor;

/**
 * Class untuk menyimpan data pengaduan fasilitas umum.
 */
public class Laporan {
    private int kodeLaporan;
    private String namaPelapor;
    private String kategori;
    private String lokasi;
    private String deskripsi;
    private String status;

    public Laporan(int kodeLaporan, String namaPelapor, String kategori,
                   String lokasi, String deskripsi) {
        this.kodeLaporan = kodeLaporan;
        this.namaPelapor = namaPelapor;
        this.kategori = kategori;
        this.lokasi = lokasi;
        this.deskripsi = deskripsi;
        this.status = "Baru";
    }

    public int getKodeLaporan() {
        return kodeLaporan;
    }

    public void setKodeLaporan(int kodeLaporan) {
        this.kodeLaporan = kodeLaporan;
    }

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public void setNamaPelapor(String namaPelapor) {
        this.namaPelapor = namaPelapor;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void tampilkanDetail() {
        System.out.println("----------------------------------------");
        System.out.println("Kode Laporan : " + kodeLaporan);
        System.out.println("Pelapor      : " + namaPelapor);
        System.out.println("Kategori     : " + kategori);
        System.out.println("Lokasi       : " + lokasi);
        System.out.println("Deskripsi    : " + deskripsi);
        System.out.println("Status       : " + status);
        System.out.println("----------------------------------------");
    }
}
