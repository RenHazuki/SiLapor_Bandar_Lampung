package silapor;

/**
 * Subclass Pengguna yang mewakili masyarakat/pelapor.
 */
public class Masyarakat extends Pengguna {
    private String nomorTelepon;

    public Masyarakat(String nama, String username, String password, String nomorTelepon) {
        super(nama, username, password);
        this.nomorTelepon = nomorTelepon;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    public void buatLaporan() {
        System.out.println("Silakan isi data pengaduan fasilitas umum.");
    }
}
