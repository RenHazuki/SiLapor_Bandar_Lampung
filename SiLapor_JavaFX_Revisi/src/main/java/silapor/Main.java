package silapor;

import java.util.function.UnaryOperator;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/** Aplikasi SiLapor Bandar Lampung dengan penyimpanan sementara selama aplikasi berjalan. */
public class Main extends Application {
    private final ObservableList<Laporan> daftarLaporan = FXCollections.observableArrayList();
    private final Petugas petugas = new Petugas("Petugas SiLapor", "petugas", "12345", "Bandar Lampung");
    private TableView<Laporan> tabelLaporan;
    private int nomorBerikutnya = 1;
    private static final String NAVY = "#17324D";
    private static final String TEAL = "#168C86";
    private static final String LIGHT = "#F3F7FA";

    @Override
    public void start(Stage stage) {
        Label judul = new Label("SiLapor Bandar Lampung");
        judul.setFont(Font.font("Arial", 25));
        judul.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
        Label keterangan = new Label("Sistem Pengaduan Fasilitas Umum");
        keterangan.setStyle("-fx-text-fill: #DCE8F1; -fx-font-size: 13px;");
        VBox teksHeader = new VBox(5, judul, keterangan);
        Label logo = new Label("SL");
        logo.setStyle("-fx-background-color: " + TEAL + "; -fx-text-fill: white; -fx-font-size: 19px; -fx-font-weight: bold; -fx-background-radius: 12;");
        logo.setPadding(new Insets(12, 14, 12, 14));
        HBox header = new HBox(14, logo, teksHeader);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(22, 25, 22, 25));
        header.setStyle("-fx-background-color: " + NAVY + "; -fx-background-radius: 14;");

        tabelLaporan = buatTabel();
        TabPane menu = new TabPane();
        Tab tabPengaduan = new Tab("  Buat Laporan  ", buatForm());
        Tab tabData = new Tab("  Data Laporan  ", buatPanelPetugas());
        tabPengaduan.setClosable(false); tabData.setClosable(false);
        menu.getTabs().addAll(tabPengaduan, tabData);

