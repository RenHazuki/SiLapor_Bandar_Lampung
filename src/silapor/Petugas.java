package silapor;

/**
 * Subclass Pengguna yang bertugas memeriksa dan memperbarui laporan.
 */
public class Petugas extends Pengguna {
    private String wilayahTugas;

    public Petugas(String nama, String username, String password, String wilayahTugas) {
        super(nama, username, password);
        this.wilayahTugas = wilayahTugas;
    }

    public String getWilayahTugas() {
        return wilayahTugas;
    }

    public void setWilayahTugas(String wilayahTugas) {
        this.wilayahTugas = wilayahTugas;
    }

    public void perbaruiStatus(Laporan laporan, String statusBaru) {
        laporan.setStatus(statusBaru);
        System.out.println("Status laporan berhasil diperbarui.");
    }
}
