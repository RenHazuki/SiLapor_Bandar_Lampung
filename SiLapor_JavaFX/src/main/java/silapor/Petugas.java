package silapor;

/** Subclass untuk petugas yang mengelola laporan. */
public class Petugas extends Pengguna {
    private String wilayahTugas;

    public Petugas(String nama, String username, String password, String wilayahTugas) {
        super(nama, username, password);
        this.wilayahTugas = wilayahTugas;
    }

    public String getWilayahTugas() { return wilayahTugas; }
    public void setWilayahTugas(String wilayahTugas) { this.wilayahTugas = wilayahTugas; }
    @Override public String getPeran() { return "Petugas"; }

    public void perbaruiStatus(Laporan laporan, String statusBaru) {
        laporan.setStatus(statusBaru);
    }
}
