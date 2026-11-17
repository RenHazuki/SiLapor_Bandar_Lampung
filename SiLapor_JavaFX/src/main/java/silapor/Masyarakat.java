package silapor;

/** Subclass untuk pengguna yang mengirim pengaduan. */
public class Masyarakat extends Pengguna {
    private String nomorTelepon;

    public Masyarakat(String nama, String username, String password, String nomorTelepon) {
        super(nama, username, password);
        this.nomorTelepon = nomorTelepon;
    }

    public String getNomorTelepon() { return nomorTelepon; }
    public void setNomorTelepon(String nomorTelepon) { this.nomorTelepon = nomorTelepon; }
    @Override public String getPeran() { return "Masyarakat"; }
}