        Label footer = new Label("SiLapor • Bandar Lampung");
        footer.setStyle("-fx-text-fill: #718096; -fx-font-size: 11px;");
        HBox footerBox = new HBox(footer);
        footerBox.setAlignment(Pos.CENTER_RIGHT);
        VBox root = new VBox(16, header, menu, footerBox);
        root.setPadding(new Insets(20, 24, 16, 24));
        root.setStyle("-fx-background-color: " + LIGHT + "; -fx-font-family: Arial;");
        VBox.setVgrow(menu, Priority.ALWAYS);
        Scene scene = new Scene(root, 930, 650);
        stage.setTitle("SiLapor Bandar Lampung");
        stage.setMinWidth(780); stage.setMinHeight(580);
        stage.setScene(scene); stage.show();
    }

    private VBox buatForm() {
        Label judul = new Label("Buat Pengaduan Baru");
        judul.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");
        Label info = new Label("Isi data berikut dengan benar agar laporan dapat diproses.");
        info.setStyle("-fx-text-fill: #64748B;");

      
TextField namaField = new TextField();
namaField.setPromptText("Nama lengkap");
namaField.setTextFormatter(new TextFormatter<String>(
    change -> change.getControlNewText().matches("[\\p{L} ]*") ? change : null
));

TextField teleponField = new TextField();
teleponField.setPromptText("Contoh: 081234567890");
teleponField.setTextFormatter(new TextFormatter<String>(
    change -> change.getControlNewText().matches("\\d{0,15}") ? change : null
));

ComboBox<String> kategoriBox = new ComboBox<>();
kategoriBox.getItems().addAll(
    "Jalan rusak",
    "Lampu jalan mati",
    "Saluran air tersumbat",
    "Penumpukan sampah",
    "Fasilitas umum lainnya"
);
kategoriBox.setPromptText("Pilih kategori");
kategoriBox.setMaxWidth(Double.MAX_VALUE);

TextField lokasiField = new TextField();
lokasiField.setPromptText("Contoh: Jalan ZA Pagar Alam");

TextArea deskripsiArea = new TextArea();
deskripsiArea.setPromptText("Jelaskan kondisi atau masalah yang ditemukan...");
deskripsiArea.setPrefRowCount(4);
deskripsiArea.setWrapText(true);

styleInput(namaField, teleponField, kategoriBox, lokasiField, deskripsiArea);


        GridPane form = new GridPane(); form.setHgap(14); form.setVgap(13);
        form.add(label("Nama Pelapor"), 0, 0); form.add(namaField, 1, 0);
        form.add(label("Nomor Telepon"), 0, 1); form.add(teleponField, 1, 1);
        form.add(label("Kategori"), 0, 2); form.add(kategoriBox, 1, 2);
        form.add(label("Lokasi"), 0, 3); form.add(lokasiField, 1, 3);
        form.add(label("Deskripsi"), 0, 4); form.add(deskripsiArea, 1, 4);
        ColumnConstraints kiri = new ColumnConstraints(125);
        ColumnConstraints kanan = new ColumnConstraints(); kanan.setHgrow(Priority.ALWAYS);
        form.getColumnConstraints().addAll(kiri, kanan);
        GridPane.setHgrow(namaField, Priority.ALWAYS); GridPane.setHgrow(teleponField, Priority.ALWAYS);
        GridPane.setHgrow(kategoriBox, Priority.ALWAYS); GridPane.setHgrow(lokasiField, Priority.ALWAYS);
        GridPane.setHgrow(deskripsiArea, Priority.ALWAYS);

        Button kirimButton = new Button("Kirim Laporan");
        kirimButton.setStyle("-fx-background-color: " + TEAL + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 11 22;");
        kirimButton.setOnAction(event -> {
            String nama = namaField.getText().trim(), telepon = teleponField.getText().trim();
            String kategori = kategoriBox.getValue(), lokasi = lokasiField.getText().trim();
            String deskripsi = deskripsiArea.getText().trim();
            if (nama.isEmpty() || telepon.isEmpty() || kategori == null || lokasi.isEmpty() || deskripsi.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Data belum lengkap", "Semua kolom wajib diisi."); return;
            }
            if (!nama.matches("[\\p{L} ]+") || nama.length() < 2) {
                tampilkanAlert(Alert.AlertType.WARNING, "Nama tidak valid", "Nama hanya boleh berisi huruf dan spasi."); return;
            }
            if (!telepon.matches("\\d{10,15}")) {
                tampilkanAlert(Alert.AlertType.WARNING, "Nomor tidak valid", "Nomor telepon harus terdiri dari 10 sampai 15 angka."); return;
            }
            int kode = nomorBerikutnya++;
            Laporan laporan = new Laporan(kode, nama, telepon, kategori, lokasi, deskripsi);
            daftarLaporan.add(0, laporan);
            tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Laporan berhasil ditambahkan.\nKode laporan: " + kode);
            namaField.clear(); teleponField.clear(); kategoriBox.getSelectionModel().clearSelection();
            lokasiField.clear(); deskripsiArea.clear();
        });

        VBox card = new VBox(15, judul, info, new Separator(), form, kirimButton);
        card.setPadding(new Insets(24)); card.setMaxWidth(680);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 14; -fx-border-color: #E2E8F0; -fx-border-radius: 14;");
        VBox wrapper = new VBox(card); wrapper.setAlignment(Pos.TOP_CENTER); wrapper.setPadding(new Insets(18, 8, 8, 8));
        return wrapper;
    }

    private VBox buatPanelPetugas() {
        Label judul = new Label("Daftar Laporan Masuk");
        judul.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");
        Label info = new Label("Pilih laporan untuk memperbarui status penanganannya.");
        info.setStyle("-fx-text-fill: #64748B;");
        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Terverifikasi", "Dalam Penanganan", "Selesai", "Ditolak");
        statusBox.setPromptText("Pilih status baru");
        Button ubahButton = new Button("Perbarui Status");
        ubahButton.setStyle("-fx-background-color: " + NAVY + "; -fx-text-fill: white; -fx-background-radius: 7; -fx-padding: 9 16;");
        ubahButton.setOnAction(event -> {
            Laporan pilihan = tabelLaporan.getSelectionModel().getSelectedItem();
            String status = statusBox.getValue();
            if (pilihan == null || status == null) {
                tampilkanAlert(Alert.AlertType.WARNING, "Belum dipilih", "Pilih laporan dan status baru terlebih dahulu."); return;
            }
            petugas.perbaruiStatus(pilihan, status);
            tabelLaporan.refresh();
            statusBox.getSelectionModel().clearSelection();
            tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Status laporan berhasil diperbarui.");
        });
        HBox bagianUbah = new HBox(10, new Label("Status baru:"), statusBox, ubahButton);
        bagianUbah.setAlignment(Pos.CENTER_LEFT);
        VBox card = new VBox(12, judul, info, tabelLaporan, new Separator(), bagianUbah);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 14; -fx-border-color: #E2E8F0; -fx-border-radius: 14;");
        VBox.setVgrow(tabelLaporan, Priority.ALWAYS);
        VBox wrapper = new VBox(card); wrapper.setPadding(new Insets(16, 8, 8, 8));
        VBox.setVgrow(card, Priority.ALWAYS); return wrapper;
    }

    private TableView<Laporan> buatTabel() {
        TableView<Laporan> tabel = new TableView<>(daftarLaporan);
        TableColumn<Laporan, Integer> kode = new TableColumn<>("Kode");
        kode.setCellValueFactory(new PropertyValueFactory<>("kodeLaporan"));
        TableColumn<Laporan, String> nama = new TableColumn<>("Nama Pelapor");
        nama.setCellValueFactory(new PropertyValueFactory<>("namaPelapor"));
        TableColumn<Laporan, String> kategori = new TableColumn<>("Kategori");
        kategori.setCellValueFactory(new PropertyValueFactory<>("kategori"));
        TableColumn<Laporan, String> lokasi = new TableColumn<>("Lokasi");
        lokasi.setCellValueFactory(new PropertyValueFactory<>("lokasi"));
        TableColumn<Laporan, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(new PropertyValueFactory<>("status"));
        tabel.getColumns().addAll(kode, nama, kategori, lokasi, status);
        tabel.setPlaceholder(new Label("Belum ada laporan yang masuk."));
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); tabel.setPrefHeight(350);
        return tabel;
    }

    private TextFormatter<String> filter(String regex) {
        UnaryOperator<TextFormatter.Change> aturan = change -> change.getControlNewText().matches(regex) ? change : null;
        return new TextFormatter<>(aturan);
    }
    private Label label(String teks) {
        Label label = new Label(teks); label.setStyle("-fx-font-weight: bold; -fx-text-fill: #334155;"); return label;
    }
    private void styleInput(Control... controls) {
        for (Control control : controls) control.setStyle("-fx-background-radius: 7; -fx-border-radius: 7; -fx-border-color: #CBD5E1; -fx-padding: 8;");
    }
    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe); alert.setTitle(judul); alert.setHeaderText(null); alert.setContentText(pesan); alert.showAndWait();
    }
    public static void main(String[] args) { launch(args); }
}
