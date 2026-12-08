package silapor;

/** Class untuk menyimpan data pengaduan fasilitas umum. */
public class Laporan {
    private int kodeLaporan;
    private String namaPelapor, nomorTelepon, kategori, lokasi, deskripsi, status;

    public Laporan(int kodeLaporan, String namaPelapor, String nomorTelepon,
                   String kategori, String lokasi, String deskripsi) {
        this.kodeLaporan = kodeLaporan; this.namaPelapor = namaPelapor;
        this.nomorTelepon = nomorTelepon; this.kategori = kategori;
        this.lokasi = lokasi; this.deskripsi = deskripsi; this.status = "Baru";
    }
    public int getKodeLaporan() { return kodeLaporan; }
    public void setKodeLaporan(int value) { kodeLaporan = value; }
    public String getNamaPelapor() { return namaPelapor; }
    public void setNamaPelapor(String value) { namaPelapor = value; }
    public String getNomorTelepon() { return nomorTelepon; }
    public void setNomorTelepon(String value) { nomorTelepon = value; }
    public String getKategori() { return kategori; }
    public void setKategori(String value) { kategori = value; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String value) { lokasi = value; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String value) { deskripsi = value; }
    public String getStatus() { return status; }
    public void setStatus(String value) { status = value; }
}
