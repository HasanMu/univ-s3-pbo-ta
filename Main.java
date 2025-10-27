package Pertemuan5;

import java.util.Date;

public class Main {
  @SuppressWarnings("deprecation")
  public static void main(String[] args) {
    Mahasiswa mhs = new Mahasiswa("Hasan Muhammad Sholeh",  "24552011092",  "Teknik Informatika");
    
    Date tglLahir = new Date(102, 6, 5); // 5 Juni 2002
    mhs.setTglLahir(tglLahir);

    String[] skills = {"Java", "PHP", "JavaScript"};
    mhs.setSkills(skills);

    System.out.println("Data Awal:");
    mhs.tampilkanInfo();

    System.out.println("\nModifikasi Data Eksternal (setter) ...");

    Date tanggalLahir = mhs.getTglLahir();
    tanggalLahir.setYear(999); // Ubah tahun menjadi 1999
    System.out.println("Data Tanggal Lahir setelah dimodifikasi di luar kelas: " + mhs.getTglLahir());

    String[] skillSet = mhs.getSkills();
    skillSet[0] = "Cyber Security";
    System.out.println(
      "Data Skills setelah dimodifikasi di luar kelas: " + String.join(", ", mhs.getSkills())
    );

    // Ubah langsung dari parameter asli
    tglLahir.setYear(95); // Ubah tahun menjadi 1995
    skills[1] = "Menyanyi";

    if (mhs.getTglLahir().getYear() == 102 && mhs.getSkills()[1].equals("PHP")) {
      System.out.println("\nDefensive Copy Berhasil: Data di dalam objek tetap aman.");
    } else {
      System.out.println("\nDefensive Copy Gagal: Data di dalam objek terpengaruh.");
    }

    try {
      mhs.setNama("Hasan M. Sholeh 21235");
    } catch (Exception e) {
      System.out.println("Error saat mengatur nama: " + e.getMessage());
    }

    try {
      mhs.setJurusan("IT");
    } catch (Exception e) {
      System.out.println("Error saat mengatur jurusan: " + e.getMessage());
    }


    try {
      mhs.setUmur(-1);
    } catch (Exception e) {
      System.out.println("Error saat mengatur umur: " + e.getMessage());
    }
    
    mhs.setUmur(23);

    System.out.println("\nData Akhir:");
    mhs.tampilkanInfo();
  }
}
