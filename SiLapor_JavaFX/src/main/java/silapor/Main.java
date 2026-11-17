package silapor;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Aplikasi SiLapor sederhana menggunakan JavaFX. */
public class Main extends Application {
    private final ObservableList<Laporan> daftarLaporan = FXCollections.observableArrayList();
    private int nomorBerikutnya = 1;
    private final Petugas petugas = new Petugas("Petugas SiLapor", "petugas", "12345", "Bandar Lampung");
    private TableView<Laporan> tabelLaporan;

    @Override
    public void start(Stage stage) {
        Label judul = new Label("SiLapor Bandar Lampung");
        judul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        Label keterangan = new Label("Aplikasi Pengaduan Fasilitas Umum");

        VBox header = new VBox(5, judul, keterangan);
        header.setPadding(new Insets(15));

        tabelLaporan = buatTabel();
        TabPane menu = new TabPane();
        Tab tabPengaduan = new Tab("Buat Laporan", buatForm());
        Tab tabData = new Tab("Data Laporan", buatPanelPetugas());
        tabPengaduan.setClosable(false);
        tabData.setClosable(false);
        menu.getTabs().addAll(tabPengaduan, tabData);

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(menu);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: white; -fx-font-family: Arial;");

        Scene scene = new Scene(root, 800, 560);
        stage.setTitle("SiLapor Bandar Lampung");
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    private VBox buatForm() {
        Label judulForm = new Label("Form Pengaduan");
        judulForm.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        TextField namaField = new TextField();
        namaField.setPromptText("Nama pelapor");

        ComboBox<String> kategoriBox = new ComboBox<>();
        kategoriBox.getItems().addAll(
                "Jalan rusak", "Lampu jalan mati", "Saluran air tersumbat",
                "Penumpukan sampah", "Fasilitas umum lainnya");
        kategoriBox.setPromptText("Pilih kategori");
        kategoriBox.setMaxWidth(Double.MAX_VALUE);

        TextField lokasiField = new TextField();
        lokasiField.setPromptText("Lokasi kerusakan");

        TextArea deskripsiArea = new TextArea();
        deskripsiArea.setPromptText("Deskripsi pengaduan");
        deskripsiArea.setPrefRowCount(4);
        deskripsiArea.setWrapText(true);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(12);
        form.add(new Label("Nama"), 0, 0);
        form.add(namaField, 1, 0);
        form.add(new Label("Kategori"), 0, 1);
        form.add(kategoriBox, 1, 1);
        form.add(new Label("Lokasi"), 0, 2);
        form.add(lokasiField, 1, 2);
        form.add(new Label("Deskripsi"), 0, 3);
        form.add(deskripsiArea, 1, 3);
        form.getColumnConstraints().addAll(
                new javafx.scene.layout.ColumnConstraints(90),
                new javafx.scene.layout.ColumnConstraints());
        GridPane.setHgrow(namaField, javafx.scene.layout.Priority.ALWAYS);
        GridPane.setHgrow(kategoriBox, javafx.scene.layout.Priority.ALWAYS);
        GridPane.setHgrow(lokasiField, javafx.scene.layout.Priority.ALWAYS);
        GridPane.setHgrow(deskripsiArea, javafx.scene.layout.Priority.ALWAYS);

        Button kirimButton = new Button("Kirim Laporan");
        kirimButton.setOnAction(event -> {
            String nama = namaField.getText().trim();
            String kategori = kategoriBox.getValue();
            String lokasi = lokasiField.getText().trim();
            String deskripsi = deskripsiArea.getText().trim();

            if (nama.isEmpty() || kategori == null || lokasi.isEmpty() || deskripsi.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Semua data harus diisi.");
                return;
            }

            try {
                Laporan laporan = new Laporan(nomorBerikutnya++, nama, kategori, lokasi, deskripsi);
                daftarLaporan.add(laporan);
                tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Laporan berhasil dikirim. Kode: " + laporan.getKodeLaporan());
                namaField.clear();
                kategoriBox.getSelectionModel().clearSelection();
                lokasiField.clear();
                deskripsiArea.clear();
            } catch (Exception e) {
                tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan", "Laporan tidak dapat diproses.");
            }
        });

        VBox isi = new VBox(15, judulForm, form, kirimButton);
        isi.setPadding(new Insets(20));
        isi.setMaxWidth(600);
        VBox pembungkus = new VBox(isi);
        pembungkus.setAlignment(Pos.TOP_CENTER);
        return pembungkus;
    }

    private VBox buatPanelPetugas() {
        Label judulData = new Label("Daftar Laporan Masuk");
        judulData.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Terverifikasi", "Dalam Penanganan", "Selesai", "Ditolak");
        statusBox.setPromptText("Pilih status");

        Button ubahButton = new Button("Ubah Status");
        ubahButton.setOnAction(event -> {
            Laporan pilihan = tabelLaporan.getSelectionModel().getSelectedItem();
            if (pilihan == null) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih laporan pada tabel terlebih dahulu.");
                return;
            }
            String status = statusBox.getValue();
            if (status == null) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih status baru terlebih dahulu.");
                return;
            }
            petugas.perbaruiStatus(pilihan, status);
            tabelLaporan.refresh();
            statusBox.getSelectionModel().clearSelection();
            tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Status laporan berhasil diubah.");
        });

        HBox bagianUbah = new HBox(10, new Label("Status baru:"), statusBox, ubahButton);
        bagianUbah.setAlignment(Pos.CENTER_LEFT);
        VBox isi = new VBox(12, judulData, tabelLaporan, bagianUbah);
        isi.setPadding(new Insets(15));
        VBox.setVgrow(tabelLaporan, javafx.scene.layout.Priority.ALWAYS);
        return isi;
    }

    private TableView<Laporan> buatTabel() {
        TableView<Laporan> tabel = new TableView<>(daftarLaporan);

        TableColumn<Laporan, Integer> kode = new TableColumn<>("Kode");
        kode.setCellValueFactory(new PropertyValueFactory<>("kodeLaporan"));

        TableColumn<Laporan, String> nama = new TableColumn<>("Nama");
        nama.setCellValueFactory(new PropertyValueFactory<>("namaPelapor"));

        TableColumn<Laporan, String> kategori = new TableColumn<>("Kategori");
        kategori.setCellValueFactory(new PropertyValueFactory<>("kategori"));

        TableColumn<Laporan, String> lokasi = new TableColumn<>("Lokasi");
        lokasi.setCellValueFactory(new PropertyValueFactory<>("lokasi"));

        TableColumn<Laporan, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        tabel.getColumns().addAll(kode, nama, kategori, lokasi, status);
        tabel.setPlaceholder(new Label("Belum ada laporan."));
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return tabel;
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
