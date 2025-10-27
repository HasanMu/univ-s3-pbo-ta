package Pertemuan5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainMahasiswaFX extends Application {
    
    // Components
    private TextField txtNama;
    private TextField txtNim;
    private TextField txtJurusan;
    private TextField txtUmur;
    private TextArea txtHasil;
    private Button btnSimpan;
    private Button btnClear;
    
    // Objek Mahasiswa
    private Mahasiswa mahasiswa;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Form Input Mahasiswa");
        
        // Layout utama
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Title
        Label lblTitle = new Label("DATA MAHASISWA");
        lblTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Form input
        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(12);
        formGrid.setPadding(new Insets(15));
        formGrid.setStyle("-fx-background-color: white; -fx-background-radius: 5;");
        
        // Nama
        Label lblNama = new Label("Nama:");
        lblNama.setStyle("-fx-font-weight: bold;");
        txtNama = new TextField();
        txtNama.setPromptText("Masukkan nama lengkap");
        txtNama.setPrefWidth(300);
        
        // NIM
        Label lblNim = new Label("NIM:");
        lblNim.setStyle("-fx-font-weight: bold;");
        txtNim = new TextField();
        txtNim.setPromptText("Masukkan NIM");
        
        // Jurusan
        Label lblJurusan = new Label("Jurusan:");
        lblJurusan.setStyle("-fx-font-weight: bold;");
        txtJurusan = new TextField();
        txtJurusan.setPromptText("Masukkan jurusan (min 3 karakter)");
        
        // Umur
        Label lblUmur = new Label("Umur:");
        lblUmur.setStyle("-fx-font-weight: bold;");
        txtUmur = new TextField();
        txtUmur.setPromptText("Masukkan umur");
        
        // Add to grid
        formGrid.add(lblNama, 0, 0);
        formGrid.add(txtNama, 1, 0);
        formGrid.add(lblNim, 0, 1);
        formGrid.add(txtNim, 1, 1);
        formGrid.add(lblJurusan, 0, 2);
        formGrid.add(txtJurusan, 1, 2);
        formGrid.add(lblUmur, 0, 3);
        formGrid.add(txtUmur, 1, 3);
        
        // Buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        btnSimpan = new Button("Simpan");
        btnSimpan.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20;");
        btnSimpan.setOnAction(e -> simpanData());
        
        btnClear = new Button("Clear");
        btnClear.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20;");
        btnClear.setOnAction(e -> clearForm());
        
        buttonBox.getChildren().addAll(btnSimpan, btnClear);
        
        // Hasil output
        Label lblHasil = new Label("Hasil Output (Menggunakan Getter):");
        lblHasil.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        txtHasil = new TextArea();
        txtHasil.setEditable(false);
        txtHasil.setPrefHeight(150);
        txtHasil.setStyle("-fx-font-family: 'Courier New'; -fx-background-color: #ecf0f1;");
        txtHasil.setPromptText("Data yang disimpan akan ditampilkan di sini...");
        
        // Add all to root
        root.getChildren().addAll(
            lblTitle,
            formGrid,
            buttonBox,
            new Separator(),
            lblHasil,
            txtHasil
        );
        
        // Scene
        Scene scene = new Scene(root, 500, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void simpanData() {
        try {
            // Ambil input
            String nama = txtNama.getText().trim();
            String nim = txtNim.getText().trim();
            String jurusan = txtJurusan.getText().trim();
            String umurStr = txtUmur.getText().trim();
            
            // Validasi umur (harus angka)
            int umur;
            try {
                umur = Integer.parseInt(umurStr);
            } catch (NumberFormatException e) {
                showAlert("Error", "Umur harus berupa angka!", Alert.AlertType.ERROR);
                return;
            }
            
            // Buat objek Mahasiswa (akan throw exception jika validasi gagal)
            mahasiswa = new Mahasiswa(nama, nim, jurusan);
            mahasiswa.setUmur(umur);
            
            // Jika berhasil, tampilkan data menggunakan GETTER
            tampilkanHasil();
            
            // Show success
            showAlert("Berhasil", "Data mahasiswa berhasil disimpan!", Alert.AlertType.INFORMATION);
            
        } catch (IllegalArgumentException e) {
            // Tangkap exception dari setter Mahasiswa
            showAlert("Validasi Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            showAlert("Error", "Terjadi kesalahan: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    private void tampilkanHasil() {
        if (mahasiswa != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("========================================\n");
            sb.append("        DATA MAHASISWA (Getter)        \n");
            sb.append("========================================\n\n");
            
            // Menggunakan GETTER untuk mengambil data
            sb.append("Nama    : ").append(mahasiswa.getNama()).append("\n");
            sb.append("NIM     : ").append(mahasiswa.getNim()).append("\n");
            sb.append("Jurusan : ").append(mahasiswa.getJurusan()).append("\n");
            sb.append("Umur    : ").append(mahasiswa.getUmur()).append(" tahun\n");
            
            // Cek tglLahir dan skills (jika ada)
            if (mahasiswa.getTglLahir() != null) {
                sb.append("Tgl Lahir: ").append(mahasiswa.getTglLahir()).append("\n");
            }
            
            if (mahasiswa.getSkills() != null && mahasiswa.getSkills().length > 0) {
                sb.append("Skills  : ");
                String[] skills = mahasiswa.getSkills();
                for (int i = 0; i < skills.length; i++) {
                    sb.append(skills[i]);
                    if (i < skills.length - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("\n");
            }
            
            sb.append("\n========================================");
            
            txtHasil.setText(sb.toString());
        }
    }
    
    private void clearForm() {
        txtNama.clear();
        txtNim.clear();
        txtJurusan.clear();
        txtUmur.clear();
        txtHasil.clear();
        mahasiswa = null;
        txtNama.requestFocus();
    }
    
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}