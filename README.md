# Aplikasi Data Mahasiswa dengan JavaFX

Ini adalah implementasi aplikasi GUI untuk manajemen data mahasiswa menggunakan JavaFX. Aplikasi ini memungkinkan pengguna untuk memasukkan dan memvalidasi data mahasiswa dengan antarmuka pengguna yang interaktif.

## Struktur Proyek

- `MainMahasiswaFX.java` - File utama yang berisi implementasi GUI menggunakan JavaFX
- `Mahasiswa.java` - Class model untuk data mahasiswa
- `screenshots/` - Folder berisi tangkapan layar aplikasi

## Fitur Aplikasi

1. Form input data mahasiswa dengan field:
   - Nama
   - NIM
   - Jurusan
   - Umur

2. Validasi input untuk semua field:
   - Nama tidak boleh kosong
   - NIM harus valid
   - Jurusan minimal 3 karakter
   - Umur harus berupa angka

3. Tampilan hasil menggunakan metode getter
4. Fitur clear form
5. Alert dialog untuk notifikasi

## Screenshots

### 1. GUI - Simpan Data Mahasiswa

![Simpan Data](./screenshots/GUI%20-%20Simpan%20Data%20Mahasiswa.png)

Screenshot ini menampilkan tampilan aplikasi saat berhasil menyimpan data mahasiswa. Pada tampilan ini dapat dilihat:

- Form input lengkap dengan field Nama, NIM, Jurusan, dan Umur
- Tombol Simpan dan Clear
- Area hasil output yang menampilkan data mahasiswa yang berhasil disimpan menggunakan metode getter

### 2. GUI - Validasi Jurusan

![Validasi Jurusan](./screenshots/GUI%20-%20Validasi%20Jurusan.png)

Screenshot ini menampilkan validasi untuk field Jurusan:

- Pesan error muncul ketika jurusan yang dimasukkan kurang dari 3 karakter
- Alert dialog menampilkan pesan validasi yang informatif

### 3. GUI - Validasi Nama

![Validasi Nama](./screenshots/GUI%20-%20Validasi%20Nama.png)

Screenshot ini menampilkan validasi untuk field Nama:

- Pesan error muncul ketika nama yang dimasukkan kosong atau invalid
- Alert dialog menampilkan pesan validasi yang jelas

### 4. GUI - Validasi Umur

![Validasi Umur](./screenshots/GUI%20-%20Validasi%20Umur.png)

Screenshot ini menampilkan validasi untuk field Umur:

- Pesan error muncul ketika umur yang dimasukkan bukan angka
- Alert dialog menampilkan pesan validasi yang membantu pengguna memahami format input yang benar
