package Pertemuan5;

import java.util.Arrays;
import java.util.Date;

public class Mahasiswa {
  private String nama;
  private String nim;
  private String jurusan;
  
  // Atribut umur dengan tipe data primitif (int)
  private int umur;

  // Atribut perlu defensive copy
  private Date tglLahir;
  private String[] skills;

  public Mahasiswa(String nama, String nim, String jurusan) {
    setNama(nama);
    setNim(nim);
    setJurusan(jurusan);
  }

  /** Getter **/

  public String getNama() {
    return nama;
  }

  public String getNim() {
    return nim;
  }

  public String getJurusan() {
    return jurusan;
  }

  public int getUmur() {
    return umur;
  }

  public Date getTglLahir() {
    // Return salinan baru, bukan referensi asli
    return (tglLahir != null) ? new Date(tglLahir.getTime()) : null;
  }
  
  public String[] getSkills() {
    // Return salinan array, bukan referensi asli
    return (skills != null) ? Arrays.copyOf(skills, skills.length) : null;
  }

  /** Setter **/
  public void setNama(String nama) {
    if (!isValidAttribute(nama)) {
      throw new IllegalArgumentException("Nama tidak boleh kosong");
    }
    if (!onlyAlphabet(nama)) {
      throw new IllegalArgumentException("Nama hanya boleh mengandung huruf dan spasi");
    }
    this.nama = nama;
  }

  public void setNim(String nim) {
    this.nim = nim;
  }

  public void setJurusan(String jurusan) {
    if (! isValidAttribute(jurusan)) {
      throw new IllegalArgumentException("Jurusan tidak boleh kosong");
    }

    if (! minLength(jurusan, 3)) {
      throw new IllegalArgumentException("Jurusan minimal memiliki 3 karakter");
    }

    this.jurusan = jurusan;
  }

  public void setUmur(int umur) {
    if (umur > 0) {
      this.umur = umur;
    } else {
      throw new IllegalArgumentException("Umur harus lebih dari 0");
    }
  }

  public void setTglLahir(Date tglLahir) {
    // Simpan salinan baru, bukan referensi yang diterima
    this.tglLahir = (tglLahir != null) ? new Date(tglLahir.getTime()) : null;
  }
  
  public void setSkills(String[] skills) {
    // Simpan salinan array, bukan referensi yang diterima
    this.skills = (skills != null) ? Arrays.copyOf(skills, skills.length) : null;
  }

  private boolean isValidAttribute(String attribute) {
    return attribute != null && !attribute.isEmpty();
  }

  private boolean minLength(String attribute, int minLength) {
    return attribute.length() >= minLength;
  }

  private boolean onlyAlphabet(String attribute) {
    return attribute.matches("[a-zA-Z ]+");
  }

  public void tampilkanInfo() {
    System.out.println("== Data Mahasiswa ==");
    System.out.println("Nama: " + nama);
    System.out.println("NIM: " + nim);
    System.out.println("Jurusan: " + jurusan);
    System.out.println("Umur: " + umur + " tahun");

    if (tglLahir != null) {
      System.out.println("Tanggal Lahir: " + tglLahir);
    }

    if (skills != null && skills.length > 0) {
      System.out.print("Skills: ");
      System.out.println(Arrays.toString(skills));
    }
  }
}
